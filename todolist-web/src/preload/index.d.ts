import { ElectronAPI } from '@electron-toolkit/preload'

// electron-env.d.ts
export interface IElectronAPI {
  onBackendReady: (callback: () => void) => void
  // 如果你還有其他方法，也可以在這裡補上
}

declare global {
  interface Window {
    electron: ElectronAPI
    api: unknown
    electronAPI: IElectronAPI
  }
}
