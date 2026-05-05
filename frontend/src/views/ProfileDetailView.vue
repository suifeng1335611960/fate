<script setup lang="ts">
import { computed, onMounted, ref } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { assetUrl, ensureWechatProfileReady, favorite, me, profile } from '../api/client'
import type { Me, Profile } from '../types/domain'

const route = useRoute()
const router = useRouter()
const item = ref<Profile | null>(null)
const current = ref<Me | null>(null)

onMounted(async () => {
  await ensureWechatProfileReady()
  current.value = await me()
  item.value = await profile(route.params.id as string)
})

const intro = computed(() => {
  if (!item.value) return ''
  const p = item.value
  return `Hi! 我是${p.gender === 'FEMALE' ? '女生' : '男生'}，${p.hometown}人，职业是${p.job}。今年${age(p)}岁，计划${p.marriagePlan}。`
})

function age(profile: Profile) {
  return new Date().getFullYear() - profile.birthYear
}

async function toggleFavorite() {
  if (!item.value) return
  await favorite(item.value.id, !item.value.favorite)
  item.value.favorite = !item.value.favorite
}

async function startChat() {
  if (!item.value) return
  if (!current.value) {
    current.value = await me()
  }
  if (!current.value.profile) {
    window.alert('请先完善个人资料，谢谢。')
    router.push('/publish')
    return
  }
  router.push(`/chat/${item.value.userId}`)
}
</script>

<template>
  <main class="phone-page detail-page" v-if="item">
    <button class="page-home-link" type="button" @click="router.back()">返回上一页</button>

    <section class="detail-profile">
      <img :src="item.avatarUrl" alt="" />
      <h2>{{ item.nickname }}</h2>
      <p class="big-intro">{{ intro }}</p>
      <p><b>性别:</b>{{ item.gender === 'FEMALE' ? '女生' : '男生' }}</p>
      <p><b>婚姻状况:</b>{{ item.maritalStatus }}</p>
      <p><b>年龄:</b>{{ age(item) }}岁({{ item.birthYear }}年出生)</p>
      <p><b>身高:</b>{{ item.heightCm }}cm</p>
      <p><b>体重:</b>{{ item.weightKg }}kg({{ item.weightKg * 2 }}斤)</p>
      <p><b>家乡地:</b>{{ item.hometown }}</p>
      <p><b>现居地:</b>{{ item.residence }}</p>
      <p><b>学历:</b>{{ item.education }}</p>
      <p><b>职业:</b>{{ item.job }}</p>
      <p><b>月收入:</b>{{ item.income }}</p>
      <p><b>车子情况:</b>{{ item.carStatus }}</p>
      <p><b>房子情况:</b>{{ item.houseStatus }}</p>
      <p><b>期望结婚时间:</b>{{ item.marriagePlan }}</p>
      <p><b>兴趣爱好:</b>{{ item.hobbies }}</p>
      <p><b>择偶要求:</b>{{ item.partnerRequirement }}</p>
      <p><b>自我介绍:</b>{{ item.selfIntro }}</p>
      <div v-if="item.photoUrls.length" class="detail-photo-list">
        <img v-for="url in item.photoUrls" :key="url" :src="assetUrl(url)" alt="" />
      </div>
    </section>

    <div class="detail-actions">
      <button @click="startChat">私聊</button>
      <button @click="toggleFavorite">{{ item.favorite ? '已收藏' : '收藏' }}</button>
    </div>
  </main>
</template>
