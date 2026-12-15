package com.example.mstong_compose_bootcamp.ui.pages

import androidx.compose.material3.Text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

/**
 * 首頁佔位頁面（對應路由 [com.example.mstong_compose_bootcamp.ui.navigation.Routes.HOME]）
 *
 * 目前在 [MainScreen] 的 `NavHost` 中作為「首頁」分頁的掛載目標，
 * 僅以全螢幕置中的 `"Home"` 文字作為開發階段的佔位視圖。
 *
 * > **備註**：完整版首頁介面目前開發於 [Homepages]（位於 `Homepages.kt`），待開發與佈局調整完成後可接入此路由，
 * > 屆時只需把 [MainScreen] 中的 `composable(Routes.HOME) { HomePage() }` 改為 `{ Homepages() }`。
 *
 * ### 💡 Compose 初學者重點（本檔四個佔位頁面共通）
 * - **`Box` 是「疊放容器」**：子元件預設疊在左上角；設定 `contentAlignment = Alignment.Center` 後，
 *   所有子元件都會被放到 `Box` 的正中央。
 * - **`Modifier.fillMaxSize()`**：讓 `Box` 撐滿父容器（此處為 `NavHost` 給的整個內容區），
 *   否則 `Box` 只會「包住內容」那麼大，文字就不會出現在螢幕正中間。
 * - 佔位頁面（Placeholder）是常見的開發手法：先把導航骨架跑通，再逐頁替換成真正的 UI。
 * - 本檔名為 `LoginAndMinePage.kt`，但目前實際存放的是四個分頁的佔位 Composable。
 */
@Composable
fun HomePage(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text("Home")
    }
}

/**
 * 項目分頁佔位頁面（對應路由 [com.example.mstong_compose_bootcamp.ui.navigation.Routes.PROJECT]）
 *
 * 在 [MainScreen] 的 `NavHost` 中掛載於底部導航欄「項目」分頁，
 * 預計用於展示實戰項目列表與相關題庫內容；目前為開發階段佔位頁面，僅於畫面中央顯示 `"Project"` 文字。
 *
 * 佈局寫法（`Box` + `fillMaxSize` + `Alignment.Center`）的說明請參考 [HomePage]。
 */
@Composable
fun ProjectPage(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text("Project")
    }
}

/**
 * 面經分頁佔位頁面（對應路由 [com.example.mstong_compose_bootcamp.ui.navigation.Routes.INTERVIEW]）
 *
 * 在 [MainScreen] 的 `NavHost` 中掛載於底部導航欄「面經」分頁，
 * 預計用於展示面試經驗分享文章與檢索功能；目前為開發階段佔位頁面，僅於畫面中央顯示 `"Interview"` 文字。
 *
 * 佈局寫法（`Box` + `fillMaxSize` + `Alignment.Center`）的說明請參考 [HomePage]。
 */
@Composable
fun InterviewPage(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text("Interview")
    }
}

/**
 * 「我的」個人中心佔位頁面（對應路由 [com.example.mstong_compose_bootcamp.ui.navigation.Routes.MINE]）
 *
 * 在 [MainScreen] 的 `NavHost` 中掛載於底部導航欄「我的」分頁，
 * 預計用於承載使用者登入狀態、個人資訊、打卡與收藏紀錄等功能；目前為開發階段佔位頁面，僅於畫面中央顯示 `"My page"` 文字。
 *
 * 佈局寫法（`Box` + `fillMaxSize` + `Alignment.Center`）的說明請參考 [HomePage]。
 */
@Composable
fun MinePage(){
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){
        Text("My page")
    }
}
