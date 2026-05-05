import type { ChatMessage, ChatSummary, FavoriteSummary, Me, Profile } from '../types/domain'

const API_BASE = ''
const TOKEN_KEY = 'fate_match_token'
const TOKEN_EXPIRES_AT_KEY = 'fate_match_token_expires_at'
const WECHAT_NICKNAME_KEY = 'fate_match_wechat_nickname'
const WECHAT_AVATAR_KEY = 'fate_match_wechat_avatar'
const TOKEN_TTL_MS = 30 * 24 * 60 * 60 * 1000

export function consumeTokenFromUrl() {
  const params = new URLSearchParams(location.search)
  const value = params.get('token')
  if (!value) return

  localStorage.setItem(TOKEN_KEY, value)
  localStorage.setItem(TOKEN_EXPIRES_AT_KEY, String(Date.now() + TOKEN_TTL_MS))
  const nickname = params.get('nickname')
  const avatarUrl = params.get('avatarUrl')
  if (nickname) localStorage.setItem(WECHAT_NICKNAME_KEY, nickname)
  if (avatarUrl) localStorage.setItem(WECHAT_AVATAR_KEY, avatarUrl)
  params.delete('token')
  params.delete('nickname')
  params.delete('avatarUrl')
  const query = params.toString()
  const cleanUrl = location.pathname + (query ? `?${query}` : '') + location.hash
  history.replaceState({}, '', cleanUrl)
}

export async function consumeWechatCodeFromUrl() {
  const params = new URLSearchParams(location.search)
  const code = params.get('code')
  const state = params.get('state')
  if (!code || !state) return

  const endpoint = state === 'wechat_userinfo'
    ? `/api/auth/wechat/userinfo/callback?code=${encodeURIComponent(code)}`
    : `/api/auth/wechat/callback?code=${encodeURIComponent(code)}`
  const result = await request<{ token: string; nickname?: string | null; avatarUrl?: string | null }>(endpoint, { auth: false })
  cacheLogin(result)
  if (state === 'wechat_userinfo') {
    await cacheWechatProfileFromMe()
  }
  params.delete('code')
  params.delete('state')
  const query = params.toString()
  const cleanUrl = location.pathname + (query ? `?${query}` : '') + location.hash
  history.replaceState({}, '', cleanUrl)
}

export function token() {
  if (!hasValidToken()) return null
  return localStorage.getItem(TOKEN_KEY)
}

export function cachedWechatProfile() {
  const nickname = localStorage.getItem(WECHAT_NICKNAME_KEY)
  const avatarUrl = localStorage.getItem(WECHAT_AVATAR_KEY)
  return nickname && avatarUrl ? { nickname, avatarUrl } : null
}

export async function ensureLogin() {
  if (hasValidToken()) return
  clearAuthCache()
  await redirectWechatAuth('snsapi_base')
  return new Promise<void>(() => {})
}

export async function me() {
  await ensureLogin()
  return request<Me>('/api/me')
}

export async function ensureWechatProfileReady() {
  await ensureLogin()
  if (localStorage.getItem(WECHAT_NICKNAME_KEY) && localStorage.getItem(WECHAT_AVATAR_KEY)) return
  await redirectWechatAuth('snsapi_userinfo')
  return new Promise<void>(() => {})
}

export async function profiles() {
  await ensureLogin()
  return request<Profile[]>('/api/profiles')
}

export async function profile(id: string | number) {
  await ensureLogin()
  return request<Profile>(`/api/profiles/${id}`)
}

export async function saveProfile(payload: Record<string, unknown>) {
  await ensureWechatProfileReady()
  return request('/api/me/profile', { method: 'PUT', body: JSON.stringify(payload) })
}

export async function uploadPhoto(file: File) {
  await ensureWechatProfileReady()
  const body = new FormData()
  body.append('file', file)
  const headers = new Headers()
  if (token()) {
    headers.set('Authorization', `Bearer ${token()}`)
  }
  const response = await fetch('/api/uploads/photos', { method: 'POST', headers, body })
  if (!response.ok) {
    const error = await response.json().catch(() => ({ message: '上传失败' }))
    throw new Error(error.message || '上传失败')
  }
  const result = await response.json() as { url: string }
  return { url: assetUrl(result.url) }
}

