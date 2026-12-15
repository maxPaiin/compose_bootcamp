package com.example.mstong_compose_bootcamp

import web.navigator.navigator

/**
 * [Platform] 的 Kotlin/JS 實作：從瀏覽器 `navigator.userAgent` 中找出第一個符合的瀏覽器名稱與版本
 * （例如 `"Chrome/120.0.0.0"`），找不到時回傳 `"Unknown"`。
 */
class JsPlatform: Platform {
    private val userAgent = navigator.userAgent
    private val browserList = listOf("Chrome", "Firefox", "Safari", "Edge")

    override val name: String = userAgent.findAnyOf(browserList, ignoreCase = true)
            ?.let { (startIndex) -> userAgent.substring(startIndex).substringBefore(" ") }
            ?: "Unknown"
}

/** [getPlatform] 的 Kotlin/JS `actual` 實作，回傳 [JsPlatform]。 */
actual fun getPlatform(): Platform = JsPlatform()
