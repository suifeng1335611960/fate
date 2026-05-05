<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import { RouterLink, useRouter } from 'vue-router'
import { ensureWechatProfileReady, me, saveProfile, uploadPhoto } from '../api/client'

const router = useRouter()
const message = ref('')
const uploading = ref(false)
const loading = ref(true)
const photoPreviews = ref<string[]>([])
const form = reactive({
  gender: '',
  maritalStatus: '',
  birthYear: null as number | null,
  heightCm: null as number | null,
  weightKg: null as number | null,
  education: '',
  job: '',
  hometown: '',
  residence: '',
  income: '',
  carStatus: '',
  houseStatus: '',
  marriagePlan: '',
  hobbies: '',
  partnerRequirement: '',
  selfIntro: '',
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
const marriagePlanOptions = ['半年内', '一年内', '两年内', '三年内']
const carOptions = ['未买车', '已买车']
const houseOptions = ['未买房', '已买房']
const requiredFields = [
  { label: '性别', key: 'gender' },
  { label: '婚姻状况', key: 'maritalStatus' },
  { label: '出生年份', key: 'birthYear' },
  { label: '身高', key: 'heightCm' },
  { label: '体重', key: 'weightKg' },
  { label: '学历', key: 'education' },
  { label: '职业', key: 'job' },
  { label: '家乡地', key: 'hometown' },
  { label: '工作地', key: 'residence' },
  { label: '月收入', key: 'income' },
  { label: '车子情况', key: 'carStatus' },
  { label: '房子情况', key: 'houseStatus' },
  { label: '期望结婚时间', key: 'marriagePlan' },
  { label: '微信号', key: 'wechatNo' },
  { label: '手机号', key: 'phone' }
] as const

onMounted(async () => {
  try {
    await ensureWechatProfileReady()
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
  const missing = requiredFields.find((field) => isBlank(form[field.key]))
  if (missing) {
    message.value = `请填写${missing.label}`
    return
  }
  try {
    await saveProfile({
      ...form,
      photoUrls: form.photoUrls
    })
    window.alert('发布成功')
    router.push('/mine/publish')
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
      const previewUrl = URL.createObjectURL(file)
      try {
        const result = await uploadPhoto(file)
        form.photoUrls.push(result.url)
        photoPreviews.value.push(previewUrl)
      } catch (error) {
        URL.revokeObjectURL(previewUrl)
        throw error
      }
    }
  } catch (err) {
    message.value = err instanceof Error ? err.message : '照片上传失败'
  } finally {
    uploading.value = false
    input.value = ''
  }
}

function removePhoto(index: number) {
  const previewUrl = photoPreviews.value[index]
  if (previewUrl?.startsWith('blob:')) {
    URL.revokeObjectURL(previewUrl)
  }
  photoPreviews.value.splice(index, 1)
  form.photoUrls.splice(index, 1)
}

function isBlank(value: string | number | null) {
  return value == null || String(value).trim() === ''
}
</script>

<template>
  <main class="phone-page">
    <RouterLink class="page-home-link" to="/">返回首页</RouterLink>

    <section v-if="loading" class="published-lock">
      <p>加载中...</p>
    </section>

    <form v-else class="publish-form" @submit.prevent="submit">
      <div class="danger">注意：请认真填写！</div>
      <p v-if="message" class="notice publish-notice">{{ message }}</p>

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
      <label><b>出生年份:</b><input v-model.number="form.birthYear" type="number" placeholder="填写数字，例如:1998" /></label>
      <label><b>身高(cm):</b><input v-model.number="form.heightCm" type="number" placeholder="填写数字，例如:170" /></label>
      <label><b>体重(kg):</b><input v-model.number="form.weightKg" type="number" placeholder="填写数字，例如:60" /></label>
      <section class="option-field">
        <b>学历:</b>
        <div class="option-choices">
          <label v-for="option in educationOptions" :key="option" class="radio-option">
            <input v-model="form.education" type="radio" :value="option" />
            <span>{{ option }}</span>
          </label>
        </div>
      </section>
      <label><b>职业:</b><input v-model="form.job" /></label>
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
      <label class="textarea compact-textarea"><b>兴趣爱好:</b><textarea v-model="form.hobbies" /></label>
      <label class="textarea compact-textarea"><b>择偶要求:</b><textarea v-model="form.partnerRequirement" /></label>
      <label class="textarea"><b>自我介绍:</b><textarea v-model="form.selfIntro" /></label>
      <section class="photo-editor">
        <b>自己照片:</b>
        <p>可选，本地上传图片，最多 9 张，会展示在个人页面。</p>
        <label class="upload-button">
          <input type="file" accept="image/*" multiple :disabled="uploading || form.photoUrls.length >= 9" @change="handlePhotoSelect" />
          <span>{{ uploading ? '上传中...' : '选择照片' }}</span>
        </label>
        <div v-if="photoPreviews.length" class="upload-preview-grid">
          <figure v-for="(url, index) in photoPreviews" :key="url">
            <img :src="url" alt="" />
            <button type="button" @click="removePhoto(index)">删除</button>
          </figure>
        </div>
      </section>
      <label><b>微信号:</b><input v-model="form.wechatNo" placeholder="认真填写，会审核" /></label>
      <label><b>手机号:</b><input v-model="form.phone" placeholder="认真填写，会审核" /></label>
      <button class="submit">提交</button>
    </form>
  </main>
</template>
