<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '../../utils/request'

const host = 'http://localhost:8080'
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

const route = useRoute()
const item = ref({})

onMounted(async () => {
  item.value = await request.get(`/api/portal/news/${route.params.id}`)
})
</script>

<template>
  <div class="detail">
    <h1 class="title">{{ item.title }}</h1>
    <div class="meta">
      <span>{{ item.publisher }}</span>
      <span>{{ item.type }}</span>
      <span>{{ item.createTime }}</span>
    </div>
    <img v-if="item.coverImage" :src="fullUrl(item.coverImage)" class="cover" />
    <p class="text">{{ item.content }}</p>
  </div>
</template>

<style scoped>
.detail { max-width: 850px; margin: 0 auto; padding: 30px 20px; background: #fff; }
.title { text-align: center; }
.meta { display: flex; gap: 20px; justify-content: center; color: #999; margin: 16px 0; font-size: 13px; }
.cover { width: 100%; max-height: 400px; object-fit: cover; margin: 20px 0; }
.text { line-height: 1.9; color: #444; white-space: pre-wrap; }
</style>
