package com.example.mstong_compose_bootcamp

/**
 * 產生平台問候語的共享邏輯類別（KMP 範本）
 *
 * 示範「共享業務邏輯」的寫法：本類別位於 `commonMain`，透過 [getPlatform] 取得目前平台，
 * 再交由 [sayHello] 組出問候字串。由 [App] 呼叫並顯示在畫面上。
 *
 * 本類別**不是** Composable，不包含任何 UI，因此可在 `shared/src/commonTest` 等處直接撰寫單元測試。
 */
class Greeting {
    private val platform = getPlatform()

    /**
     * 回傳包含目前平台名稱的問候字串，例如 `"Hello, Android 34!"`。
     */
    fun greet(): String {
        return sayHello(platform.name)
    }
}
