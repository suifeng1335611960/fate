<script setup lang="ts">
import { nextTick, onBeforeUnmount, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { chatSocket, ensureWechatProfileReady, me, messages } from '../api/client'
import type { ChatMessage, Me } from '../types/domain'

const route = useRoute()
const router = useRouter()
const current = ref<Me | null>(null)
const list = ref<ChatMessage[]>([])
const text = ref('')
const connectionMessage = ref('')
const socket = ref<WebSocket | null>(null)
const scroller = ref<HTMLElement | null>(null)

onMounted(async () => {
  await ensureWechatProfileReady()
  current.value = await me()
  list.value = await messages(route.params.userId as string)
  connect()
  scrollBottom()
})

onBeforeUnmount(() => socket.value?.close())

function connect() {
  socket.value = chatSocket()
  connectionMessage.value = '聊天连接中...'
  socket.value.onopen = () => {
    connectionMessage.value = ''
  }
  socket.value.onerror = () => {
    connectionMessage.value = '聊天连接失败，请稍后重试'
  }
  socket.value.onclose = () => {
    if (connectionMessage.value !== '聊天连接失败，请稍后重试') {
      connectionMessage.value = '聊天连接已断开'
    }
  }
  socket.value.onmessage = async (event) => {
    const payload = JSON.parse(event.data)
    if (payload.type === 'MESSAGE') {
      list.value.push(payload.message)
      if (payload.message.senderId !== current.value?.id) {
        socket.value?.send(JSON.stringify({ type: 'READ', targetUserId: payload.message.senderId }))
      }
      scrollBottom()
    }
    if (payload.type === 'READ_RECEIPT') {
      list.value = list.value.map((msg) => msg.receiverId === payload.readerUserId ? { ...msg, readAt: new Date().toISOString() } : msg)
    }
  }
}

function send() {
  const content = text.value.trim()
  if (!content) return
  if (!socket.value || socket.value.readyState !== WebSocket.OPEN) {
    connectionMessage.value = socket.value?.readyState === WebSocket.CONNECTING
      ? '聊天连接中，请稍后再发'
      : '聊天连接失败，请稍后重试'
    return
  }
  socket.value.send(JSON.stringify({ type: 'SEND', toUserId: Number(route.params.userId), content }))
  text.value = ''
}

async function scrollBottom() {
  await nextTick()
  scroller.value?.scrollTo({ top: scroller.value.scrollHeight })
}

function messageTime(value: string) {
  const createdAt = new Date(value)
  const now = new Date()
  const createdDay = startOfDay(createdAt).getTime()
  const today = startOfDay(now).getTime()
  const diffDays = Math.max(0, Math.floor((today - createdDay) / 86400000))
  const date = `${pad(createdAt.getMonth() + 1)}-${pad(createdAt.getDate())}`
  const time = `${pad(createdAt.getHours())}:${pad(createdAt.getMinutes())}`

  if (diffDays === 0) return `${date} ${time}`
  if (diffDays === 1) return `昨天 ${date} ${time}`
  if (diffDays <= 7) return `${diffDaysText(diffDays)}前 ${date} ${time}`
  return `${date} ${time}`
}

function startOfDay(value: Date) {
  return new Date(value.getFullYear(), value.getMonth(), value.getDate())
}

function diffDaysText(days: number) {
  const names: Record<number, string> = {
    2: '两天',
    3: '三天',
    4: '四天',
    5: '五天',
    6: '六天',
    7: '七天'
  }
  return names[days] || `${days}天`
}

function pad(value: number) {
  return String(value).padStart(2, '0')
}

function shouldShowReadState(msg: ChatMessage, index: number) {
  if (msg.senderId !== current.value?.id) return false
  return !list.value.slice(index + 1).some((item) => item.senderId !== current.value?.id)
}
</script>

<template>
  <main class="phone-page chat-page">
    <button class="page-home-link" type="button" @click="router.back()">返回上一页</button>

    <section ref="scroller" class="chat-body">
      <p class="chat-rule">千里姻缘一线牵！真诚沟通，违规封禁。</p>
      <p v-if="connectionMessage" class="chat-connection">{{ connectionMessage }}</p>
      <article v-for="(msg, index) in list" :key="msg.id" class="bubble-row" :class="{ mine: msg.senderId === current?.id }">
        <img :src="msg.senderAvatarUrl" alt="" />
        <div class="bubble">
          <span v-if="shouldShowReadState(msg, index)">{{ msg.readAt ? '对方已读' : '对方未读' }}</span>
          <p>{{ msg.content }}</p>
          <time>{{ messageTime(msg.createdAt) }}</time>
        </div>
      </article>
      <p class="chat-end">-没有更多聊天记录了-</p>
    </section>

    <footer class="chat-input">
      <textarea v-model="text" @keydown.enter.prevent="send" />
      <button @click="send">发送</button>
    </footer>
  </main>
</template>
