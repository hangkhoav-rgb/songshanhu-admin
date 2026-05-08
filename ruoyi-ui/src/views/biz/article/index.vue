<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" size="small">
      <el-form-item label="标题">
        <el-input v-model="queryParams.title" placeholder="标题" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="作者">
        <el-input v-model="queryParams.authorName" placeholder="作者名" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="queryParams.status" placeholder="全部" clearable>
          <el-option label="发布" :value="1" />
          <el-option label="草稿/下架" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item label="时间">
        <el-date-picker
          v-model="daterange"
          size="small"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="list">
      <el-table-column label="ID" prop="id" width="80" />
      <el-table-column label="标题" prop="title" min-width="240" show-overflow-tooltip />
      <el-table-column label="作者" prop="authorName" width="140" />
      <el-table-column label="分类" prop="category" width="120" />
      <el-table-column label="状态" width="110">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === 1" type="success">发布</el-tag>
          <el-tag v-else type="info">草稿/下架</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" prop="createTime" width="180" />
      <el-table-column label="操作" width="240" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleView(scope.row)">查看</el-button>
          <el-button
            v-hasPermi="['biz:article:offline']"
            size="mini"
            type="text"
            icon="el-icon-close"
            @click="handleOffline(scope.row)"
          >下架</el-button>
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
      <div style="margin-bottom: 10px; font-weight: 600">{{ current.title }}</div>
      <div style="color: #909399; margin-bottom: 10px">{{ current.authorName }} · {{ current.createTime }}</div>
      <el-divider />
      <div style="white-space: pre-wrap" v-html="current.content"></div>
      <div slot="footer" class="dialog-footer">
        <el-button @click="open = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBizArticle, getBizArticle, offlineBizArticle } from '@/api/biz/article'

export default {
  name: 'BizArticle',
  data() {
    return {
      loading: false,
      list: [],
      total: 0,
      daterange: [],
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: undefined,
        authorName: undefined,
        status: undefined,
        params: {}
      },
      open: false,
      current: {}
    }
  },
  created() {
    this.getList()
  },
  methods: {
    addDateRange() {
      this.queryParams.params = this.queryParams.params || {}
      if (this.daterange && this.daterange.length === 2) {
        this.queryParams.params.beginTime = this.daterange[0]
        this.queryParams.params.endTime = this.daterange[1]
      } else {
        this.queryParams.params.beginTime = undefined
        this.queryParams.params.endTime = undefined
      }
    },
    getList() {
      this.loading = true
      this.addDateRange()
      listBizArticle(this.queryParams).then(res => {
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
      this.queryParams.title = undefined
      this.queryParams.authorName = undefined
      this.queryParams.status = undefined
      this.daterange = []
      this.handleQuery()
    },
    handleView(row) {
      getBizArticle(row.id).then(res => {
        this.current = res.data || {}
        this.open = true
      })
    },
    handleOffline(row) {
      this.$prompt('请输入下架原因', '下架文章', { confirmButtonText: '确定', cancelButtonText: '取消', inputType: 'textarea' })
        .then(({ value }) => {
          return offlineBizArticle({ articleId: row.id, reason: value })
        })
        .then(() => {
          this.$modal.msgSuccess('下架成功')
          this.getList()
        })
    }
  }
}
</script>

