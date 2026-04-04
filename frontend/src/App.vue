<template>
  <div class="app-container">
    <div class="header">
      <h2>🚀 赵文阳的博客系统</h2>
      <el-button type="primary" size="large" @click="openAddDialog">发布新文章</el-button>
    </div>

    <!-- 🔥 新增：搜索栏 -->
    <div class="search-bar">
      <el-input
        v-model="searchKeyword"
        placeholder="请输入文章标题进行搜索..."
        clearable
        style="width: 300px; margin-right: 10px"
      />
      <!-- 点击搜索时，把页码重置为 1，并重新请求数据 -->
      <el-button type="primary" @click="handleSearch">搜索</el-button>
    </div>

    <!-- 数据表格 -->
    <el-table :data="articles" border style="width: 100%" v-loading="loading">
      <el-table-column prop="id" label="ID" width="80" align="center" />
      <el-table-column prop="title" label="文章标题" width="200" />
      <el-table-column prop="content" label="文章内容" show-overflow-tooltip />
      <el-table-column label="操作" width="120" align="center">
        <template #default="scope">
          <el-button type="danger" size="small" @click="handleDelete(scope.row.id)">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 🔥 新增：分页组件 -->
    <div class="pagination-container">
      <el-pagination
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :page-sizes="[5, 10, 20]"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </div>

    <!-- 弹窗部分保持不变... -->
    <el-dialog v-model="dialogVisible" title="📝 发布新文章" width="50%">
      <el-form :model="form" label-width="80px">
        <el-form-item label="文章标题">
          <el-input v-model="form.title" placeholder="请输入超级吸引人的标题..." />
        </el-form-item>
        <el-form-item label="文章内容">
          <el-input
            v-model="form.content"
            type="textarea"
            rows="6"
            placeholder="开始尽情创作吧..."
          />
        </el-form-item>
      </el-form>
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
import { ElMessage, ElMessageBox } from 'element-plus'

const articles = ref([])
const loading = ref(false)

// 🔥 进阶：分页与搜索相关变量
const currentPage = ref(1) // 当前第几页，默认 1
const pageSize = ref(2) // 每页几条数据，默认 3
const total = ref(0) // 数据库里总共有多少条数据
const searchKeyword = ref('') // 搜索框里填写的词

// 弹窗表单相关变量
const dialogVisible = ref(false)
const form = reactive({ title: '', content: '' })

// 页面加载时获取数据
onMounted(() => {
  fetchArticles()
})

// 🔥 进阶版：获取数据方法（带上包裹发给后端）
const fetchArticles = () => {
  loading.value = true

  // 使用 axios 的 params 将参数附带在 URL 后面
  // 比如：http://localhost:8080/article/list?pageNum=1&pageSize=5&keyword=Java
  axios
    .get('http://localhost:8080/article/list', {
      params: {
        pageNum: currentPage.value,
        pageSize: pageSize.value,
        keyword: searchKeyword.value,
      },
    })
    .then((res) => {
      // 注意！后端返回了 Page 对象，真正的数据列表在 records 里面，总数在 total 里面
      articles.value = res.data.records
      total.value = res.data.total
    })
    .finally(() => {
      loading.value = false
    })
}

// 🔥 点击搜索按钮触发
const handleSearch = () => {
  currentPage.value = 1 // 每次搜索，都回到第一页看结果
  fetchArticles()
}

// 🔥 改变每页显示几条时触发 (比如把每页5条改成每页10条)
const handleSizeChange = (val) => {
  pageSize.value = val
  fetchArticles() // 重新请求
}

// 🔥 点击页码时触发 (比如点击第 2 页)
const handleCurrentChange = (val) => {
  currentPage.value = val
  fetchArticles() // 重新请求
}

// --- 下面的代码基本没动 ---
const openAddDialog = () => {
  form.title = ''
  form.content = ''
  dialogVisible.value = true
}

const saveArticle = () => {
  if (!form.title || !form.content) {
    ElMessage.warning('标题和内容都不能为空哦！')
    return
  }
  axios.post('http://localhost:8080/article/add', form).then(() => {
    ElMessage.success('🎉 文章发布成功！')
    dialogVisible.value = false
    // 🔥 发布成功后，建议回到第一页看看最新发布的文章
    currentPage.value = 1
    fetchArticles()
  })
}

const handleDelete = (id) => {
  ElMessageBox.confirm('这篇辛苦写的文章真的不要了吗？', '警告', {
    confirmButtonText: '狠心删除',
    cancelButtonText: '手滑了',
    type: 'warning',
  })
    .then(() => {
      axios.delete(`http://localhost:8080/article/delete/${id}`).then(() => {
        ElMessage.success('🗑️ 删除成功！')
        fetchArticles()
      })
    })
    .catch(() => {})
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
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}
.search-bar {
  margin-bottom: 20px; /* 搜索栏下面留点空隙 */
}
.pagination-container {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end; /* 分页条靠右对齐 */
}
h2 {
  color: #409eff;
  margin: 0;
}
</style>
