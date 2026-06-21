<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import request from '../../utils/request'

const router = useRouter()
const form = ref({ username: '', password: '', email: '', phone: '' })

const handleRegister = async () => {
  if (!form.value.username || !form.value.password) {
    ElMessage.warning('用户名和密码必填')
    return
  }
  await request.post('/api/user/register', form.value)
  ElMessage.success('注册成功，请登录')
  router.push('/user/login')
}
</script>

<template>
  <div class="login-container">
    <div class="login-box">
      <h2>用户注册</h2>
      <el-form :model="form">
        <el-form-item>
          <el-input v-model="form.username" placeholder="用户名" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.password" type="password" placeholder="密码" show-password />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.email" placeholder="邮箱（选填）" />
        </el-form-item>
        <el-form-item>
          <el-input v-model="form.phone" placeholder="手机号（选填）" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" style="width:100%" @click="handleRegister">注册</el-button>
        </el-form-item>
      </el-form>
      <div class="bottom">
        已有账号？<el-link type="primary" @click="router.push('/user/login')">去登录</el-link>
      </div>
    </div>
  </div>
</template>

<style scoped>
.login-container { display: flex; justify-content: center; align-items: center; height: 100vh; background: #f0f2f5; }
.login-box { width: 360px; padding: 30px; background: #fff; border-radius: 8px; box-shadow: 0 2px 12px rgba(0,0,0,0.1); }
.login-box h2 { text-align: center; margin-bottom: 20px; }
.bottom { font-size: 13px; color: #666; }
</style>
