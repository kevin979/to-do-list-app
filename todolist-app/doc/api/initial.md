# 📡 API 文件：初始化資料 `/initial`

## 方法
`GET`

## URI路徑
`/initial`

## Class類別
`SettingService.initialData`

## 說明
此 API 用於應用啟動時的初始化流程。當系統尚未完成初始化時，會自動建立預設設定與狀態資料。若已初始化，則不執行任何資料寫入。

---

## ✅ 功能邏輯

- 檢查 `tbl_setting` 中是否存在 `INITIAL_STATUS` 設定值。
- 若尚未初始化（`INITIAL_STATUS = N`），則執行以下動作：
    - 寫入預設設定值：
        - `VERSION`：應用版本（從 `ktor.application.version` 讀取）
        - `AUTO_UPDATE`：是否自動更新（預設為 `N`）
        - `INITIAL_STATUS`：初始化狀態（設為 `Y`）
    - 寫入預設狀態資料：
        - `待辦`：顏色 `#AAAAAA`
        - `執行中`：顏色 `#00DD00`
        - `已完成`：顏色 `#FF0000`
        - `暫停`：顏色 `#000088`

---

## 🧾 Response 結構

```json
{
  "status": "SUCCESS",
  "body": null
}
```