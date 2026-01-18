import api from './index'
import { taskData } from './data/TaskData'

export const findTaskApi = () => {
  return api.get('/find/task')
}

export const createTaskApi = (taskData: taskData) => {
  return api.post('/add/task', { body: taskData })
}

export const updateTaskApi = (taskData: taskData) => {
  return api.put('/modify/task', { body: taskData })
}
