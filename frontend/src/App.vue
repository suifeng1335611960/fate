<script setup lang="ts">
import { ref } from 'vue'
import { consumeTokenFromUrl, consumeWechatCodeFromUrl, ensureLogin } from './api/client'

const ready = ref(false)

consumeTokenFromUrl()
void consumeWechatCodeFromUrl()
  .then(() => ensureLogin())
  .finally(() => {
    ready.value = true
  })
</script>

<template>
  <RouterView v-if="ready" />
  <div v-else class="app-blank"></div>
</template>
