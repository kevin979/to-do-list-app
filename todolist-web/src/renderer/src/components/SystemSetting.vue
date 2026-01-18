<template>
  <div class="container-fluid">
    <h4 class="mb-4">系統設定</h4>

    <!-- 設定列表 -->
    <table class="table table-bordered table-hover table-sm" style="text-align: center">
      <thead class="table-light">
        <tr>
          <th width="20%">設定項目</th>
          <th width="20%">設定值</th>
          <th width="30%">新增時間</th>
          <th width="30%">修改時間</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="setting in settings" :key="setting.settingId">
          <td>{{ setting.settingKey }}</td>
          <td>{{ setting.settingValue }}</td>
          <td>{{ setting.settingCrTime }}</td>
          <td>{{ setting.settingChTime }}</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>
<script lang="ts">
import { defineComponent } from 'vue'
import { SettingData } from '../../../api/data/SettingData'
import { findSettingApi } from '../../../api/setting'

export default defineComponent({
  name: 'SystemSetting',
  data() {
    return {
      settings: Array<SettingData>()
    }
  },
  mounted() {
    console.log('find setting')
    this.findSetting()
  },
  methods: {
    async findSetting() {
      try {
        const response = await findSettingApi()
        console.log('API 回應:', response.data)

        // 處理統一回應格式 {"status": 狀態, "body": 物件}
        const apiResponse = response.data

        if (apiResponse.status === '0') {
          const settingsData = apiResponse.body
          this.settings = new Array<SettingData>()
          // 確保 body 是陣列
          if (Array.isArray(settingsData)) {
            settingsData.forEach((item: SettingData) => {
              this.settings.push(
                new SettingData(
                  item.settingId,
                  item.settingKey,
                  item.settingValue,
                  item.settingCrTime,
                  item.settingChTime
                )
              )
            })
          } else {
            console.warn('API body 不是陣列格式:', settingsData)
            this.settings = []
          }
        } else {
          console.error('API 回應狀態錯誤:', apiResponse.status)
          this.settings = []
        }
      } catch (error) {
        console.error('載入設定失敗:', error)
        this.settings = []
      }
    }
  }
})
</script>

<style scoped>
table {
  font-size: 0.95rem;
}
</style>
