# 🧩 Component 文件：StatusComponent

## 類別名稱
`StatusComponent`

## 功能說明
此元件負責處理與狀態排序相關的邏輯，主要用途為取得目前狀態資料表中最大的排序值（`statusOrder`），以便後續新增狀態時能正確遞增排序。

---

## 📦 方法：`findMaxOrder()`

### 回傳型別
`Long`

### 功能描述
查詢 `StatusTable` 中目前最大的 `statusOrder` 值，若資料表為空則回傳預設值 `1`。

---