export async function favorite(id: number, enabled: boolean) {
  await ensureWechatProfileReady()
  return request(`/api/favorites/${id}`, { method: enabled ? 'POST' : 'DELETE' })
}

export async function messages(targetUserId: string | number) {
  await ensureWechatProfileReady()
  return request<ChatMessage[]>(`/api/chats/${targetUserId}/messages`)
}

export async function chatSummaries() {
  await ensureWechatProfileReady()
  return request<ChatSummary[]>('/api/chats')
}

export async function myFavorites() {
  await ensureWechatProfileReady()
  return request<FavoriteSummary[]>('/api/favorites/mine')
}

export async function favoritedMe() {
  await ensureWechatProfileReady()
  return request<FavoriteSummary[]>('/api/favorites/favorited-me')
}

export function chatSocket() {
  const protocol = location.protocol === 'https:' ? 'wss:' : 'ws:'
  return new WebSocket(`${protocol}//${location.host}/ws/chat?token=${token()}`)
}

export function assetUrl(url: string) {
  if (url.startsWith('http://') || url.startsWith('https://')) {
    return url
  }
  return url
}

async function request<T>(path: string, init: RequestInit & { auth?: boolean } = {}): Promise<T> {
  const headers = new Headers(init.headers)
  headers.set('Content-Type', 'application/json')
  if (init.auth !== false && token()) {
    headers.set('Authorization', `Bearer ${token()}`)
  }
  const response = await fetch(API_BASE + path, { ...init, headers })
  if (!response.ok) {
    if (response.status === 401) {
      clearAuthCache()
      await redirectWechatAuth('snsapi_base')
      return new Promise<T>(() => {})
    }
    const body = await response.json().catch(() => ({ message: '请求失败' }))
    throw new Error(body.message || '请求失败')
  }
  return response.json()
}

function hasValidToken() {
  const value = localStorage.getItem(TOKEN_KEY)
  const expiresAt = Number(localStorage.getItem(TOKEN_EXPIRES_AT_KEY) || 0)
  if (!value || !expiresAt || Date.now() >= expiresAt) {
    clearAuthCache()
    return false
  }
  return true
}

function clearAuthCache() {
  localStorage.removeItem(TOKEN_KEY)
  localStorage.removeItem(TOKEN_EXPIRES_AT_KEY)
  localStorage.removeItem(WECHAT_NICKNAME_KEY)
  localStorage.removeItem(WECHAT_AVATAR_KEY)
}

async function redirectWechatAuth(scope: 'snsapi_base' | 'snsapi_userinfo') {
  const config = await request<{ appId: string }>(
    '/api/auth/wechat/oauth-config',
    { auth: false }
  )
  const state = scope === 'snsapi_base' ? 'wechat_base' : 'wechat_userinfo'
  const params = new URLSearchParams({
    appid: config.appId,
    redirect_uri: currentCallbackUrl(),
    response_type: 'code',
    scope,
    state
  })
  location.href = `https://open.weixin.qq.com/connect/oauth2/authorize?${params.toString()}#wechat_redirect`
}

function cacheLogin(result: { token: string; nickname?: string | null; avatarUrl?: string | null }) {
  localStorage.setItem(TOKEN_KEY, result.token)
  localStorage.setItem(TOKEN_EXPIRES_AT_KEY, String(Date.now() + TOKEN_TTL_MS))
  if (result.nickname) localStorage.setItem(WECHAT_NICKNAME_KEY, result.nickname)
  if (result.avatarUrl) localStorage.setItem(WECHAT_AVATAR_KEY, result.avatarUrl)
}

async function cacheWechatProfileFromMe() {
  const current = await request<Me>('/api/me')
  if (current.nickname) localStorage.setItem(WECHAT_NICKNAME_KEY, current.nickname)
  if (current.avatarUrl) localStorage.setItem(WECHAT_AVATAR_KEY, current.avatarUrl)
}

function currentCallbackUrl() {
  const params = new URLSearchParams(location.search)
  params.delete('code')
  params.delete('state')
  params.delete('token')
  params.delete('nickname')
  params.delete('avatarUrl')
  const query = params.toString()
  return location.origin + location.pathname + (query ? `?${query}` : '')
}
