package com.example.mstong_compose_bootcamp.ui.theme
import androidx.compose.ui.graphics.Color

/**
 * 全域色票（Design Token）定義
 *
 * 集中管理 App 中所有 UI 元件會用到的顏色常數，讓各 Composable 透過 `AppColors.XXX` 引用，
 * 而不是在每個元件內各自寫死 `Color(0xFF......)`。日後若要調整品牌色，只需修改此處即可全域生效。
 *
 * ### 目前主要使用者
 * - [com.example.mstong_compose_bootcamp.ui.components.HMTag]：`Green` / `Blue` / `MainColor` 表示難度，`GrayBg` 作底色。
 * - [com.example.mstong_compose_bootcamp.ui.components.HMQuestionItemRow]：`Gray01` 作統計文字顏色。
 * - [com.example.mstong_compose_bootcamp.ui.components.HMSearchBox]：`Gray02` / `GrayBg` 作預設提示文字與背景。
 * - [com.example.mstong_compose_bootcamp.ui.components.HMClockIn]：`Black` 作文字顏色。
 * - [com.example.mstong_compose_bootcamp.ui.pages.HMBanner]：`Red` / `White` 作輪播指示器顏色。
 * - [com.example.mstong_compose_bootcamp.ui.pages.HMHomeCategorySection]：`Black` / `Gray01` / `GrayBorder` 作頁籤樣式。
 * - [com.example.mstong_compose_bootcamp.ui.pages.Homepages]：`GrayBg` / `GrayBorder` 作列表背景與分隔線。
 *
 * ### 💡 Compose 初學者重點
 * - `Color(0xFFFA6D1D)` 的格式為 `0xAARRGGBB`：前兩位 `FF` 是不透明度（Alpha），後六位才是常見的 RGB 色碼 `#FA6D1D`。
 * - 本專案目前以簡單的 `object` 管理顏色；正式專案通常會進一步接入 `MaterialTheme(colorScheme = ...)`，
 *   以便支援深色模式（Dark Mode），並讓 Material 3 元件（如 `Button`、`NavigationBar`）自動套用主題色。
 * - 本物件**不是** `@Composable`，只提供常數，可在任何地方（包括非 Composable 函式）直接讀取。
 */
object AppColors {
    val MainColor = Color(0xFFFA6D1D)       // 主题橙色
    val Green = Color(0xFF41B883)            // 绿色
    val Blue = Color(0xFF3266EE)             // 蓝色
    val BlueBg = Color(0xFFEDF2FF)           // 蓝色背景
    val Purple = Color(0xFF9B59B6)           // 紫色
    val Black = Color(0xFF131313)            // 黑色
    val White = Color.White                  // 白色
    val Gray01 = Color(0xFF979797)           // 灰色1
    val Gray02 = Color(0xFF848484)           // 灰色2
    val Gray03 = Color(0xFF666666)           // 灰色3
    val GrayBg = Color(0xFFF3F4F5)          // 灰色背景
    val GrayBorder = Color(0xFFE8E7EE)       // 灰色边框
    val HomeGray = Color(0xFFEDECF2)         // 首页灰色
    val Red = Color.Red                      // 红色（目前用於輪播指示器選中態）
}
