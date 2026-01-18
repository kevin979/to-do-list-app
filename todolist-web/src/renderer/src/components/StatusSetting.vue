<template>
  <div class="container-fluid">
    <h4 class="mb-4">狀態設定</h4>

    <!-- 新增狀態按鈕 -->
    <div class="mb-3">
      <button class="btn btn-success" @click="addNewStatus">新增狀態</button>
    </div>

    <!-- 狀態列表 -->
    <table class="table table-bordered table-hover text-center">
      <thead class="table-light">
        <tr>
          <th width="30%">狀態名稱</th>
          <th width="15%">狀態顏色</th>
          <th width="15%">是否啟用</th>
          <th width="15%">狀態順序</th>
          <th width="25%">操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="status in statuses" :key="status.statusId">
          <td>
            <input v-model="status.statusName" type="text" class="form-control" />
          </td>
          <td>
            <input
              v-model="status.statusColor"
              type="color"
              class="form-control form-control-color"
            />
          </td>
          <td>
            <input
              v-model="status.statusActive"
              class="form-check-input"
              type="checkbox"
              true-value="Y"
              false-value="N"
            />
          </td>
          <td>
            <input v-model.number="status.statusOrder" type="number" class="form-control" />
          </td>
          <td>
            <div class="d-flex gap-2" style="vertical-align: middle">
              <button class="btn btn-sm btn-primary" @click="updateStatus(status)">修改</button>
              <button class="btn btn-sm btn-danger" @click="deleteStatus(status.statusId)">
                刪除
              </button>
            </div>
          </td>
        </tr>
      </tbody>
    </table>

    <!-- 操作按鈕 -->
    <div class="d-flex gap-2">
      <button class="btn btn-primary" @click="saveStatuss">儲存全部</button>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { statusData } from '../../../api/data/StatusData'
import {
  findStatusApi,
  createStatusApi,
  updateStatusApi,
  deleteStatusApi
} from '../../../api/status'

export default defineComponent({
  name: 'StatusSetting',
  data() {
    return {
      statuses: Array<statusData>()
    }
  },
  mounted() {
    this.findStatuss()
  },
  methods: {
    async findStatuss() {
      try {
        const response = await findStatusApi()
        console.log('API 回應:', response.data)

        // 處理統一回應格式 {"status": 狀態, "body": 物件}
        const apiResponse = response.data

        if (apiResponse.status === '0') {
          const statusesData = apiResponse.body

          // 確保 body 是陣列
          if (Array.isArray(statusesData)) {
            this.statuses = statusesData.map(
              (item: statusData) =>
                new statusData(
                  item.statusId,
                  item.statusName,
                  item.statusColor,
                  item.statusActive,
                  item.statusOrder
                )
            )
          } else {
            console.warn('API body 不是陣列格式:', statusesData)
            this.statuses = []
          }
        } else {
          console.error('API 回應狀態錯誤:', apiResponse.status)
          this.statuses = []
        }
      } catch (error) {
        console.error('載入狀態失敗:', error)
        this.statuses = []
      }
    },
    addNewStatus() {
      const newstatus = new statusData(
        '', // statusId 由後端生成
        '新狀態',
        '#007bff',
        'Y',
        this.statuses.length + 1
      )
      this.statuses.push(newstatus)
    },
    async updateStatus(status: statusData) {
      try {
        const response = await updateStatusApi(status)
        const apiResponse = response.data

        if (apiResponse.status === '0') {
          console.log('狀態修改成功')
          // 重新載入資料
          this.findStatuss()
        } else {
          console.error('狀態修改失敗:', apiResponse.status)
        }
      } catch (error) {
        console.error('修改狀態失敗:', error)
      }
    },
    async deleteStatus(statusId: string) {
      if (confirm('確定要刪除此狀態嗎？')) {
        try {
          let isDeleteSuccess = true
          let apiStatus = ''
          if (statusId !== '') {
            const response = await deleteStatusApi(statusId)
            const apiResponse = response.data
            isDeleteSuccess = apiResponse.status === '0'
            apiStatus = apiResponse.status
          }

          if (isDeleteSuccess) {
            console.log('狀態刪除成功')
            // 從本地陣列中移除
            this.statuses = this.statuses.filter((status) => status.statusId !== statusId)
          } else {
            console.error('狀態刪除失敗:', apiStatus)
          }
        } catch (error) {
          console.error('刪除狀態失敗:', error)
        }
      }
    },
    async saveStatuss() {
      try {
        for (const status of this.statuses) {
          console.log('status = ' + JSON.stringify(status))
          if (status.statusId) {
            // 更新現有狀態
            await updateStatusApi(status)
          } else {
            // 新增狀態
            await createStatusApi(status)
          }
        }
        console.log('所有狀態儲存成功')
        // 重新載入資料
        this.findStatuss()
      } catch (error) {
        console.error('儲存狀態失敗:', error)
      }
    }
  }
})
</script>

<style scoped>
table {
  font-size: 0.95rem;
}

.form-control-color {
  width: 60px;
  height: 38px;
}

.form-check-input {
  cursor: pointer;
}

table th,
table td {
  text-align: center;
  vertical-align: middle !important;
}
</style>
