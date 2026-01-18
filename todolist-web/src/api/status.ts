import api from './index'
import { statusData } from './data/StatusData'

export const findStatusApi = () => {
  return api.get('/find/status')
}

export const createStatusApi = (statusData: statusData) => {
  return api.post('/add/status', { body: statusData })
}

export const updateStatusApi = (statusData: statusData) => {
  return api.put('/modify/status', { body: statusData })
}

export const deleteStatusApi = (statusId: string) => {
  return api.delete('/remove/status/' + statusId)
}
