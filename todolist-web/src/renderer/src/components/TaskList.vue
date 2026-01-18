<template>
  <div class="container-fluid">
    <h4 class="mb-4">任務列表</h4>

    <table class="table table-bordered table-hover align-middle table-sm text-center">
      <thead class="table-light">
        <tr>
          <th width="20%">任務名稱</th>
          <th width="15%">任務狀態</th>
          <th width="15%">是否啟用</th>
          <th width="15%">是否通知</th>
          <th width="20%">到期日</th>
          <th width="15%">任務順序</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="task in tasks" :key="task.taskId">
          <td>
            <a href="#" @click.prevent="editTask(task)">{{ task.taskTitle }}</a>
          </td>
          <td></td>
          <td>
            <input
              v-model="task.taskActive"
              true-value="Y"
              false-value="N"
              type="checkbox"
              class="form-check-input"
              disabled
            />
          </td>
          <td>
            <input
              v-model="task.taskNotify"
              true-value="Y"
              false-value="N"
              type="checkbox"
              class="form-check-input"
              disabled
            />
          </td>
          <td>
            <input
              v-model="task.taskDueDate"
              type="date"
              class="form-control form-control-sm"
              disabled
            />
          </td>
          <td><input v-model.number="task.taskOrder" type="number" class="form-control" /></td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
<script lang="ts">
import { defineComponent } from 'vue'
import { taskData } from '../../../api/data/TaskData'
import { findTaskApi } from '../../../api/task'

export default defineComponent({
  name: 'TaskList',
  data() {
    return {
      tasks: Array<taskData>()
    }
  },
  mounted() {
    this.findTasks()
  },
  methods: {
    async findTasks() {
      try {
        const response = await findTaskApi()
        console.log('API 回應:', response.data)

        // 處理統一回應格式 {"status": 狀態, "body": 物件}
        const apiResponse = response.data

        if (apiResponse.status === '0') {
          const tasksData = apiResponse.body

          // 確保 body 是陣列
          if (Array.isArray(tasksData)) {
            this.tasks = tasksData.map(
              (item: taskData) =>
                new taskData(
                  item.taskId,
                  item.taskTitle,
                  item.taskContent,
                  item.statusId,
                  item.taskActive,
                  item.taskNotify,
                  item.taskDueDate,
                  item.taskOrder
                )
            )
          } else {
            console.warn('API body 不是陣列格式:', tasksData)
            this.tasks = []
          }
        } else {
          console.error('API 回應狀態錯誤:', apiResponse.status)
          this.tasks = []
        }
      } catch (error) {
        console.error('載入狀態失敗:', error)
        this.tasks = []
      }
    },
    editTask(taskItem: taskData): void {
      this.$emit('edit-task', taskItem)
    }
  }
})
</script>
