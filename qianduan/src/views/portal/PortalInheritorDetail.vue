<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '../../utils/request'

const host = 'http://localhost:8080'
const fullUrl = (url) => (url && url.startsWith('http')) ? url : host + url

const route = useRoute()
const item = ref({})

onMounted(async () => {
  item.value = await request.get(`/api/portal/inheritor/${route.params.id}`)
})
</script>

<template>
  <div class="detail">
    <div class="head">
      <img v-if="item.photo" :src="fullUrl(item.photo)" class="photo" />
      <div class="info">
        <h1>{{ item.name }}</h1>
        <p><b>技艺：</b>{{ item.skill }}</p>
        <p><b>所在地：</b>{{ item.location }}</p>
      </div>
    </div>
    <h3>主要贡献</h3>
    <p class="text">{{ item.contribution }}</p>
    <h3>个人简介</h3>
    <p class="text">{{ item.description }}</p>
  </div>
</template>

<style scoped>
.detail { max-width: 850px; margin: 0 auto; padding: 30px 20px; background: #fff; }
.head { display: flex; gap: 24px; align-items: center; }
.photo { width: 180px; height: 220px; object-fit: cover; }
.info h1 { margin: 0 0 12px; }
.info p { margin: 6px 0; color: #555; }
.text { line-height: 1.9; color: #444; white-space: pre-wrap; }
</style>
