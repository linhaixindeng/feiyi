<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'

// 留言可匿名提交（后端 /api/portal/message/submit 不需要登录）
const form = ref({ name: '', email: '', content: '' })

const handleSubmit = async () => {
  if (!form.value.content) {
    ElMessage.warning('请填写留言内容')
    return
  }
  await request.post('/api/portal/message/submit', form.value)
  ElMessage.success('留言已提交，感谢您的反馈')
  form.value = { name: '', email: '', content: '' }
}
</script>

<template>
  <div class="page">
    <h2 class="page-title">留言反馈</h2>
    <el-card style="max-width: 600px">
      <el-form :model="form" label-width="70px">
        <el-form-item label="称呼">
          <el-input v-model="form.name" placeholder="选填" />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" placeholder="选填，方便回复" />
        </el-form-item>
        <el-form-item label="留言">
          <el-input v-model="form.content" type="textarea" :rows="5" placeholder="请输入您的留言或反馈" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="handleSubmit">提交留言</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.page { max-width: 1000px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
</style>
