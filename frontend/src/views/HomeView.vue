<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { RouterLink } from 'vue-router'
import { me, profiles, switchMock } from '../api/client'
import type { Me, Profile } from '../types/domain'

const current = ref<Me | null>(null)
const items = ref<Profile[]>([])
const error = ref('')

onMounted(load)

async function load() {
  error.value = ''
  try {
    current.value = await me()
    items.value = await profiles()
  } catch (err) {
    error.value = err instanceof Error ? err.message : '加载失败'
  }
}

async function toggleGender() {
  await switchMock(current.value?.gender === 'MALE' ? 'FEMALE' : 'MALE')
  await load()
}

function label(profile: Profile) {
  const gender = profile.gender === 'FEMALE' ? '女生' : '男生'
  return `${gender}，${profile.hometown}人，目前在${profile.residence}，诚心找对象。今年${new Date().getFullYear() - profile.birthYear}岁，身高${profile.heightCm}，职业是${profile.job}，正在寻找另一半。`
}
</script>

<template>
  <main class="phone-page with-tab">
    <header class="wechat-title">
      <button class="close">×</button>
      <div>
        <strong>首页</strong>
        <span>top.99nine.online</span>
      </div>
      <button class="dots">•••</button>
    </header>

    <section class="hero-logo">
      <div class="moon-logo">
        <span>缘</span>
      </div>
      <div>
        <h1>千里姻缘一线牵</h1>
        <p>真诚资料 · 异性推荐 · 实时私聊</p>
      </div>
      <button class="mini-switch" @click="toggleGender">
        {{ current?.gender === 'MALE' ? '男生视角' : '女生视角' }}
      </button>
    </section>

    <p v-if="error" class="notice">{{ error }}，请先去发布页面完善资料。</p>

    <section class="profile-list">
      <RouterLink v-for="profile in items" :key="profile.id" class="profile-card" :to="`/profiles/${profile.id}`">
        <img :src="profile.avatarUrl" alt="" />
        <div>
          <p class="summary">{{ label(profile) }}</p>
          <p class="tags">
            <span>{{ profile.education }}</span>
            <span>{{ profile.maritalStatus }}</span>
            <span>{{ profile.houseStatus }}</span>
            <span>{{ profile.carStatus }}</span>
            <span>{{ profile.marriagePlan }}</span>
          </p>
          <b v-if="profile.favorite">我已收藏</b>
        </div>
      </RouterLink>
      <div v-if="!items.length && !error" class="empty">暂无匹配资料</div>
    </section>

    <nav class="tabbar">
      <RouterLink class="active" to="/"><span>⌂</span>首页</RouterLink>
      <RouterLink to="/publish"><span>＋</span>发布</RouterLink>
      <RouterLink to="/mine"><span>○</span>我的</RouterLink>
    </nav>
  </main>
</template>
