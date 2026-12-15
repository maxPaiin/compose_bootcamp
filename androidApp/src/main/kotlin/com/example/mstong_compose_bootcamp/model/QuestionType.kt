package com.example.mstong_compose_bootcamp.model

import kotlinx.serialization.Serializable

/**
 * 題目「分類」資料模型
 *
 * 描述題庫的一個技術分類（例如 `ArkTS`、`ArkUI`、`鸿蒙`、`HTML5`），
 * 由 [com.example.mstong_compose_bootcamp.ui.pages.HMHomeCategorySection] 用來動態產生首頁橫向分類頁籤（`Tab`）。
 *
 * ### 欄位如何影響畫面
 * - [name] → 顯示為頁籤文字。
 * - [displayNewestFlag] → 等於 `1` 時，在頁籤文字右側附加「NEW」角標圖片（`ic_home_new`）。
 * - [id] → 目前 UI 未直接使用，預留給點擊分類後向後端查詢該分類題目列表。
 *
 * ### 💡 Compose 初學者重點
 * - 「資料決定畫面」：Composable 不直接寫死五個 `Tab`，而是對 `List<QuestionType>` 做 `forEachIndexed` 動態產生，
 *   日後資料改從網路取得時，UI 程式碼完全不需修改。
 *
 * @property id 分類唯一識別碼。
 * @property name 分類顯示名稱。
 * @property displayNewestFlag 是否顯示「NEW」最新標記：`0` 否、`1` 是。
 */
@Serializable
data class QuestionType(
    val id : Int ,
    val name : String ,
    val displayNewestFlag: Int
)
