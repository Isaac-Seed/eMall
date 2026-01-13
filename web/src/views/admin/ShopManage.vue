<template>
  <div>
    <el-space direction="vertical" alignment="left" style="width: 100%">
      <el-card>
        <!-- 变量名前的 ":" 意为动态绑定，语法糖，省略了之前的 v-bind（ @ 同理，省略 v-on ） -->
        <!-- 通俗来讲，":" 后的变量被当成「当前组件作用域中的 JavaScript 表达式」来求值，否则默认为 string -->
        <el-form ref="searchFormComponents" :model="searchForm" inline>
          <el-form-item label="店铺名" prop="name">
            <el-input v-model="searchForm.name" clearable/>
          </el-form-item>
          <el-form-item label="电话" prop="tel">
            <el-input v-model="searchForm.tel" clearable/>
          </el-form-item>
          <el-form-item label="状态" prop="status">
            <el-select v-model="searchForm.status" placeholder="请选择" clearable filterable style="width: 150px">
              <el-option :label="item" :key="item" :value="item" v-for="item in statusList"/>
            </el-select>
          </el-form-item>
          <el-form-item>
            <el-button type="primary" :icon="Search" @click="search">搜索</el-button>
            <el-button type="" :icon="Refresh" @click="resetSearch">重置</el-button>
          </el-form-item>
        </el-form>
        <el-space>
          <el-button type="primary"
                     :icon="Plus"
                     @click="add"
          >
            新增
          </el-button>
          <el-button type="danger"
                     :disabled="selectionRows.length<=0"
                     :icon="Delete"
                     @click="batchDelete(null)"
          >
            批量删除
          </el-button>
        </el-space>
      </el-card>
      <el-card>
        <el-table :data="listData"
                  style="width:100%"
                  @selection-change="selectionChange"
                  ref="tableComponents"
                  border
        >
          <el-table-column type="selection" width="45"/>
          <el-table-column property="id" label="id" width="100"/>
          <el-table-column property="name" label="店铺名"/>
          <el-table-column property="aptitudeImgs" label="资质">
            <template #default="scope">
              <el-image
                  v-if="scope.row.aptitudeImgs"
                  style="width: 100px;height: 100px"
                  :src="scope.row.aptitudeImgs"
                  :preview-src-list="[scope.row.aptitudeImgs]"
                  :preview-teleported="true"
              >
              </el-image>
            </template>
          </el-table-column>
          <el-table-column property="tel" label="电话"/>
          <el-table-column property="email" label="邮箱"/>
          <el-table-column property="fansCount" label="粉丝数"/>
          <el-table-column property="status" label="状态"/>
          <el-table-column property="createTime" label="创建时间" width="120"/>
          <el-table-column fixed="right" label="高级操作" width="140">
            <template #default="scope">
              <el-button type="success" :icon="RefreshLeft" @click="resetPassword(scope.row)">
                重置密码
              </el-button>
            </template>
          </el-table-column>
          <el-table-column label="操作" width="200" fixed="right">
            <template #default="scope">
              <el-button type="primary" :icon="Edit" @click="edit(scope.row)">编辑</el-button>
              <el-button type="danger" :icon="Delete" @click="deleteOne(scope.row)">删除</el-button>
            </template>
          </el-table-column>
        </el-table>
        <div style="margin-top: 20px">
          <el-pagination
              @current-change="currentChange"
              @size-change="sizeChange"
              :page-size="pageInfo.pageSize"
              :current-page="pageInfo.pageNum"
              background
              layout="total,sizes,prev,pager,next"
              :total="pageInfo.total"
          />
        </div>
      </el-card>
    </el-space>
    <el-dialog
        v-model="dialogOpen"
        v-if="dialogOpen"
        :title="formData.id?'编辑':'新增'"
        width="500"
    >
      <el-form ref="formRef" :model="formData" label-width="100">

        <el-form-item label="用户名" prop="username"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <el-input v-model="formData.username"/>
        </el-form-item>

        <el-form-item label="昵称" prop="nickname"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <el-input v-model="formData.nickname"/>
        </el-form-item>

        <el-form-item label="密码" prop="password"
                      :rules="[{required:true,message:'不能为空',trigger:[ 'blur','change']}]"
        >
          <el-input v-model="formData.password" placeholder="默认密码: 123456"/>
        </el-form-item>

        <el-form-item label="头像" prop="avatarUrl"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <MyUpload type="imageCard" :limit="1" :files="formData.avatarUrl"
                    @setFiles="formData.avatarUrl = $event"
                    v-if="dialogOpen"/>
        </el-form-item>

        <el-form-item label="电话" prop="tel"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <el-input v-model="formData.tel"/>
        </el-form-item>

        <el-form-item label="邮箱" prop="email"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <el-input v-model="formData.email"/>
        </el-form-item>

        <el-form-item label="店铺名称" prop="name"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <el-input v-model="formData.name"/>
        </el-form-item>

        <el-form-item label="资质" prop="aptitudeImgs"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <MyUpload type="imageCard" :limit="1" :files="formData.aptitudeImgs"
                    @setFiles="formData.aptitudeImgs = $event"
                    v-if="dialogOpen"/>
        </el-form-item>

        <el-form-item label="粉丝数量" prop="fansCount"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <el-input v-model="formData.fansCount"/>
        </el-form-item>

        <el-form-item label="状态" prop="status"
                      :rules="[{required:true,message:'不能为空',trigger:['blur','change']}]"
        >
          <el-radio-group v-model="formData.status">
            <el-radio v-for="item in statusList" :key="item" :value="item">{{item}}</el-radio>
          </el-radio-group>
        </el-form-item>

      </el-form>
      <template #footer>
        <el-button type="primary" :icon="Check" @click="submit">提交</el-button>
        <el-button type="" :icon="Close" @click="closeDialog">取消</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>

