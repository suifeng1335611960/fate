<script setup lang="ts">
import { reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { saveProfile } from '../api/client'

const router = useRouter()
const message = ref('')
const form = reactive({
  gender: 'FEMALE',
  maritalStatus: '未婚',
  birthYear: 1996,
  heightCm: 160,
  weightKg: 50,
  education: '本科',
  job: '计划',
  hometown: '河南省周口市',
  residence: '杭州市滨江区',
  income: '8千左右',
  carStatus: '未买车',
  houseStatus: '未买房',
  marriagePlan: '二年内结婚',
  hobbies: '手工制作，阅读小说，宅在家',
  partnerRequirement: '有责任心，工作稳定，圈子干净，未来在杭州发展',
  selfIntro: '性格稳定，生活简单规律，下班喜欢做点手工、做饭、玩手机。',
  wechatNo: '',
  phone: ''
})

async function submit() {
  message.value = ''
  try {
    await saveProfile(form)
    router.push('/mine')
  } catch (err) {
    message.value = err instanceof Error ? err.message : '提交失败'
  }
}
</script>

<template>
  <main class="phone-page">
    <header class="wechat-title">
      <button class="back" @click="router.back()">‹</button>
      <div><strong>发布页面</strong><span>top.99nine.online</span></div>
      <button class="dots">•••</button>
    </header>

    <form class="publish-form" @submit.prevent="submit">
      <div class="danger">注意：请认真填写！</div>

      <label><b>婚姻状况:</b><select v-model="form.maritalStatus"><option>未婚</option><option>离异</option><option>其他</option></select></label>
      <label><b>性别:</b><select v-model="form.gender"><option value="MALE">男生</option><option value="FEMALE">女生</option></select></label>
      <label><b>出生年份:</b><input v-model.number="form.birthYear" type="number" /></label>
      <label><b>身高(cm):</b><input v-model.number="form.heightCm" type="number" /></label>
      <label><b>体重(kg):</b><input v-model.number="form.weightKg" type="number" /></label>
      <label><b>学历:</b><select v-model="form.education"><option>初中</option><option>高中</option><option>大专</option><option>本科</option><option>硕士</option><option>博士</option></select></label>
      <label><b>职业:</b><input v-model="form.job" /></label>
      <label><b>家乡地:</b><input v-model="form.hometown" /></label>
      <label><b>工作地:</b><input v-model="form.residence" /></label>
      <label><b>月收入:</b><input v-model="form.income" /></label>
      <label><b>汽车情况:</b><input v-model="form.carStatus" /></label>
      <label><b>房子情况:</b><input v-model="form.houseStatus" /></label>
      <label><b>期望结婚时间:</b><input v-model="form.marriagePlan" /></label>
      <label class="textarea"><b>兴趣爱好:</b><textarea v-model="form.hobbies" /></label>
      <label class="textarea"><b>择偶要求:</b><textarea v-model="form.partnerRequirement" /></label>
      <label class="textarea"><b>自我介绍:</b><textarea v-model="form.selfIntro" /></label>
      <label><b>微信号:</b><input v-model="form.wechatNo" placeholder="认真填写，会审核" /></label>
      <label><b>手机号:</b><input v-model="form.phone" placeholder="认真填写，会审核" /></label>
      <p v-if="message" class="notice">{{ message }}</p>
      <button class="submit">提交</button>
    </form>
  </main>
</template>
