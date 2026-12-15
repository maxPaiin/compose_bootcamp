package com.example.mstong_compose_bootcamp

/**
 * [Platform] 的 Kotlin/Wasm 實作：平台名稱固定為 `"Web with Kotlin/Wasm"`。
 */
class WasmPlatform: Platform {
    override val name: String = "Web with Kotlin/Wasm"
}

/** [getPlatform] 的 Kotlin/Wasm `actual` 實作，回傳 [WasmPlatform]。 */
actual fun getPlatform(): Platform = WasmPlatform()
