package com.example.mstong_compose_bootcamp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mstong_compose_bootcamp.ui.theme.AppColors
/**
 * 通用標籤／難度徽章組件
 *
 * 輕量級圓角灰底標籤元件（最小寬度 `34.dp`、固定高度 `24.dp`、`2.dp` 圓角、底色 [AppColors.GrayBg]、文字 `10.sp` 置中），
 * 目前主要被 [HMQuestionItemRow] 呼叫以標示面試題的難度等級，亦可作為自訂文字與顏色的通用標籤使用。
 *
 * ### 顯示模式規則
 * 1. **預設難度模式**（當 [difficulty] 介於 `1..5` 時，優先採用內建對照表，忽略 [text] 與 [color]）：
 *    - `1` 或 `2`：顯示 `"简单"`，文字顏色為 [AppColors.Green]。
 *    - `3` 或 `4`：顯示 `"一般"`，文字顏色為 [AppColors.Blue]。
 *    - `5`：顯示 `"困难"`，文字顏色為 [AppColors.MainColor]。
 * 2. **自訂標籤模式**（當 [difficulty] 不在 `1..5` 範圍內，例如預設值 `0`）：
 *    - 直接顯示外部傳入的 [text] 與 [color]。
 *
 * ### 💡 Compose 初學者重點
 * - **Composable 就是普通的 Kotlin 函式**：可以在裡面使用 `when`、`if` 等一般邏輯，先算出要顯示的內容，再呼叫 UI 元件。
 *   這裡用 `when` 搭配 `to`（建立 `Pair<String, Color>`）一次決定「文字」與「顏色」。
 * - **只用一個 `Text` 完成標籤**：不需要額外包一層 `Box`，靠 Modifier 鏈就能做出灰底圓角標籤：
 *   - `defaultMinSize(minWidth = 34.dp)`：文字很短時至少保持 34dp 寬，避免標籤大小不一。
 *   - `wrapContentWidth/Height(Alignment.Center...)`：在固定的外框內讓文字水平、垂直置中。
 * - **參數預設值**：三個參數都有預設值，呼叫端可以只寫 `HMTag(difficulty = 3)` 或 `HMTag(text = "热门", color = AppColors.Red)`，
 *   這是 Compose 取代傳統 XML 屬性（attrs）的設計方式。
 *
 * @param difficulty 題目難度等級（有效值 `1..5`）；傳入 `0`（預設）或其他非 `1..5` 數值時切換為自訂標籤模式。
 * @param text 自訂標籤文字，僅在非預設難度模式下生效，預設為空字串 `""`。
 * @param color 自訂標籤文字顏色，僅在非預設難度模式下生效，預設為 [AppColors.Green]。
 */
@Composable
fun HMTag(
    difficulty: Int = 0,
    text: String = "",
    color: Color = AppColors.Green
) {
    val tagInfo = when (difficulty) {
        1, 2 -> "简单" to AppColors.Green
        3, 4 -> "一般" to AppColors.Blue
        5 -> "困难" to AppColors.MainColor
        else -> text to color
    }

    Text(
        text = tagInfo.first,
        fontSize = 10.sp,
        color = tagInfo.second,
        modifier = Modifier
            .defaultMinSize(minWidth = 34.dp)
            .height(24.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(AppColors.GrayBg)
            .wrapContentWidth(Alignment.CenterHorizontally)
            .wrapContentHeight(Alignment.CenterVertically)
            .padding(horizontal = 6.dp)
    )
}