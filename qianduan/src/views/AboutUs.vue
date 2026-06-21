<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../utils/request'

// 这个模块不是列表，而是「一条配置」：进页面拉出来填进表单，改完保存
const form = ref({
  id: null, introduction: '', mission: '', vision: '', values: '',
  contactInfo: '', address: '', phone: '', email: ''
})

// 拉取当前内容（后端 GET /api/admin/about 返回一条对象）
const load = async () => {
  const data = await request.get('/api/admin/about')
  if (data) form.value = data
}

// 保存（PUT /api/admin/about，整个对象发回去）
const handleSave = async () => {
  await request.put('/api/admin/about', form.value)
  ElMessage.success('保存成功')
}

onMounted(() => {
  load()
})
</script>

<template>
  <div>
    <el-form :model="form" label-width="100px" style="max-width: 800px">
      <el-form-item label="单位简介">
        <el-input v-model="form.introduction" type="textarea" :rows="4" />
      </el-form-item>
      <el-form-item label="使命">
        <el-input v-model="form.mission" type="textarea" :rows="2" />
      </el-form-item>
      <el-form-item label="愿景">
        <el-input v-model="form.vision" type="textarea" :rows="2" />
      </el-form-item>
      <el-form-item label="价值观">
        <el-input v-model="form.values" type="textarea" :rows="2" />
      </el-form-item>
      <el-form-item label="联系信息">
        <el-input v-model="form.contactInfo" />
      </el-form-item>
      <el-form-item label="地址">
        <el-input v-model="form.address" />
      </el-form-item>
      <el-form-item label="电话">
        <el-input v-model="form.phone" />
      </el-form-item>
      <el-form-item label="邮箱">
        <el-input v-model="form.email" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" @click="handleSave">保存</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>
