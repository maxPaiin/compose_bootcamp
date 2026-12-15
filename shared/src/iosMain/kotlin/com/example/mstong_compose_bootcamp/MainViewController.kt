package com.example.mstong_compose_bootcamp

import androidx.compose.ui.window.ComposeUIViewController

/**
 * iOS 端的 Compose 進入點。
 *
 * 將共享的 [App] Composable 包裝成 iOS 原生的 `UIViewController`，
 * 供 `iosApp/iosApp/ContentView.swift` 中的 SwiftUI 程式碼嵌入顯示。
 * 角色相當於 Android 端 `MainActivity` 中的 `setContent { ... }`。
 */
fun MainViewController() = ComposeUIViewController { App() }