import {ref, toRaw} from "vue";
import {Check, Close, Delete, Edit, Plus, Refresh, RefreshLeft, Search} from "@element-plus/icons-vue";
import request from "@/utils/http.js";
import MyUpload from "@/components/MyUpload.vue";
import {ElMessage, ElMessageBox} from "element-plus";

//  搜索参数
const searchForm = ref({
  name:undefined,
  tel:undefined,
  status:undefined
});

const searchFormComponents = ref()

//  用户状态
const statusList = ref(['启用','禁用']);

const listData = ref([
  {
    username:'',
    nickname:''
  }
])

//  分页
const pageInfo = ref({
  pageNum:1,  //  当前页
  pageSize:10,  //  每页条数
  total:0 //  总条数
})

//  新增编辑
const formData = ref({})

//  获取选中数据
const selectionRows = ref([])

const tableComponents = ref()

//  弹窗控制开关
const dialogOpen = ref(false)

const formRef = ref()

//  请求后端数据
function getPageList(){
  //  携带参数：分页参数、搜索参数
  request.get("/shop/page",{
    params: Object.assign(toRaw(searchForm.value), toRaw(pageInfo.value))
  }).then(res => {
    //  获取列表
    listData.value = res.data.list;
    //  获取总数据数量
    pageInfo.value.total = res.data.total;
  })
}

getPageList();

/**
 * 搜索
 */
function search(){
  //  用户搜索时，分页重置为 第一页
  pageInfo.value.pageNum = 1;
  //  刷新分页
  getPageList();
}

/**
 * 重置搜索
 */
function resetSearch(){
  searchFormComponents.value.resetFields();
  getPageList();
}

/**
 * 选择分页
 * @param num
 */
function currentChange(num){
  pageInfo.value.pageNum = num;
  getPageList();
}

/**
 * 改变分页数量
 * @param num
 */
function sizeChange(num){
  pageInfo.value.pageSize = num;
  getPageList();
}

/**
 * 新增用户
 */
function add(){
  formData.value = {};  //  清空上一次输入的数据
  dialogOpen.value = true;
}

/**
 * 编辑用户
 * @param row
 */
function edit(row){
  formData.value = Object.assign({},row);
  dialogOpen.value = true;
}

/**
 * 批量删除
 * @param rows
 */
function batchDelete(rows){
  //  若未传入 rows，使用已被选中的数据
  if(!rows){
    rows = selectionRows.value;
  }
  //  数组中获取 id 列表
  const ids = rows.map(item => item.id);
  //  确认弹窗
  ElMessageBox.confirm(
      //  es6 模板字符串，支持变量渲染，使用 `` 而非 '' 进行域声明
      `操作将永久删除 id 为 ${ids} 的数据，是否继续？`,
      '注意',
      {
        confirmButtonText:'确定',
        cancelButtonText:'取消',
        type:'warning',
        center:true,
      }
  )
      .then(() => {
        //  向后端发送请求
        request.delete("shop/delBatch",{data:ids}).then(() => {
          ElMessage({
            type:'success',
            message:'删除成功',
          })
          //  刷新数据视图（放在异步函数结束的回调内）
          getPageList();
        })
      })
      .catch(() => {
        ElMessage({
          type:'info',
          message:'取消删除',
        })
        //  关闭弹窗时，取消选中
        tableComponents.value.clearSelection();
      })
}

/**
 * 单个删除
 */
function deleteOne(row){
  batchDelete([row]);
}

/**
 * 提交数据
 */
function submit(){
  formRef.value.validate((valid) => {
    if(!valid){
      ElMessage({
        message:"验证失败，请检查表单",
        type:"warning"
      })
      return;
    }
    //  请求类型
    const requestMethod = formData.value.id ? request.put : request.post;
    //  请求路径
    const url = formData.value.id ? "shop/update" : "shop/add";
    requestMethod(url,formData.value).then(res => {
      dialogOpen.value = false; //  关闭弹窗
      ElMessage({
        message:res.msg,
        type:"success"
      })
      //  更新列表视图
      getPageList();
    });
  })
}

/**
 * 关闭弹窗
 */
function closeDialog(){
  dialogOpen.value = false;
}

/**
 * 选中
 */
function selectionChange(rows){
  selectionRows.value = rows;
}

/**
 * 重置密码
 */
function resetPassword(row){
  request.post("common/resetPassword?type=SHOP&id=" + row.id.then(res => {
    //  消息弹窗
    ElMessage({
      message:res.msg,
      type:'success',
    })
  }))
}

</script>