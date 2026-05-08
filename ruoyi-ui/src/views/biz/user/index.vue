<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" size="small">
      <el-form-item label="关键字">
        <el-input v-model="queryParams.keyword" placeholder="昵称/账号/邮箱/ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="queryParams.banned" placeholder="全部" clearable>
          <el-option label="正常" :value="0" />
          <el-option label="封禁" :value="1" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="list">
      <el-table-column label="ID" prop="id" width="80" />
      <el-table-column label="账号" prop="username" min-width="140" />
      <el-table-column label="昵称" prop="nickname" min-width="140" />
      <el-table-column label="邮箱" prop="email" min-width="180" />
      <el-table-column label="角色" prop="role" width="120" />
      <el-table-column label="状态" width="100">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.banned === 1" type="danger">封禁</el-tag>
          <el-tag v-else type="success">正常</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="创建时间" prop="createTime" width="180" />
      <el-table-column label="操作" width="220" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-view" @click="handleView(scope.row)">详情</el-button>
          <el-button
            v-if="scope.row.banned !== 1"
            v-hasPermi="['biz:user:ban']"
            size="mini"
            type="text"
            icon="el-icon-lock"
            @click="handleBan(scope.row)"
          >封禁</el-button>
          <el-button
            v-else
            v-hasPermi="['biz:user:unban']"
            size="mini"
            type="text"
            icon="el-icon-unlock"
            @click="handleUnban(scope.row)"
          >解封</el-button>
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

    <el-dialog title="用户详情" :visible.sync="open" width="600px" append-to-body>
      <el-form label-width="100px">
        <el-form-item label="ID">{{ current.id }}</el-form-item>
        <el-form-item label="账号">{{ current.username }}</el-form-item>
        <el-form-item label="昵称">{{ current.nickname }}</el-form-item>
        <el-form-item label="邮箱">{{ current.email }}</el-form-item>
        <el-form-item label="角色">{{ current.role }}</el-form-item>
        <el-form-item label="状态">
          <el-tag v-if="current.banned === 1" type="danger">封禁</el-tag>
          <el-tag v-else type="success">正常</el-tag>
        </el-form-item>
        <el-form-item v-if="current.banned === 1" label="原因">{{ current.banReason }}</el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="open = false">关 闭</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBizUser, getBizUser, banBizUser, unbanBizUser } from '@/api/biz/user'

export default {
  name: 'BizUser',
  data() {
    return {
      loading: false,
      list: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        keyword: undefined,
        banned: undefined
      },
      open: false,
      current: {}
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listBizUser(this.queryParams).then(res => {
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
      this.queryParams.keyword = undefined
      this.queryParams.banned = undefined
      this.handleQuery()
    },
    handleView(row) {
      getBizUser(row.id).then(res => {
        this.current = res.data || {}
        this.open = true
      })
    },
    handleBan(row) {
      this.$prompt('请输入封禁原因', '封禁用户', { confirmButtonText: '确定', cancelButtonText: '取消', inputType: 'textarea' })
        .then(({ value }) => {
          return banBizUser({ userId: row.id, reason: value })
        })
        .then(() => {
          this.$modal.msgSuccess('封禁成功')
          this.getList()
        })
    },
    handleUnban(row) {
      this.$prompt('请输入解封原因', '解封用户', { confirmButtonText: '确定', cancelButtonText: '取消', inputType: 'textarea' })
        .then(({ value }) => {
          return unbanBizUser({ userId: row.id, reason: value })
        })
        .then(() => {
          this.$modal.msgSuccess('解封成功')
          this.getList()
        })
    }
  }
}
</script>

