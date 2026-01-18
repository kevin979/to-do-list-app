# 🌐 RESTful API 文件總覽（Ktor Routing.kt）

## 📁 檔案位置

- **檔案名稱**：`Routing.kt`
- **用途**：集中管理所有 RESTful API 的 request 入口點
- **備註**：請勿將邏輯分散至其他檔案，維護時以此為主

---

## 🔍 GET APIs

| API 路徑 | 說明 | 備註 |
|---------|------|------|
| `/initial` | 初始化資料庫與預設資料 | 用於應用啟動時檢查與建立資料表 |
| `/find/status` | 查詢狀態設定 |  |
| `/find/task` | 查詢全部任務 | 提供任務目錄清單 |
| `/find/task/detail/{id}` | 查詢任務明細 | 輸入 `taskId` 查詢任務詳細內容 |

---

## 📝 POST APIs

| API 路徑 | 說明 | 備註 |
|---------|------|------|
| `/add/status` | 新增狀態設定 | 需提供 `name`, `color`, `active`, `order` 等欄位 |
| `/add/task` | 新增任務 | 包含標題、內容、狀態、通知、到期日、標籤等資訊 |

---

## 📌 文件撰寫建議

每個 API 建議建立獨立文件，例如：

- `/docs/api/initial.md`
- `/docs/api/find_status.md`
- `/docs/api/add_task.md`

每份 API 文件可包含以下結構：

```markdown
# API: /add/task

## 方法
POST

## 說明
新增一筆任務資料，包含標題、內容、狀態、通知設定、到期日與標籤關聯。

## Request Body
json
{
  "title": "買牛奶",
  "content": "記得買低脂的",
  "statusId": "xxx-xxx",
  "active": "Y",
  "notify": "N",
  "dueDate": 1723800000,
  "order": 1
}
```