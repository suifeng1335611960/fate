<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { useRouter } from 'vue-router'
import { favoritedMe } from '../api/client'
import type { FavoriteSummary } from '../types/domain'

const router = useRouter()
const items = ref<FavoriteSummary[]>([])

onMounted(async () => {
  items.value = await favoritedMe()
})

function age(item: FavoriteSummary) {
  return item.birthYear ? new Date().getFullYear() - item.birthYear : null
}

function formatTime(value: string) {
  return new Date(value).toLocaleString('zh-CN')
}
</script>

<template>
  <main class="phone-page">
    <button class="page-home-link" type="button" @click="router.back()">返回上一页</button>

    <section class="favorite-list">
      <article v-for="item in items" :key="item.favoriteId" class="favorite-item" @click="router.push(`/profiles/${item.profileId}`)">
        <img :src="item.avatarUrl" alt="" />
        <div>
          <h2>{{ item.nickname }}</h2>
          <p>{{ item.gender === 'FEMALE' ? '女生' : '男生' }}<template v-if="age(item)">，{{ age(item) }}岁</template>，{{ item.residence || item.hometown || '未填写地区' }}</p>
          <p>{{ item.job || '未填写职业' }}</p>
          <time>收藏时间：{{ formatTime(item.favoriteTime) }}</time>
        </div>
      </article>
      <p v-if="!items.length" class="favorite-empty">暂无被收藏记录</p>
    </section>
  </main>
</template>
