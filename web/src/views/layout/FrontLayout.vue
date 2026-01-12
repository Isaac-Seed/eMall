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

        <el-col :span="16">
          <el-menu class="custom"
                   :default-active="useRoute().path"
                   mode="horizontal"
                   router
                   @select="handleSelect"
                   text-color="white"
                   active-text-color="white"
                   background-color="RGB(10,100,200)"
          >
            <el-menu-item index="/index">首页</el-menu-item>
          </el-menu>
        </el-col>

        <el-col :span="4">
          <div style="text-align: center">
            <el-space style="margin-top: 15px">
              <el-dropdown v-if="isUserLogin">
                <div>
                  <el-space>
                    <el-avatar style="width: 30px;height: 30px"
                               shape="circle"
                               :size="30"
                               :src="currentUser.avatarUrl"
                    />
                    <span style="font-size: 16px;color: white">{{currentUser.username}}</span>
                  </el-space>
                </div>
                <template #dropdown>
                  <el-dropdown>
                    <el-dropdown-menu>
                      <el-dropdown-item>
                        <span @click="editCurrentUser">个人信息</span>
                      </el-dropdown-item>
                      <el-dropdown-item>
                        <span @click="editPassword">修改密码</span>
                      </el-dropdown-item>
                      <el-dropdown-item>
                        <span @click="logout">退出登录</span>
                      </el-dropdown-item>
                    </el-dropdown-menu>
                  </el-dropdown>
                </template>
              </el-dropdown>
            </el-space>
          </div>
        </el-col>
      </el-row>
    </el-header>
    <el-main class="my-main">
      <router-view />
    </el-main>
    <el-footer class="my-footer">
      <p>CopyRight: ©YifengFu 2026</p>
    </el-footer>
  </el-container>
</template>

<script setup>

import router from '@/router/index.js';
import {useRoute} from "vue-router";
import tools from "@/utils/tools.js";
import {ref} from "vue";
import {ElMessage} from "element-plus";

import "@/styles/front.css"

const isUserLogin = ref(tools.isLogin())

const  currentUser = ref(tools.getCurrentUser())

//  当前 user 为空，跳回登陆界面
if(currentUser.value === null){
  router.push({path:'/login'})
}

//  非 user 用户跳转到管理员界面
if(currentUser.value && currentUser.value.type !== "USER"){
  router.push({path:'/admin'})
}

function handleSelect(key,keyPath){
  console.log(key,keyPath);
}

/**
 * 页面跳转至 修改信息
 */
function editCurrentUser(){
  router.push({path:'/editCurrentUser'});
}

/**
 * 页面跳转至 编辑密码
 */
function editPassword(){
  router.push({path:'/editPassword'});
}

function logout() {
  //  清除该用户本地数据
  localStorage.clear();
  //  弹窗提示
  ElMessage({
    message: '退出成功，正在跳转',
    type: 'success'
  })
  //  延时跳转
  setTimeout(() => {
    //  路由重定向
    router.push({path:'/login'});
  }, 1000)
}


</script>

<style scoped>

.el-menu--horizontal{
  border-bottom: none;
}

.my-container{
  display: flex;
  flex-direction: column;
  /* 设置为视窗的高度 */
  height: 100vh;
}

.my-footer{
  font-size: 14px;
  padding: 10px;
  color: gray;
  background-color: white;
  text-align: center;
}

.my-main{
  background: transparent;
}

.my-header{
  background-color: rgb(10,100,200);
}

.my-main::-webkit-scrollbar{
  /* 隐藏滚动条 */
  display: none;
}

</style>