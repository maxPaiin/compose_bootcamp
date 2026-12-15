package com.example.mstong_compose_bootcamp

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import org.jetbrains.compose.resources.painterResource

import mstong_compose_bootcamp.shared.generated.resources.Res
import mstong_compose_bootcamp.shared.generated.resources.compose_multiplatform

/**
 * KMP 共享模組的跨平台根 Composable（Compose Multiplatform 專案範本頁面）
 *
 * 這是精靈（Wizard）建立 KMP 專案時自動產生的示範畫面，寫在 `commonMain` 中，因此**同一份程式碼**
 * 可同時跑在 iOS 與 Web 上：
 * - iOS：`iosMain` 的 `MainViewController()` → `ComposeUIViewController { App() }`
 * - Web：`webApp` 的 `main()` → `ComposeViewport { App() }`
 *
 * > **注意**：Android 端（`androidApp` 模組）目前**沒有**使用 `App()`，而是由 `MainActivity` 直接掛載 `MainScreen()`；
 * > 因此本畫面與題庫 App 的頁面樹是兩套獨立的 UI。本函式同時標註了 `@Preview`，可在 IDE 中直接預覽。
 *
 * ### 畫面行為
 * 1. 以 `MaterialTheme` 包裹，讓內部 Material 3 元件（`Button`、`Text`）套用預設主題。
 * 2. 顯示一個「Click me!」按鈕；每次點擊切換 `showContent` 布林狀態。
 * 3. `showContent == true` 時，以 `AnimatedVisibility` 帶動畫顯示 Compose Multiplatform 圖示與
 *    [Greeting.greet] 產生的問候文字（例如 `"Compose: Hello, iOS 17.0!"`）。
 *
 * ### 💡 Compose 初學者重點
 * - **`remember { mutableStateOf(false) }`**：保存按鈕的開關狀態，點擊修改後觸發重組，`AnimatedVisibility` 就會顯示／隱藏內容。
 * - **`remember { Greeting().greet() }`**：把計算結果記住，避免每次重組都重新建立 `Greeting` 物件。
 * - **`safeContentPadding()`**：自動避開瀏海、狀態列、手勢列等系統區域，跨平台通用。
 * - **`painterResource(Res.drawable.xxx)`**：這是 Compose Multiplatform 的資源 API（`org.jetbrains.compose.resources`），
 *   與 Android 專用的 `R.drawable.xxx` 不同，可在所有平台共用圖片資源。
 */
@Composable
@Preview
fun App() {
    MaterialTheme {
        var showContent by remember { mutableStateOf(false) }
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.primaryContainer)
                .safeContentPadding()
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Button(onClick = { showContent = !showContent }) {
                Text("Click me!")
            }
            AnimatedVisibility(showContent) {
                val greeting = remember { Greeting().greet() }
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Image(painterResource(Res.drawable.compose_multiplatform), null)
                    Text("Compose: $greeting")
                }
            }
        }
    }
}
