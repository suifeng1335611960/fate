<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { assetUrl, me, saveProfile, uploadPhoto } from '../api/client'

const router = useRouter()
const message = ref('')
const uploading = ref(false)
const loading = ref(true)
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
  phone: '',
  photoUrls: [] as string[]
})

const maritalOptions = ['未婚', '离异', '其他']
const genderOptions = [
  { label: '男生', value: 'MALE' },
  { label: '女生', value: 'FEMALE' }
]
const educationOptions = ['初中', '高中', '大专', '本科', '硕士', '博士']
const marriagePlanOptions = ['一年内结婚', '二年内结婚', '三年内结婚', '遇到合适就结婚']
const carOptions = ['未买车', '已买车']
const houseOptions = ['未买房', '已买房']

onMounted(async () => {
  try {
    const current = await me()
    if (current.profile) {
      router.replace('/mine/publish')
      return
    }
  } catch (err) {
    message.value = err instanceof Error ? err.message : '加载失败'
  } finally {
    loading.value = false
  }
})

async function submit() {
  message.value = ''
  try {
    await saveProfile({
      ...form,
      photoUrls: form.photoUrls
    })
    router.push('/mine')
  } catch (err) {
    message.value = err instanceof Error ? err.message : '提交失败'
  }
}

async function handlePhotoSelect(event: Event) {
  const input = event.target as HTMLInputElement
  const files = Array.from(input.files ?? [])
  if (!files.length) return
  message.value = ''
  uploading.value = true
  try {
    for (const file of files) {
      if (form.photoUrls.length >= 9) break
      const result = await uploadPhoto(file)
      form.photoUrls.push(result.url)
    }
  } catch (err) {
    message.value = err instanceof Error ? err.message : '照片上传失败'
  } finally {
    uploading.value = false
    input.value = ''
  }
}

function removePhoto(index: number) {
  form.photoUrls.splice(index, 1)
}
</script>

<template>
  <main class="phone-page">
    <section v-if="loading" class="published-lock">
      <p>加载中...</p>
    </section>

    <form v-else class="publish-form" @submit.prevent="submit">
      <div class="danger">注意：请认真填写！</div>

      <section class="option-field">
        <b>婚姻状况:</b>
        <div class="option-choices">
          <label v-for="option in maritalOptions" :key="option" class="radio-option">
            <input v-model="form.maritalStatus" type="radio" :value="option" />
            <span>{{ option }}</span>
          </label>
        </div>
      </section>
      <section class="option-field">
        <b>性别:</b>
        <div class="option-choices">
          <label v-for="option in genderOptions" :key="option.value" class="radio-option">
            <input v-model="form.gender" type="radio" :value="option.value" />
            <span>{{ option.label }}</span>
          </label>
        </div>
      </section>
      <label><b>出生年份:</b><input v-model.number="form.birthYear" type="number" placeholder="填写数字，例如：1996" /></label>
      <label><b>身高(cm):</b><input v-model.number="form.heightCm" type="number" placeholder="填写数字，例如：170" /></label>
      <label><b>体重(kg):</b><input v-model.number="form.weightKg" type="number" placeholder="填写数字，例如：60" /></label>
      <section class="option-field">
        <b>学历:</b>
        <div class="option-choices">
          <label v-for="option in educationOptions" :key="option" class="radio-option">
            <input v-model="form.education" type="radio" :value="option" />
            <span>{{ option }}</span>
          </label>
        </div>
      </section>
      <label><b>职业:</b><input v-model="form.job" placeholder="填写具体职业，例如：教师、程序员、销售" /></label>
      <label><b>家乡地:</b><input v-model="form.hometown" placeholder="外地人写省+市，本地人写市+区" /></label>
      <label><b>工作地:</b><input v-model="form.residence" placeholder="写市+区，方便匹配附近的人" /></label>
      <label><b>月收入:</b><input v-model="form.income" placeholder="例如：8千左右、1万以上" /></label>
      <section class="option-field">
        <b>车子情况:</b>
        <div class="option-choices">
          <label v-for="option in carOptions" :key="option" class="radio-option">
            <input v-model="form.carStatus" type="radio" :value="option" />
            <span>{{ option }}</span>
          </label>
        </div>
      </section>
      <section class="option-field">
        <b>房子情况:</b>
        <div class="option-choices">
          <label v-for="option in houseOptions" :key="option" class="radio-option">
            <input v-model="form.houseStatus" type="radio" :value="option" />
            <span>{{ option }}</span>
          </label>
        </div>
      </section>
      <section class="option-field">
        <b>期望结婚时间:</b>
        <div class="option-choices">
          <label v-for="option in marriagePlanOptions" :key="option" class="radio-option">
            <input v-model="form.marriagePlan" type="radio" :value="option" />
            <span>{{ option }}</span>
          </label>
        </div>
      </section>
      <label class="textarea"><b>兴趣爱好:</b><textarea v-model="form.hobbies" /></label>
      <label class="textarea"><b>择偶要求:</b><textarea v-model="form.partnerRequirement" /></label>
      <label class="textarea"><b>自我介绍:</b><textarea v-model="form.selfIntro" /></label>
      <section class="photo-editor">
        <b>自己照片:</b>
        <p>可选，本地上传图片，最多 9 张，会展示在个人页面。</p>
        <label class="upload-button">
          <input type="file" accept="image/*" multiple :disabled="uploading || form.photoUrls.length >= 9" @change="handlePhotoSelect" />
          <span>{{ uploading ? '上传中...' : '选择照片' }}</span>
        </label>
        <div v-if="form.photoUrls.length" class="upload-preview-grid">
          <figure v-for="(url, index) in form.photoUrls" :key="url">
            <img :src="assetUrl(url)" alt="" />
            <button type="button" @click="removePhoto(index)">删除</button>
          </figure>
        </div>
      </section>
      <label><b>微信号:</b><input v-model="form.wechatNo" placeholder="认真填写，会审核" /></label>
      <label><b>手机号:</b><input v-model="form.phone" placeholder="认真填写，会审核" /></label>
      <p v-if="message" class="notice">{{ message }}</p>
      <button class="submit">提交</button>
    </form>
  </main>
</template>
