<template>
  <div class="app-container">
    <div class="header">
      <h2>🚀 我的博客后台系统</h2>
      <!-- 进阶：添加一个新增按钮 -->
      <el-button type="primary" size="large" @click="openAddDialog">发布新文章</el-button>
    </div>

    <!-- 数据表格 -->
    <el-table :data="articles" border style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="ID" width="80" align="center" />
      <el-table-column prop="title" label="文章标题" width="200" />
      <el-table-column prop="content" label="文章内容" show-overflow-tooltip />

      <!-- 进阶：操作列（放删除按钮） -->
      <el-table-column label="操作" width="120" align="center">
        <!-- scope.row 就是当前这一行的数据对象 -->
        <template #default="scope">
          <el-button type="danger" size="small" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 进阶：新增文章的弹窗 -->
    <el-dialog v-model="dialogVisible" title="📝 发布新文章" width="50%">
      <!-- 表单输入框 -->
      <el-form :model="form" label-width="80px">
        <el-form-item label="文章标题">
          <el-input v-model="form.title" placeholder="请输入超级吸引人的标题..." />
        </el-form-item>
        <el-form-item label="文章内容">
          <!-- type="textarea" 变成多行大文本框 -->
          <el-input
            v-model="form.content"
            type="textarea"
            rows="6"
            placeholder="开始尽情创作吧..."
          />
        </el-form-item>
      </el-form>

      <!-- 弹窗底部的按钮 -->
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取 消</el-button>
          <el-button type="primary" @click="saveArticle">发 布</el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import axios from 'axios'
import { ElMessage, ElMessageBox } from 'element-plus' // 引入消息提示框

const articles = ref([])
const loading = ref(false)

// 进阶新增的变量
const dialogVisible = ref(false) // 控制弹窗是否显示
const form = reactive({
  // 存放表单里填写的数据
  title: '',
  content: '',
})

// 页面加载获取数据
onMounted(() => {
  fetchArticles()
})

// 查：获取数据
const fetchArticles = () => {
  loading.value = true
  axios
    .get('http://localhost:8080/article/list')
    .then((res) => {
      articles.value = res.data
    })
    .finally(() => {
      loading.value = false
    })
}

// 打开弹窗，并清空旧数据
const openAddDialog = () => {
  form.title = ''
  form.content = ''
  dialogVisible.value = true
}

// 🔥 增：保存文章到后端
const saveArticle = () => {
  if (!form.title || !form.content) {
    ElMessage.warning('标题和内容都不能为空哦！')
    return
  }

  // 发送 POST 请求，把 form 里的 JSON 数据塞给后端
  axios
    .post('http://localhost:8080/article/add', form)
    .then(() => {
      ElMessage.success('🎉 文章发布成功！') // 弹出成功提示
      dialogVisible.value = false // 关闭弹窗
      fetchArticles() // 重新向后端请求最新数据，刷新表格！
    })
    .catch(() => {
      ElMessage.error('发布失败，请检查后端报错')
    })
}

// 🔥 删：删除当前文章
const handleDelete = (id) => {
  // 弹出一个确认框，防止手抖误删
  ElMessageBox.confirm('这篇辛苦写的文章真的不要了吗？', '警告', {
    confirmButtonText: '狠心删除',
    cancelButtonText: '手滑了',
    type: 'warning',
  })
    .then(() => {
      // 发送 DELETE 请求到后端
      axios.delete(`http://localhost:8080/article/delete/${id}`).then(() => {
        ElMessage.success('🗑️ 删除成功！')
        fetchArticles() // 重新刷新表格
      })
    })
    .catch(() => {
      // 取消删除，不用管
    })
}
</script>

<style scoped>
.app-container {
  padding: 40px;
  max-width: 1000px;
  margin: 0 auto;
}
.header {
  display: flex;
  justify-content: space-between; /* 标题和按钮左右对齐 */
  align-items: center;
  margin-bottom: 20px;
}
h2 {
  color: #409eff;
  margin: 0;
}
</style>
