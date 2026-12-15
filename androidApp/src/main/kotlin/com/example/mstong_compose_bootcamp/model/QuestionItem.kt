package com.example.mstong_compose_bootcamp.model

import kotlinx.serialization.Serializable

/**
 * 面試題「列表條目」資料模型
 *
 * 描述題庫列表中**單一道題目**的摘要資訊，是 UI 層顯示題目卡片所需的最小資料集合。
 *
 * ### 資料流向
 * ```
 * (未來) 後端 API JSON ──反序列化──▶ List<QuestionItem>
 *                                       │
 *   Homepages 的 LazyColumn ── items() ─┘──▶ HMQuestionItemRow(item)
 *                                                └──▶ HMTag(difficulty = item.difficulty)
 * ```
 * - 目前由 [com.example.mstong_compose_bootcamp.ui.pages.Homepages] 內的 `mockItems` 建立模擬資料。
 * - [com.example.mstong_compose_bootcamp.ui.components.HMQuestionItemRow] 讀取 `stem`、`difficulty`、`likeCount`、`views`、`readFlag` 來渲染畫面。
 *
 * ### 💡 Compose 初學者重點
 * - `@Serializable`（kotlinx.serialization）讓此類別可以直接與 JSON 互相轉換，為日後串接網路 API 預作準備。
 * - `data class` 會自動產生 `equals()`；Compose 在**重組（Recomposition）**時會用它比較新舊參數，
 *   若 `QuestionItem` 內容沒變，`HMQuestionItemRow` 就有機會被跳過不重繪，提升效能。
 * - 所有欄位皆為 `val`（不可變），這是 Compose 推薦的作法：要改資料就產生新物件，讓 Compose 能偵測到變化。
 *
 * @property id 題目唯一識別碼。
 * @property stem 題幹（題目文字）。
 * @property difficulty 難度等級 `1..5`（1–2 簡單、3–4 一般、5 困難），由 `HMTag` 轉換成文字與顏色。
 * @property likeCount 點讚數。
 * @property views 瀏覽數。
 * @property readFlag 是否已看過：`0` 未看、`1` 已看（`1` 時列表顯示「已看过」）。
 * @property likeFlag 目前使用者是否已點讚：`0` 否、`1` 是。
 * @property collectFlag 目前使用者是否已收藏：`0` 否、`1` 是。
 */
@Serializable
data class QuestionItem(
    val id: String,
    /** 题干 */
    val stem: String,
    /** 难度 */
    val difficulty: Int = 0,
    /** 点赞数 */
    val likeCount: Int = 0,
    /** 浏览数 */
    val views: Int = 0,
    /** 是否已看 0-未看 1-已看 */
    val readFlag: Int = 0,
    /** 是否点赞 0-否 1-是 */
    val likeFlag: Int = 0,
    /** 是否收藏 0-否 1-是 */
    val collectFlag: Int = 0
)
