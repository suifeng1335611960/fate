<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { assetUrl, ensureWechatProfileReady, me } from '../api/client'
import type { Me, Profile } from '../types/domain'

const router = useRouter()
const current = ref<Me | null>(null)

onMounted(async () => {
  await ensureWechatProfileReady()
  current.value = await me()
})

function age(profile: Profile) {
  return new Date().getFullYear() - profile.birthYear
}
</script>

<template>
  <main class="phone-page">
    <button class="page-home-link" type="button" @click="router.back()">返回上一页</button>

    <section class="mine-publish detail-mode">
      <div class="mine-section-title">
        <h2>我的发布</h2>
      </div>

      <div v-if="current?.profile" class="mine-profile-card">
        <div class="mine-publish-summary">
          <p>
            {{ current.profile.gender === 'FEMALE' ? '女生' : '男生' }} ·
            {{ age(current.profile) }}岁 · {{ current.profile.heightCm }}cm ·
            {{ current.profile.job }}
          </p>
          <small>{{ current.profile.hometown }}人，目前在{{ current.profile.residence }}</small>
        </div>

        <div class="mine-info-grid">
          <span><b>婚姻</b><em>{{ current.profile.maritalStatus }}</em></span>
          <span><b>学历</b><em>{{ current.profile.education }}</em></span>
          <span><b>月收入</b><em>{{ current.profile.income }}</em></span>
          <span><b>车子</b><em>{{ current.profile.carStatus }}</em></span>
          <span><b>房子</b><em>{{ current.profile.houseStatus }}</em></span>
          <span><b>结婚</b><em>{{ current.profile.marriagePlan }}</em></span>
        </div>

        <div class="mine-text-block">
          <p v-if="current.profile.hobbies"><b>兴趣爱好</b>{{ current.profile.hobbies }}</p>
          <p v-if="current.profile.partnerRequirement"><b>择偶要求</b>{{ current.profile.partnerRequirement }}</p>
          <p v-if="current.profile.selfIntro"><b>自我介绍</b>{{ current.profile.selfIntro }}</p>
        </div>

        <div v-if="current.profile.photoUrls.length" class="mine-photo-grid">
          <img v-for="url in current.profile.photoUrls" :key="url" :src="assetUrl(url)" alt="" />
        </div>
      </div>

      <p v-else class="mine-empty">还没有发布资料。</p>
    </section>
  </main>
</template>
