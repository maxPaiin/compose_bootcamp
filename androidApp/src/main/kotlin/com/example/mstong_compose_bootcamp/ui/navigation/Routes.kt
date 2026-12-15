package com.example.mstong_compose_bootcamp.ui.navigation

/**
 * 全域路由常數表（Navigation Route 名稱的唯一來源）
 *
 * 在 Jetpack Navigation Compose 中，每個「頁面目的地（destination）」都以一個 **字串路由（route）** 作為身分證，
 * 本物件集中定義專案中所有分頁的路由字串，供下列兩處共同引用：
 * 1. [com.example.mstong_compose_bootcamp.ui.pages.MainScreen] 中的 `NavHost { composable(Routes.XXX) { ... } }`：
 *    **註冊**「路由 → 頁面 Composable」的對應關係。
 * 2. [com.example.mstong_compose_bootcamp.ui.pages.TabItem.route] 與 `navController.navigate(Routes.XXX)`：
 *    **觸發**跳轉，並比對目前所在路由以決定底部頁籤的選中狀態。
 *
 * ### 路由對照表
 * | 常數 | 路由字串 | 對應頁面 | 底部頁籤 |
 * | :--- | :--- | :--- | :--- |
 * | [HOME] | `"home"` | `HomePage`（起始目的地 `startDestination`） | 首页 |
 * | [PROJECT] | `"project"` | `ProjectPage` | 项目 |
 * | [INTERVIEW] | `"interview"` | `InterviewPage` | 面经 |
 * | [MINE] | `"mine"` | `MinePage` | 我的 |
 *
 * ### 💡 Compose 初學者重點
 * - **為什麼用 `object` + `const val`？** `object` 是 Kotlin 的單例，`const val` 是編譯期常數；
 *   把路由字串集中管理，可以避免在多處手打 `"home"` 造成拼字錯誤（打錯時編譯器會直接報錯，而不是執行時找不到頁面）。
 * - 本類別**不是** `@Composable`，它不繪製任何 UI，只是純資料設定。
 * - 若日後需要帶參數的路由（如題目詳情頁 `"detail/{id}"`），也建議在此新增常數與組裝函式，維持單一來源。
 */
object Routes {
    /** 首頁分頁路由；同時是 `NavHost` 的起始目的地（App 啟動後預設顯示的頁面）。 */
    const val HOME = "home"

    /** 「項目」分頁路由，對應 `ProjectPage`。 */
    const val PROJECT = "project"

    /** 「面經」（面試經驗）分頁路由，對應 `InterviewPage`。 */
    const val INTERVIEW = "interview"

    /** 「我的」個人中心分頁路由，對應 `MinePage`。 */
    const val MINE = "mine"
}
