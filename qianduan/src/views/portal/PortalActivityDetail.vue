<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import request from '../../utils/request'

const route = useRoute()
const item = ref({})

onMounted(async () => {
  item.value = await request.get(`/api/portal/activity/${route.params.id}`)
})
</script>

<template>
  <div class="detail">
    <h1 class="title">{{ item.title }}</h1>
    <el-descriptions :column="1" border style="margin: 20px 0">
      <el-descriptions-item label="日期">{{ item.date }}</el-descriptions-item>
      <el-descriptions-item label="时间">{{ item.time }}</el-descriptions-item>
      <el-descriptions-item label="地点">{{ item.location }}</el-descriptions-item>
      <el-descriptions-item label="主办方">{{ item.organizer }}</el-descriptions-item>
      <el-descriptions-item label="联系方式">{{ item.contact }}</el-descriptions-item>
    </el-descriptions>
    <h3>活动详情</h3>
    <p class="text">{{ item.details }}</p>
  </div>
</template>

<style scoped>
.detail { max-width: 850px; margin: 0 auto; padding: 30px 20px; background: #fff; }
.title { text-align: center; }
.text { line-height: 1.9; color: #444; white-space: pre-wrap; }
</style>
