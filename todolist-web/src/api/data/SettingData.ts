export class SettingData {
  settingId: string
  settingKey: string
  settingValue: string
  settingCrTime: string
  settingChTime: string

  constructor(
    settingId: string,
    settingKey: string,
    settingValue: string,
    settingCrTime: string,
    settingChTime: string
  ) {
    this.settingId = settingId
    this.settingKey = settingKey
    this.settingValue = settingValue
    this.settingCrTime = settingCrTime
    this.settingChTime = settingChTime
  }
}
