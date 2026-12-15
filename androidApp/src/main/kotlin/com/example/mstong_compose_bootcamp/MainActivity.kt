package com.example.mstong_compose_bootcamp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.mstong_compose_bootcamp.ui.pages.MainScreen

/**
 * Android 端唯一的 Activity（App 啟動進入點）
 *
 * 在 `AndroidManifest.xml` 中註冊為 `LAUNCHER` Activity，使用者點擊 App 圖示後系統會建立它並呼叫 [onCreate]。
 * 它是「傳統 Android View 世界」與「Jetpack Compose 世界」之間的**橋樑**：
 *
 * ```
 * Android 系統 ─▶ MainActivity.onCreate()
 *                      └─ setContent { ... }      ← 從這裡開始進入 Compose
 *                              └─ MainScreen()    ← 整棵 Composable UI 樹的根節點
 * ```
 *
 * ### 執行步驟
 * 1. `enableEdgeToEdge()`：讓 App 內容延伸到狀態列與導航列底下（全螢幕沉浸式），
 *    之後由各頁面自行透過 `Scaffold` 的 `innerPadding` 或 `statusBarsPadding()` 避開系統列。
 * 2. `setContent { MainScreen() }`：把 [MainScreen] 設為此 Activity 的畫面內容。
 *
 * ### 💡 Compose 初學者重點
 * - 單一 Activity 架構（Single-Activity）：整個 App 只有這一個 Activity，頁面切換交給 Navigation Compose 的 `NavHost` 處理，
 *   而不是像傳統 Android 那樣每個頁面一個 Activity。
 * - `setContent {}` 的 Lambda 是一個 `@Composable` 區塊，只有在這種區塊內才能呼叫其他 `@Composable` 函式。
 * - `MainActivity` 本身**不是** Composable，它只負責「掛載」Compose UI。
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            MainScreen()
        }
    }
}

@Preview
@Composable
fun AppAndroidPreview() {
    MainScreen()
}
