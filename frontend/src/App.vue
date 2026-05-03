<script setup lang="ts">
import { consumeTokenFromUrl, ensureLogin } from './api/client'

consumeTokenFromUrl()
void ensureLogin()
</script>

<template>
  <RouterView />
</template>
