package com.example.mstong_compose_bootcamp

import android.os.Build

/**
 * [Platform] 的 Android 實作：平台名稱為 `"Android {API 等級}"`（例如 `"Android 34"`）。
 */
class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

/** [getPlatform] 的 Android `actual` 實作，回傳 [AndroidPlatform]。 */
actual fun getPlatform(): Platform = AndroidPlatform()
