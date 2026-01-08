<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <!-- 变量名前的 ":" 意为动态绑定，语法糖，省略了之前的 v-bind（ @ 同理，省略 v-on ） -->
        <!-- 通俗来讲，":" 后的变量被当成「当前组件作用域中的 JavaScript 表达式」来求值 -->
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <el-form-item label="用户名" prop="username">
              <el-input v-model="searchForm.username" clearable></el-input>
          </el-form-item>
          <el-form-item label="电话" prop="tel">
            <el-input v-model="searchForm.tel" clearable></el-input>
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-select v-model="searchForm.status" placeholder="请选择" clearable filterable style="width: 150px">
              <el-option :label="item" :key="item" :value="item" v-for="item in statusList"></el-option>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :icon="Search" @click="search">搜索</el-button>
            <el-button type="" :icon="Refresh" @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
        <el-space>
          <el-button type="primary" :icon="Plus" @click="add">新增</el-button>
          <el-button type="danger" :icon="Delete" @click="batchDelete(null)">批量删除</el-button>
        </el-space>
      </el-card>
      <el-card>
        <el-table :data="listData" style="width: 100%">
          <el-table-column type="selection" width="55">
            <el-table-column property="username" label="用户名" width="120"/>
            <el-table-column property="nickname" label="昵称"/>
            <el-table-column label="操作" width="200" fixed="right">
              <template #default="scope">
                <el-button type="primary" :icon="Edit" @click="add">编辑</el-button>
                <el-button type="danger" :icon="Delete" @click="deleteOne(null)">删除</el-button>
              </template>
            </el-table-column>
          </el-table-column>
        </el-table>
        <div style="margin-top: 20px">
          <el-pagination
              size="small"
              background
              layout="prev, pager, next"
              :total="50"
          />
        </div>
      </el-card>
    </el-space>
  </div>
</template>

<script setup>

import {ref} from "vue";
import {Delete, Edit, Plus, Refresh, Search} from "@element-plus/icons-vue";

//  搜索参数
const searchForm = ref({
  username:undefined,
  tel:undefined,
  status:undefined
});

//  用户状态
const statusList = ref(['启用','禁用']);

const listData = ref([
  {
    username:'',
    nickname:''
  }
])

function search(){

}

function resetSearch(){

}

function add(){

}

function batchDelete(){

}

function deleteOne(){

}

</script>