<template>
  <div>
    <!-- Loading Overlay -->
    <div v-if="loading" class="loading-overlay">
      <div class="loading-box">
        <div class="spinner-border text-primary mb-3" role="status" />
        <div class="loading-text">後端啟動中，請稍候…</div>
      </div>
    </div>

    <!-- Main App -->
    <MainContent v-else />
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { initialApi } from '../../api/initial'
import MainContent from './components/MainContent.vue'

export default defineComponent({
  name: 'App',
  components: {
    MainContent
  },
  data() {
    return {
      loading: true
    }
  },
  mounted() {
    console.log('後端已啟動，開始初始化')
    this.initial()
  },
  methods: {
    async initial() {
      try {
        await initialApi()
        this.loading = false // 後端 ready
        console.log('後端初始化完成')
      } catch (e) {
        console.log('後端尚未就緒，重試中…')
        setTimeout(() => this.initial(), 1000)
      }
    }
  }
})
</script>

<style scoped>
.loading-overlay {
  position: fixed;
  inset: 0;
  background: rgba(255, 255, 255, 0.85);
  z-index: 9999;

  display: flex;
  align-items: center;
  justify-content: center;
}

.loading-box {
  text-align: center;
}

.loading-text {
  font-size: 0.95rem;
  color: #555;
}
</style>
