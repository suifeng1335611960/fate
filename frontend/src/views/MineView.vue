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
    <section class="mine-head" v-if="current">
      <img :src="current.avatarUrl" alt="" />
      <div>
        <p>昵称：{{ current.nickname }}</p>
        <p>ID：{{ current.id }}</p>
      </div>
    </section>

    <section class="mine-menu">
      <RouterLink to="/mine/publish">&gt;我的发布</RouterLink>
      <RouterLink to="/mine/favorites">&gt;我的收藏</RouterLink>
      <RouterLink to="/mine/favorited">&gt;我被收藏</RouterLink>
      <RouterLink to="/mine/messages">&gt;我的私信</RouterLink>
      <a>&gt;在线客服</a>
    </section>

    <nav class="tabbar">
      <RouterLink to="/"><span>⌂</span>首页</RouterLink>
      <RouterLink to="/publish"><span>＋</span>发布</RouterLink>
      <RouterLink class="active" to="/mine"><span>○</span>我的</RouterLink>
    </nav>
  </main>
</template>
