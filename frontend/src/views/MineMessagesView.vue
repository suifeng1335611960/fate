<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { chatSummaries } from '../api/client'
import type { ChatSummary } from '../types/domain'

const router = useRouter()
const items = ref<ChatSummary[]>([])

onMounted(async () => {
  items.value = await chatSummaries()
})

function formatTime(value: string) {
  const date = new Date(value)
  return date.toLocaleString('zh-CN', {
    month: '2-digit',
    day: '2-digit',
    hour: '2-digit',
    minute: '2-digit'
  })
}
</script>

<template>
  <main class="phone-page">
    <button class="page-home-link" type="button" @click="router.back()">返回上一页</button>

    <section class="message-list">
      <article v-for="item in items" :key="item.targetUserId" class="message-item" @click="router.push(`/chat/${item.targetUserId}`)">
        <img :src="item.avatarUrl" alt="" />
        <div>
          <header>
            <strong>{{ item.nickname }}</strong>
            <time>{{ formatTime(item.lastTime) }}</time>
          </header>
          <p>{{ item.lastContent }}</p>
          <span>{{ item.messageCount }} 条聊天记录</span>
        </div>
        <b v-if="item.unreadCount">{{ item.unreadCount }}</b>
      </article>

      <p v-if="!items.length" class="message-empty">暂无私信</p>
    </section>
  </main>
</template>
