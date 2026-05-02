<script setup lang="ts">
import { nextTick, onBeforeUnmount, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { chatSocket, me, messages } from '../api/client'
import type { ChatMessage, Me } from '../types/domain'

const route = useRoute()
const router = useRouter()
const current = ref<Me | null>(null)
const list = ref<ChatMessage[]>([])
const text = ref('')
const socket = ref<WebSocket | null>(null)
const scroller = ref<HTMLElement | null>(null)

onMounted(async () => {
  current.value = await me()
  list.value = await messages(route.params.userId as string)
  connect()
  scrollBottom()
})

onBeforeUnmount(() => socket.value?.close())

function connect() {
  socket.value = chatSocket()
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
  if (!content || !socket.value || socket.value.readyState !== WebSocket.OPEN) return
  socket.value.send(JSON.stringify({ type: 'SEND', toUserId: Number(route.params.userId), content }))
  text.value = ''
}

async function scrollBottom() {
  await nextTick()
  scroller.value?.scrollTo({ top: scroller.value.scrollHeight })
}
</script>

<template>
  <main class="phone-page chat-page">
    <header class="wechat-title">
      <button class="back" @click="router.back()">‹</button>
      <div><strong>私聊</strong><span>top.99nine.online</span></div>
      <button class="dots">•••</button>
    </header>

    <section ref="scroller" class="chat-body">
      <p class="chat-rule">千里姻缘一线牵！真诚沟通，违规封禁。</p>
      <article v-for="msg in list" :key="msg.id" class="bubble-row" :class="{ mine: msg.senderId === current?.id }">
        <img :src="msg.senderAvatarUrl" alt="" />
        <div class="bubble">
          <span v-if="msg.senderId === current?.id">{{ msg.readAt ? '对方已读' : '对方未读' }}</span>
          <p>{{ msg.content }}</p>
          <time>{{ new Date(msg.createdAt).toLocaleString() }}</time>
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
