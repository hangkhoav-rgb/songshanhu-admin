<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" :inline="true" size="small">
      <el-form-item label="敏感词">
        <el-input v-model="queryParams.word" placeholder="敏感词" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="分类">
        <el-input v-model="queryParams.category" placeholder="分类" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="级别">
        <el-select v-model="queryParams.level" placeholder="全部" clearable>
          <el-option label="L1" :value="1" />
          <el-option label="L2" :value="2" />
          <el-option label="L3" :value="3" />
        </el-select>
      </el-form-item>
      <el-form-item label="状态">
        <el-select v-model="queryParams.status" placeholder="全部" clearable>
          <el-option label="启用" :value="1" />
          <el-option label="停用" :value="0" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
        <el-button type="success" icon="el-icon-plus" size="mini" v-hasPermi="['biz:sensitive:add']" @click="handleAdd">新增</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="list">
      <el-table-column label="ID" prop="id" width="80" />
      <el-table-column label="敏感词" prop="word" min-width="160" />
      <el-table-column label="分类" prop="category" min-width="140" />
      <el-table-column label="级别" prop="level" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.level === 3" type="danger">L3</el-tag>
          <el-tag v-else-if="scope.row.level === 2" type="warning">L2</el-tag>
          <el-tag v-else type="info">L1</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="匹配" prop="matchType" width="110" />
      <el-table-column label="状态" prop="status" width="90">
        <template slot-scope="scope">
          <el-tag v-if="scope.row.status === 1" type="success">启用</el-tag>
          <el-tag v-else type="info">停用</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="更新时间" prop="updateTime" width="180" />
      <el-table-column label="操作" width="200" fixed="right">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" v-hasPermi="['biz:sensitive:edit']" @click="handleEdit(scope.row)">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" v-hasPermi="['biz:sensitive:remove']" @click="handleRemove(scope.row)">删除</el-button>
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

    <el-dialog :title="title" :visible.sync="open" width="600px" append-to-body>
      <el-form ref="form" :model="form" label-width="90px">
        <el-form-item label="敏感词" prop="word" :rules="[{ required: true, message: '请输入敏感词', trigger: 'blur' }]">
          <el-input v-model="form.word" />
        </el-form-item>
        <el-form-item label="分类" prop="category">
          <el-input v-model="form.category" />
        </el-form-item>
        <el-form-item label="级别" prop="level" :rules="[{ required: true, message: '请选择级别', trigger: 'change' }]">
          <el-select v-model="form.level" placeholder="请选择">
            <el-option label="L1" :value="1" />
            <el-option label="L2" :value="2" />
            <el-option label="L3" :value="3" />
          </el-select>
        </el-form-item>
        <el-form-item label="匹配" prop="matchType">
          <el-select v-model="form.matchType" placeholder="请选择">
            <el-option label="exact" value="exact" />
            <el-option label="regex" value="regex" />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-switch v-model="form.status" :active-value="1" :inactive-value="0" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listBizSensitive, getBizSensitive, addBizSensitive, updateBizSensitive, delBizSensitive } from '@/api/biz/sensitive'

export default {
  name: 'BizSensitive',
  data() {
    return {
      loading: false,
      list: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        word: undefined,
        category: undefined,
        level: undefined,
        status: undefined
      },
      open: false,
      title: '',
      form: {}
    }
  },
  created() {
    this.getList()
  },
  methods: {
    getList() {
      this.loading = true
      listBizSensitive(this.queryParams).then(res => {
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
      this.queryParams.word = undefined
      this.queryParams.category = undefined
      this.queryParams.level = undefined
      this.queryParams.status = undefined
      this.handleQuery()
    },
    handleAdd() {
      this.form = { level: 1, matchType: 'exact', status: 1 }
      this.title = '新增敏感词'
      this.open = true
    },
    handleEdit(row) {
      getBizSensitive(row.id).then(res => {
        this.form = res.data || {}
        this.title = '修改敏感词'
        this.open = true
      })
    },
    submitForm() {
      this.$refs['form'].validate(valid => {
        if (!valid) return
        const fn = this.form.id ? updateBizSensitive : addBizSensitive
        fn(this.form).then(() => {
          this.$modal.msgSuccess('保存成功')
          this.open = false
          this.getList()
        })
      })
    },
    handleRemove(row) {
      this.$modal.confirm('确认删除该敏感词吗？').then(() => {
        return delBizSensitive(row.id)
      }).then(() => {
        this.$modal.msgSuccess('删除成功')
        this.getList()
      })
    },
    cancel() {
      this.open = false
    }
  }
}
</script>

