<template>
  <div class="container-fluid vh-100">
    <div class="row h-100">
      <!-- 左側功能選單 -->
      <div v-if="showSidebar" class="col-2 bg-light border-end d-flex flex-column p-3">
        <h5 class="mb-4">功能選單</h5>
        <ul class="nav flex-column">
          <li v-for="item in menuItems" :key="item.value" class="nav-item">
            <a class="nav-link" href="#" @click="selectMenu(item.value)">
              {{ item.name }}
            </a>
          </li>
        </ul>
        <button class="btn btn-sm btn-outline-secondary mt-auto" @click="toggleSidebar">
          隱藏選單
        </button>
      </div>

      <!-- 右側主內容區 -->
      <div :class="showSidebar ? 'col-10' : 'col-12'" class="p-4">
        <button
          v-if="!showSidebar"
          class="btn btn-sm btn-outline-primary mb-3"
          @click="toggleSidebar"
        >
          顯示選單
        </button>
        <component
          :is="currentComponent"
          v-bind="currentComponent === 'TaskSetting' ? { task: emptyTask } : {}"
          @edit-task="handleEditTask"
        ></component>
      </div>
    </div>
  </div>
</template>
<script lang="ts">
import { defineComponent } from 'vue'
import SystemSetting from './SystemSetting.vue'
import StatusSetting from './StatusSetting.vue'
import TaskSetting from './TaskSetting.vue'
import TaskList from './TaskList.vue'
import { taskData } from '../../../api/data/TaskData'

export default defineComponent({
  name: 'MainContent',
  components: {
    SystemSetting,
    StatusSetting,
    TaskSetting,
    TaskList
  },
  data() {
    return {
      showSidebar: true,
      menuItems: [
        new SettingItem('系統設定', 'SystemSetting'),
        new SettingItem('狀態設定', 'StatusSetting'),
        new SettingItem('任務設定', 'TaskSetting'),
        new SettingItem('任務列表', 'TaskList')
      ],
      selectedMenu: '任務列表',
      currentComponent: '',
      emptyTask: {} as taskData
    }
  },
  mounted() {
    this.selectMenu('TaskList')
  },
  methods: {
    selectMenu(value: string) {
      this.currentComponent = value
    },
    handleEditTask(task: taskData) {
      this.emptyTask = task
      this.currentComponent = 'TaskSetting'
    },
    toggleSidebar() {
      this.showSidebar = !this.showSidebar
    }
  }
})

class SettingItem {
  public readonly name: string
  public readonly value: string

  constructor(name: string, value: string) {
    this.name = name
    this.value = value
  }
}
</script>
