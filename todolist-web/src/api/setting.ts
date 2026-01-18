import api from './index'

export const findSettingApi = () => {
  return api.get('/find/setting')
}
