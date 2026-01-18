# 📦 SQLite 資料庫設計文件

## 資料庫基本資訊

- **資料庫種類**：SQLite3
- **資料庫名稱**：`todolist`
- **資料庫位置**：`localhost`

---

## 📁 資料表結構

### 1. `tbl_setting` - 通用設定檔

| 欄位名稱           | 資料型別     | 說明    | 限制           |
|----------------|----------|-------|--------------|
| fld_setting_id | TEXT(36) | 設定 ID | PRIMARY KEY  |
| fld_key        | TEXT(30) | 設定主鑰  | UNIQUE INDEX |
| fld_value      | TEXT(30) | 設定內容  | NOT NULL     |
| fld_cr_time    | LONG     | 新增日期  | NOT NULL     |
| fld_ch_time    | LONG     | 修改日期  | NOT NULL     |

- **初始化語法**：

```sql
CREATE TABLE IF NOT EXISTS tbl_setting(
    fld_setting_id TEXT(36) NOT NULL,
    fld_key TEXT(30) NOT NULL,
    fld_value TEXT(30) NOT NULL,
    fld_cr_time INTEGER NOT NULL,
    fld_ch_time INTEGER NOT NULL,
    UNIQUE(fld_key)
);
```
### 2. `tbl_status` - 狀態

| 欄位名稱          | 資料型別     | 說明    | 限制          |
|---------------|----------|-------|-------------|
| fld_status_id | TEXT(36) | 狀態 ID | PRIMARY KEY |
| fld_name      | TEXT(36) | 狀態名稱  | NOT NULL    |
| fld_color     | TEXT(7)  | 狀態顏色  | NOT NULL    |
| fld_active    | TEXT(1)  | 是否啟用  | NOT NULL    |
| fld_order     | LONG     | 狀態排序  | NOT NULL    |
| fld_cr_time   | LONG     | 新增日期  | NOT NULL    |
| fld_ch_time   | LONG     | 修改日期  | NOT NULL    |

```sql
CREATE TABLE IF NOT EXISTS tbl_status(
    fld_status_id TEXT(36) PRIMARY KEY,
    fld_name TEXT(36) NOT NULL,
    fld_color TEXT(7) NOT NULL,
    fld_active TEXT(1) NOT NULL,
    fld_order INTEGER NOT NULL,
    fld_cr_time INTEGER NOT NULL,
    fld_ch_time INTEGER NOT NULL
);
```
---

### 3. `tbl_task` - 任務

| 欄位名稱          | 資料型別      | 說明    | 限制          |
|---------------|-----------|-------|-------------|
| fld_task_id   | TEXT(36)  | 任務 ID | PRIMARY KEY |
| fld_title     | TEXT(200) | 任務名稱  | NOT NULL    |
| fld_content   | BLOB      | 任務內容  | NOT NULL    |
| fld_status_id | TEXT(36)  | 狀態 ID | FOREIGN KEY |
| fld_active    | TEXT(1)   | 是否啟用  | NOT NULL    |
| fld_notify    | TEXT(1)   | 是否通知  | NOT NULL    |
| fld_due_date  | LONG      | 到期日   | NOT NULL    |
| fld_order     | LONG      | 任務排序  | NOT NULL    |
| fld_cr_time   | LONG      | 新增日期  | NOT NULL    |
| fld_ch_time   | LONG      | 修改日期  | NOT NULL    |

```sql
CREATE TABLE IF NOT EXISTS tbl_task(
    fld_task_id TEXT(36) PRIMARY KEY,
    fld_title TEXT(200) NOT NULL,
    fld_content BLOB NOT NULL,
    fld_status_id TEXT(36) NOT NULL,
    fld_active TEXT(1) NOT NULL,
    fld_notify TEXT(1) NOT NULL,
    fld_due_date INTEGER NOT NULL,
    fld_order INTEGER NOT NULL,
    fld_cr_time INTEGER NOT NULL,
    fld_ch_time INTEGER NOT NULL
);
```
---

## 📌 備註

- 所有 ID 欄位皆使用 UUID 格式（TEXT 長度 36）
- 時間欄位皆以 UNIX timestamp（LONG）儲存
- `fld_active` 欄位使用 `'Y'` / `'N'` 表示啟用狀態
- `fld_notify` 欄位使用 `'Y'` / `'N'` 表示任務是否開啟通知功能

---