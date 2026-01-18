<template>
  <div class="container-fluid">
    <h4 class="mb-4">任務設定</h4>

    <table class="table table-bordered table-hover align-middle">
      <tbody>
        <!-- 任務標題 -->
        <tr>
          <th class="table-label">任務標題</th>
          <td colspan="5">
            <input v-model="localTask.taskTitle" type="text" class="form-control" />
          </td>
        </tr>

        <!-- 任務狀態 -->
        <tr>
          <th class="table-label">任務狀態</th>
          <td colspan="5">
            <div class="w-50">
              <select v-model="localTask.statusId" class="form-select form-select-sm">
                <option value=""></option>
                <option v-for="status in statuses" :key="status.statusId" :value="status.statusId">
                  {{ status.statusName }}
                </option>
              </select>
            </div>
          </td>
        </tr>

        <!-- 任務內容 -->
        <tr>
          <th class="table-label">任務內容</th>
          <td colspan="5">
            <textarea v-model="localTask.taskContent" class="form-control" rows="3"></textarea>
          </td>
        </tr>

        <!-- 設定群組 -->
        <tr>
          <th class="table-label">是否啟用</th>
          <td class="text-center">
            <input v-model="localTask.taskActive" type="checkbox" class="form-check-input" />
          </td>

          <th class="table-label">是否通知</th>
          <td class="text-center">
            <input v-model="localTask.taskNotify" type="checkbox" class="form-check-input" />
          </td>

          <th class="table-label">到期日</th>
          <td>
            <input
              v-model="localTask.taskDueDate"
              type="date"
              class="form-control form-control-sm"
            />
          </td>
        </tr>

        <!-- 操作按鈕 -->
        <tr>
          <td colspan="6">
            <div class="d-flex gap-2" style="vertical-align: middle">
              <button class="btn btn-success" @click="saveTask()">儲存</button>
              <button class="btn btn-danger" @click="reset()">重置</button>
            </div>
          </td>
        </tr>
      </tbody>
    </table>
    <span style="display: none">{{ localTask.taskId }}</span>
  </div>
</template>
<script lang="ts">
import { defineComponent, PropType } from 'vue'
import { statusData } from '../../../api/data/StatusData'
import { findStatusApi } from '../../../api/status'
import { taskData } from '../../../api/data/TaskData'
import { createTaskApi, updateTaskApi } from '../../../api/task'

export default defineComponent({
  name: 'TaskSetting',
  props: {
    task: {
      type: Object as PropType<taskData>,
      required: true
    }
  },
  data() {
    return {
      statuses: Array<statusData>(),
      localTask: {} as taskData
    }
  },
  mounted() {
    this.findStatuss()
    this.localTask = { ...this.task }
  },
  methods: {
    reset() {
      this.localTask = { ...this.task }
    },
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
    async saveTask() {
      try {
        if (this.localTask.taskId) {
          await updateTaskApi(this.localTask)
        } else {
          await createTaskApi(this.localTask)
        }
      } catch (error) {
        console.error('儲存任務失敗:', error)
      }
    }
  }
})
</script>
