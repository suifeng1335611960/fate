<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { RouterLink } from 'vue-router'
import { me } from '../api/client'
import type { Me } from '../types/domain'

const current = ref<Me | null>(null)
onMounted(async () => {
  current.value = await me()
})
</script>

<template>
  <main class="phone-page with-tab">
    <header class="wechat-title">
      <button class="close">×</button>
      <div><strong>我的</strong><span>top.99nine.online</span></div>
      <button class="dots">•••</button>
    </header>

    <section class="mine-head" v-if="current">
      <img :src="current.avatarUrl" alt="" />
      <div>
        <p>昵称：{{ current.nickname }}</p>
        <p>ID：{{ current.id }}</p>
      </div>
    </section>

    <section class="mine-menu">
      <RouterLink to="/publish">&gt;我的发布(刷新资料，排名靠前)</RouterLink>
      <a>&gt;我的收藏</a>
      <a>&gt;我被收藏</a>
      <a>&gt;我的私信</a>
      <a>&gt;在线客服</a>
    </section>

    <nav class="tabbar">
      <RouterLink to="/"><span>⌂</span>首页</RouterLink>
      <RouterLink to="/publish"><span>＋</span>发布</RouterLink>
      <RouterLink class="active" to="/mine"><span>○</span>我的</RouterLink>
    </nav>
  </main>
</template>
