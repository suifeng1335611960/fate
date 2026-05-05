<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { RouterLink } from 'vue-router'
import { cachedWechatProfile, ensureWechatProfileReady, me } from '../api/client'
import type { Me } from '../types/domain'

const current = ref<Me | null>(null)
const cachedProfile = cachedWechatProfile()
if (cachedProfile) {
  current.value = {
    id: 0,
    nickname: cachedProfile.nickname,
    avatarUrl: cachedProfile.avatarUrl,
    gender: null,
    wechatProfileReady: true,
    profile: null
  }
}

onMounted(async () => {
  if (cachedProfile) return

  await ensureWechatProfileReady()
  const latest = await me()
  current.value = {
    ...latest,
    nickname: cachedProfile?.nickname || latest.nickname,
    avatarUrl: cachedProfile?.avatarUrl || latest.avatarUrl
  }
})
</script>

<template>
  <main class="phone-page with-tab">
    <RouterLink class="page-home-link" to="/">返回首页</RouterLink>

    <section class="mine-head" v-if="current">
      <img :src="current.avatarUrl" alt="" />
      <div>
        <p>昵称：{{ current.nickname }}</p>
        <p v-if="current.id">ID：{{ current.id }}</p>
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
      <RouterLink to="/"><span class="tab-icon home-icon">⌂</span><b>首页</b></RouterLink>
      <RouterLink to="/publish"><span class="tab-icon publish-icon">＋</span><b>发布</b></RouterLink>
      <RouterLink class="active" to="/mine"><span class="tab-icon mine-icon"></span><b>我的</b></RouterLink>
    </nav>
  </main>
</template>
