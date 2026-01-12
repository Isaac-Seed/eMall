<template>
  <el-container class="front-wrapper my-container">
    <el-header class="my-header">
      <el-row class="nav">
        <!-- 一行 24 等分 -->
        <el-col :span="4" class="logo">
          <div style="cursor: pointer; text-align: right;padding-top: 10px;margin-right: 20px" @click="router.push('/')">
            <el-space>
              <img src="@/assets/logo.png" style="width: 40px" alt="">
              <el-space direction="vertical" style="width: 100%" size="small">
                <h4 style="font-style: oblique">管理系统</h4>
                <span style="font-style: oblique;font-size: 12px">javadh.com</span>
              </el-space>
            </el-space>
          </div>
        </el-col>
      </el-row>
    </el-header>
  </el-container>
</template>

<script setup>

import router from '@/router/index.js'

</script>