<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { RouterLink } from 'vue-router'
import { me, profiles } from '../api/client'
import type { Me, Profile } from '../types/domain'

const current = ref<Me | null>(null)
const items = ref<Profile[]>([])
const error = ref('')
const loaded = ref(false)

onMounted(load)

async function load() {
  error.value = ''
  loaded.value = false
  try {
    current.value = await me()
    items.value = await profiles()
  } catch (err) {
    error.value = err instanceof Error ? err.message : '加载失败'
  } finally {
    loaded.value = true
  }
}

function label(profile: Profile) {
  const gender = profile.gender === 'FEMALE' ? '女生' : '男生'
  return `${gender}，${profile.hometown}人，目前在${profile.residence}，诚心找对象。今年${new Date().getFullYear() - profile.birthYear}岁，身高${profile.heightCm}，职业是${profile.job}，正在寻找另一半。`
}
</script>

<template>
  <main class="phone-page with-tab">
    <template v-if="loaded">
      <section class="hero-logo">
        <img src="/couple-park-hero.png" alt="" />
      </section>

      <p v-if="error" class="notice">{{ error }}</p>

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
            <b v-if="profile.favorite" class="home-favorite-mark">我已收藏</b>
          </div>
        </RouterLink>
      </section>

      <nav class="tabbar">
        <RouterLink class="active" to="/"><span class="tab-icon home-icon">⌂</span><b>首页</b></RouterLink>
        <RouterLink to="/publish"><span class="tab-icon publish-icon">＋</span><b>发布</b></RouterLink>
        <RouterLink to="/mine"><span class="tab-icon mine-icon"></span><b>我的</b></RouterLink>
      </nav>
    </template>
  </main>
</template>
