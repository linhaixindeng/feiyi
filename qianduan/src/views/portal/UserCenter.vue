<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'

// 基本资料
const profile = ref({ username: '', email: '', phone: '' })
const loadProfile = async () => {
  profile.value = await request.get('/api/user/profile')
}
const saveProfile = async () => {
  await request.put('/api/user/profile', profile.value)
  ElMessage.success('资料已保存')
}

// 修改密码
const pwd = ref({ oldPassword: '', newPassword: '' })
const changePassword = async () => {
  if (!pwd.value.oldPassword || !pwd.value.newPassword) {
    ElMessage.warning('请填写完整')
    return
  }
  await request.put('/api/user/password', null, { params: pwd.value })
  ElMessage.success('密码已修改')
  pwd.value = { oldPassword: '', newPassword: '' }
}

onMounted(loadProfile)
</script>

<template>
  <div class="page">
    <h2 class="page-title">个人中心</h2>

    <el-card style="max-width: 500px; margin-bottom: 20px">
      <h3>基本资料</h3>
      <el-form :model="profile" label-width="70px">
        <el-form-item label="用户名">
          <el-input v-model="profile.username" disabled />
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="profile.email" />
        </el-form-item>
        <el-form-item label="手机号">
          <el-input v-model="profile.phone" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="saveProfile">保存资料</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card style="max-width: 500px">
      <h3>修改密码</h3>
      <el-form :model="pwd" label-width="70px">
        <el-form-item label="旧密码">
          <el-input v-model="pwd.oldPassword" type="password" show-password />
        </el-form-item>
        <el-form-item label="新密码">
          <el-input v-model="pwd.newPassword" type="password" show-password />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="changePassword">修改密码</el-button>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<style scoped>
.page { max-width: 1000px; margin: 0 auto; padding: 30px 20px; }
.page-title { border-left: 4px solid #8B4513; padding-left: 12px; margin-bottom: 20px; }
</style>
