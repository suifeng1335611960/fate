<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { assetUrl, me } from '../api/client'
import type { Me, Profile } from '../types/domain'

const router = useRouter()
const current = ref<Me | null>(null)

onMounted(async () => {
  current.value = await me()
})

function age(profile: Profile) {
  return new Date().getFullYear() - profile.birthYear
}
</script>

<template>
  <main class="phone-page">
    <section class="mine-publish detail-mode">
      <div class="mine-section-title">
        <h2>我的发布</h2>
      </div>

      <div v-if="current?.profile" class="mine-profile-card">
        <div v-if="current.profile.photoUrls.length" class="photo-gallery compact">
          <img v-for="url in current.profile.photoUrls" :key="url" :src="assetUrl(url)" alt="" />
        </div>
        <p class="mine-intro">
          {{ current.profile.gender === 'FEMALE' ? '女生' : '男生' }}，
          {{ current.profile.hometown }}人，目前在{{ current.profile.residence }}，
          今年{{ age(current.profile) }}岁，身高{{ current.profile.heightCm }}，
          职业是{{ current.profile.job }}，正在寻找另一半。
        </p>
        <div class="mine-info-grid">
          <span>婚姻：{{ current.profile.maritalStatus }}</span>
          <span>学历：{{ current.profile.education }}</span>
          <span>月收入：{{ current.profile.income }}</span>
          <span>车子：{{ current.profile.carStatus }}</span>
          <span>房子：{{ current.profile.houseStatus }}</span>
          <span>结婚：{{ current.profile.marriagePlan }}</span>
        </div>
        <p><b>兴趣爱好:</b>{{ current.profile.hobbies }}</p>
        <p><b>择偶要求:</b>{{ current.profile.partnerRequirement }}</p>
        <p><b>自我介绍:</b>{{ current.profile.selfIntro }}</p>
      </div>

      <p v-else class="mine-empty">还没有发布资料。</p>
    </section>
  </main>
</template>
