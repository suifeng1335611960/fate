import type { ChatMessage, Gender, Me, Profile } from '../types/domain'

const API_BASE = ''
const TOKEN_KEY = 'fate_match_token'

export function token() {
  return localStorage.getItem(TOKEN_KEY)
}

export async function ensureLogin(gender: Gender = 'FEMALE') {
  if (token()) return
  const demo = gender === 'MALE'
    ? { openid: 'mock-boy', nickname: '随风', gender: 'MALE', avatarUrl: 'https://api.dicebear.com/8.x/thumbs/svg?seed=boy' }
    : { openid: 'mock-girl', nickname: '祈愿熊', gender: 'FEMALE', avatarUrl: 'https://api.dicebear.com/8.x/thumbs/svg?seed=girl' }
  const res = await request<{ token: string }>('/api/auth/mock-login', { method: 'POST', body: JSON.stringify(demo), auth: false })
  localStorage.setItem(TOKEN_KEY, res.token)
}

export async function switchMock(gender: Gender) {
  localStorage.removeItem(TOKEN_KEY)
  await ensureLogin(gender)
}

export async function me() {
  await ensureLogin()
  return request<Me>('/api/me')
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
  await ensureLogin()
  return request('/api/me/profile', { method: 'PUT', body: JSON.stringify(payload) })
}

export async function favorite(id: number, enabled: boolean) {
  await ensureLogin()
  return request(`/api/favorites/${id}`, { method: enabled ? 'POST' : 'DELETE' })
}

export async function messages(targetUserId: string | number) {
  await ensureLogin()
  return request<ChatMessage[]>(`/api/chats/${targetUserId}/messages`)
}

export function chatSocket() {
  const protocol = location.protocol === 'https:' ? 'wss:' : 'ws:'
  return new WebSocket(`${protocol}//${location.host}/ws/chat?token=${token()}`)
}

async function request<T>(path: string, init: RequestInit & { auth?: boolean } = {}): Promise<T> {
  const headers = new Headers(init.headers)
  headers.set('Content-Type', 'application/json')
  if (init.auth !== false && token()) {
    headers.set('Authorization', `Bearer ${token()}`)
  }
  const response = await fetch(API_BASE + path, { ...init, headers })
  if (!response.ok) {
    const body = await response.json().catch(() => ({ message: '请求失败' }))
    throw new Error(body.message || '请求失败')
  }
  return response.json()
}
