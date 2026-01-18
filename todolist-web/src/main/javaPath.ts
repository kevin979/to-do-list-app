import path from 'path'
import { app } from 'electron'

export function getJavaPath(): string {
  const isDev = process.env.NODE_ENV === 'development' || !app.isPackaged
  const platform = process.platform

  let javaRelativePath = ''

  if (platform === 'win32') {
    javaRelativePath = path.join('resources', 'jre', 'bin', 'java.exe')
  } else if (platform === 'darwin') {
    javaRelativePath = path.join('resources', 'jre', 'bin', 'java')
  } else if (platform === 'linux') {
    javaRelativePath = path.join('resources', 'jre', 'bin', 'java')
  } else {
    throw new Error(`Unsupported platform: ${platform}`)
  }

  const javaPath = isDev
    ? path.resolve(__dirname, '../../', javaRelativePath)
    : path.join(process.resourcesPath, javaRelativePath)

  return javaPath
}
