<script setup>
</script>

<template>
  <el-container style="height: 100vh">
    <!-- 左侧菜单 -->
    <el-aside width="200px" style="background-color: #545c64">
      <!-- router 开启后点菜单按 index 自动跳路由；default-active 高亮当前路径 -->
      <el-menu router background-color="#545c64" text-color="#fff" active-text-color="#ffd04b">
        <el-menu-item index="/admin/dashboard">首页</el-menu-item>
        <el-menu-item index="/admin/heritage">非遗项目</el-menu-item>
        <el-menu-item index="/admin/carousel">轮播图</el-menu-item>
        <el-menu-item index="/admin/news">新闻资讯</el-menu-item>
        <el-menu-item index="/admin/activity">活动预告</el-menu-item>
        <el-menu-item index="/admin/inheritor">传承人</el-menu-item>
        <el-menu-item index="/admin/applicationCategory">申报类别</el-menu-item>
        <el-menu-item index="/admin/application">项目申报</el-menu-item>
        <el-menu-item index="/admin/message">留言反馈</el-menu-item>
        <el-menu-item index="/admin/about">关于我们</el-menu-item>
      </el-menu>
    </el-aside>

    <!-- 右半边：上下结构 -->
    <el-container>
      <el-header style="background:#fff; line-height:60px; border-bottom:1px solid #eee">
        非遗管理系统
      </el-header>
      <el-main>
        <!-- 子出口：children 里的页面显示在这里 -->
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>
