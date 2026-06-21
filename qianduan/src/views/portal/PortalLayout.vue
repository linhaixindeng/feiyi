<script setup>
import { ref, watch } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'

const router = useRouter()
const route = useRoute()

// 是否已登录：看本地有没有 userToken（前台用户登录后会存）
const token = ref(localStorage.getItem('userToken'))
const username = ref(localStorage.getItem('username'))

// 路由切换时重新读登录态（比如刚登录完跳回来，让右上角立即更新）
watch(() => route.path, () => {
  token.value = localStorage.getItem('userToken')
  username.value = localStorage.getItem('username')
})

const logout = () => {
  localStorage.removeItem('userToken')
  localStorage.removeItem('username')
  token.value = null
  username.value = null
  ElMessage.success('已退出')
  router.push('/')
}
</script>

<template>
  <el-container>
    <!-- 顶部导航 -->
    <el-header class="portal-header">
      <div class="logo">非物质文化遗产系统</div>

      <!-- 横向菜单：mode=horizontal 就是一排横着的导航 -->
      <el-menu mode="horizontal" router :default-active="$route.path" class="nav-menu" background-color="transparent" text-color="#fff" active-text-color="#ffd04b">
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/heritage">非遗展示</el-menu-item>
        <el-menu-item index="/news">新闻资讯</el-menu-item>
        <el-menu-item index="/activity">活动预告</el-menu-item>
        <el-menu-item index="/inheritor">传承人</el-menu-item>
        <el-menu-item index="/application">项目申报</el-menu-item>
        <el-menu-item index="/about">关于我们</el-menu-item>
        <el-menu-item index="/message">留言反馈</el-menu-item>
      </el-menu>

      <!-- 右侧：登录状态 -->
      <div class="user-area">
        <template v-if="token">
          <el-button text style="color:#fff" @click="router.push('/user/center')">{{ username || '个人中心' }}</el-button>
          <el-button text style="color:#fff" @click="logout">退出</el-button>
        </template>
        <template v-else>
          <el-button text style="color:#fff" @click="router.push('/user/login')">登录</el-button>
          <el-button text style="color:#fff" @click="router.push('/user/register')">注册</el-button>
        </template>
      </div>
    </el-header>

    <!-- 内容区：子页面显示在这里 -->
    <el-main class="portal-main">
      <router-view />
    </el-main>

    <el-footer class="portal-footer">© 2026 非物质文化遗产保护系统</el-footer>
  </el-container>
</template>

<style scoped>
.portal-header {
  display: flex;
  align-items: center;
  background-color: #8B4513;
  padding: 0 40px;
}
.logo {
  color: #fff;
  font-size: 20px;
  font-weight: bold;
  margin-right: 40px;
  white-space: nowrap;
}
.nav-menu {
  flex: 1;
  border-bottom: none;
}
.user-area {
  white-space: nowrap;
}
.portal-main {
  padding: 0;
  background-color: #f5f5f5;
  min-height: calc(100vh - 120px);
}
.portal-footer {
  text-align: center;
  color: #999;
  background-color: #fff;
  line-height: 60px;
}
</style>
