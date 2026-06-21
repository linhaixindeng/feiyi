<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '../../utils/request'

const host = 'http://localhost:8080'
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

// useRoute() 拿到当前路由信息；route.params.id 就是 URL 里 /heritage/:id 的那个 id
const route = useRoute()
const item = ref({})

onMounted(async () => {
  const id = route.params.id
  item.value = await request.get(`/api/portal/heritage/${id}`)
})
</script>

<template>
  <div class="detail">
    <h1 class="title">{{ item.name }}</h1>
    <div class="meta">
      <el-tag>{{ item.categoryName }}</el-tag>
      <span>所在地：{{ item.location }}</span>
      <span>传承状态：{{ item.inheritanceStatus }}</span>
    </div>

    <img v-if="item.coverImage" :src="fullUrl(item.coverImage)" class="cover" />

    <h3>简介</h3>
    <p class="text">{{ item.summary }}</p>

    <h3>详细介绍</h3>
    <p class="text">{{ item.description }}</p>
  </div>
</template>

<style scoped>
.detail { max-width: 900px; margin: 0 auto; padding: 30px 20px; background: #fff; }
.title { text-align: center; }
.meta { display: flex; gap: 20px; justify-content: center; align-items: center; color: #666; margin: 16px 0; }
.cover { width: 100%; max-height: 400px; object-fit: cover; margin: 20px 0; }
.text { line-height: 1.8; color: #444; white-space: pre-wrap; }
</style>
