package com.example.mstong_compose_bootcamp

/**
 * 跨平台「目前執行平台資訊」的共同介面
 *
 * 定義在 `commonMain`，由各平台原始碼集（`androidMain`、`iosMain`、`jsMain`、`wasmJsMain`）分別提供實作類別
 * （`AndroidPlatform`、`IOSPlatform`、`JsPlatform`、`WasmPlatform`），供 [Greeting] 取得平台名稱使用。
 *
 * @property name 平台顯示名稱，例如 `"Android 34"`、`"iOS 17.0"`、`"Chrome/120.0"`、`"Web with Kotlin/Wasm"`。
 */
interface Platform {
    val name: String
}

/**
 * 取得目前執行平台的 [Platform] 實例
 *
 * 這是 Kotlin Multiplatform 的 **`expect` / `actual` 機制**：
 * - `commonMain` 只宣告 `expect fun getPlatform()`（「我需要這個函式，但不知道怎麼實作」）。
 * - 各平台原始碼集以 `actual fun getPlatform()` 提供真正實作，編譯時依目標平台自動選用對應版本。
 */
expect fun getPlatform(): Platform
