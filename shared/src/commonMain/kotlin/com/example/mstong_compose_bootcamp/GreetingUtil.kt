package com.example.mstong_compose_bootcamp

/**
 * 組合問候字串的純函式工具。
 *
 * 不依賴任何平台 API，輸入相同必定得到相同輸出，方便在 `commonTest` 中測試。
 *
 * @param to 問候對象名稱。
 * @return 格式為 `"Hello, {to}!"` 的字串。
 */
fun sayHello(to: String): String =
    "Hello, $to!"
