package com.example.mstong_compose_bootcamp

import androidx.compose.ui.ExperimentalComposeUiApi
import androidx.compose.ui.window.ComposeViewport

/**
 * Web 端（Kotlin/JS 與 Kotlin/Wasm）的程式進入點。
 *
 * `ComposeViewport { ... }` 會在瀏覽器頁面（`index.html`）中建立 Compose 畫布，並把共享的 [App] Composable 渲染進去。
 * 角色相當於 Android 端 `MainActivity` 中的 `setContent { ... }`。
 */
@OptIn(ExperimentalComposeUiApi::class)
fun main() {
    ComposeViewport {
        App()
    }
}
