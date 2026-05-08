<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" size="small">
      <el-form-item label="标题">
        <el-input v-model="queryParams.articleTitle" placeholder="标题" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="作者">
        <el-input v-model="queryParams.authorName" placeholder="作者" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="list">
      <el-table-column label="文章ID" prop="articleId" width="90" />
      <el-table-column label="标题" prop="articleTitle" min-width="220" show-overflow-tooltip />
      <el-table-column label="作者" prop="authorName" width="140" />
      <el-table-column label="命中级别" prop="hitLevel" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.hitLevel === 3" type="danger">L3</el-tag>
          <el-tag v-else-if="scope.row.hitLevel === 2" type="warning">L2</el-tag>
          <el-tag v-else type="info">L1</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="命中词" prop="hitWords" min-width="220" show-overflow-tooltip />
      <el-table-column label="创建时间" prop="createTime" width="180" />
      <el-table-column label="操作" width="240" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-check" v-hasPermi="['biz:article:review']" @click="handleApprove(scope.row)">通过</el-button>
          <el-button size="mini" type="text" icon="el-icon-close" v-hasPermi="['biz:article:review']" @click="handleReject(scope.row)">驳回</el-button>
          <el-button size="mini" type="text" icon="el-icon-document" v-hasPermi="['biz:article:query']" @click="handleDetail(scope.row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog title="文章详情" :visible.sync="open" width="800px" append-to-body>
      <div style="margin-bottom: 10px; font-weight: 600">{{ article.title }}</div>
      <div style="color: #909399; margin-bottom: 10px">{{ article.authorName }} · {{ article.createTime }}</div>
      <el-divider />
      <div style="white-space: pre-wrap" v-html="article.content"></div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="open = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listPendingBizArticleReview, reviewBizArticle, getBizArticle } from '@/api/biz/article'

export default {
  name: 'BizArticleReview',
  data() {
    return {
      loading: false,
      list: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        articleTitle: undefined,
        authorName: undefined
      },
      open: false,
      article: {}
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listPendingBizArticleReview(this.queryParams).then(res => {
        this.list = res.rows || []
        this.total = res.total || 0
        this.loading = false
      }).catch(() => {
        this.loading = false
      })
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.queryParams.articleTitle = undefined
      this.queryParams.authorName = undefined
      this.handleQuery()
    },
    handleApprove(row) {
      this.$prompt('请输入通过说明（可选）', '审核通过', { confirmButtonText: '确定', cancelButtonText: '取消', inputType: 'textarea' })
        .then(({ value }) => reviewBizArticle({ articleId: row.articleId, approved: true, reason: value }))
        .then(() => {
          this.$modal.msgSuccess('已通过')
          this.getList()
        })
    },
    handleReject(row) {
      this.$prompt('请输入驳回原因（必填）', '审核驳回', { confirmButtonText: '确定', cancelButtonText: '取消', inputType: 'textarea', inputPattern: /.+/, inputErrorMessage: '请输入原因' })
        .then(({ value }) => reviewBizArticle({ articleId: row.articleId, approved: false, reason: value }))
        .then(() => {
          this.$modal.msgSuccess('已驳回')
          this.getList()
        })
    },
    handleDetail(row) {
      getBizArticle(row.articleId).then(res => {
        this.article = res.data || {}
        this.open = true
      })
    }
  }
}
</script>

