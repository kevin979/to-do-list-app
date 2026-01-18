import axios from 'axios'

const api = axios.create({
  baseURL: 'http://127.0.0.1:9999/api',
  timeout: 10000,
  headers: {
    'Content-Type': 'application/json'
  }
})

api.interceptors.request.use((config) => {
  console.log('即將送出請求:', config)
  return config
})

export default api
