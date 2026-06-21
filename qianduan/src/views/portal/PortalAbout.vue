<script setup>
import { ref, onMounted } from 'vue'
import request from '../../utils/request'

const about = ref({})

onMounted(async () => {
  about.value = await request.get('/api/portal/about')
})
</script>

<template>
  <div class="page">
    <h2 class="page-title">关于我们</h2>

    <el-card>
      <h3>单位简介</h3>
      <p class="text">{{ about.introduction }}</p>
      <h3>使命</h3>
      <p class="text">{{ about.mission }}</p>
      <h3>愿景</h3>
      <p class="text">{{ about.vision }}</p>
      <h3>价值观</h3>
      <p class="text">{{ about.values }}</p>

      <el-divider />

      <el-descriptions :column="1" border>
        <el-descriptions-item label="联系信息">{{ about.contactInfo }}</el-descriptions-item>
        <el-descriptions-item label="地址">{{ about.address }}</el-descriptions-item>
        <el-descriptions-item label="电话">{{ about.phone }}</el-descriptions-item>
        <el-descriptions-item label="邮箱">{{ about.email }}</el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<style scoped>
.page { max-width: 850px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
.text { line-height: 1.8; color: #444; white-space: pre-wrap; }
</style>
