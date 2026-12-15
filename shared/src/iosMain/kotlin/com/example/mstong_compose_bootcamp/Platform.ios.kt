package com.example.mstong_compose_bootcamp

import platform.UIKit.UIDevice

/**
 * [Platform] 的 iOS 實作：透過 UIKit 的 `UIDevice` 取得系統名稱與版本（例如 `"iOS 17.0"`）。
 */
class IOSPlatform: Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

/** [getPlatform] 的 iOS `actual` 實作，回傳 [IOSPlatform]。 */
actual fun getPlatform(): Platform = IOSPlatform()
