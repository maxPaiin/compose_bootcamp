package com.example.mstong_compose_bootcamp.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.paint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mstong_compose_bootcamp.R
import com.example.mstong_compose_bootcamp.ui.theme.AppColors

/**
 * 每日簽到（打卡）徽章按鈕組件
 *
 * 固定尺寸為 `74.dp × 28.dp` 的通用操作元件，目前用於 [com.example.mstong_compose_bootcamp.ui.pages.Homepages]
 * 功能操作列右側，用以呈現使用者的連續簽到狀態並提供點擊觸發簽到／查看打卡日曆的入口。
 *
 * ### 狀態顯示邏輯
 * - **已簽到狀態（`clockInCount > 0`）**：
 *   - 背景切換為 `ic_common_clocked` 圖片。
 *   - 右側以雙行 [Column] 顯示「已經連續簽到」（8sp）與富文本（[buildAnnotatedString]）天數（數字 12sp 半粗體 + 「天」10sp）。
 * - **未簽到狀態（`clockInCount <= 0`）**：
 *   - 背景切換為 `ic_common_unclock` 圖片。
 *   - 顯示「簽到」（18sp Medium）引導文字，並透過 `offset(y = (-4).dp)` 微調垂直視覺對齊。
 *
 * ### 💡 Compose 初學者重點
 * - **無狀態元件（Stateless Component）**：`HMClockIn` 自己不保存「簽到了幾天」，而是由外部透過 [clockInCount] 傳入，
 *   點擊時也只是透過 [onClick] 通知外部。這種「資料往下傳、事件往上拋」的模式稱為**單向資料流**，
 *   讓元件容易預覽（傳不同參數即可看到不同狀態）也容易重用。
 * - **`Modifier.paint(painter)`**：把圖片畫成元件的**背景**，子元件（文字）會畫在圖片之上；
 *   與使用 `Image` 元件不同，它不會佔用一個獨立的子元件位置。
 * - **Modifier 的順序很重要**：此處先 `width/height` 定尺寸 → 再 `paint` 畫背景 → 最後 `clickable`，
 *   所以整個 `74.dp × 28.dp` 區域都可點擊。Modifier 是由外而內、依序套用的鏈。
 * - **`buildAnnotatedString` + `withStyle`**：在**同一個 `Text`** 中混用不同字級／字重（如「12天」中數字較大、「天」較小），
 *   相當於傳統 Android 的 `SpannableString`。
 *
 * @param clockInCount 連續簽到天數；大於 `0` 時顯示已簽到天數樣式，等於 `0`（預設）時顯示未簽到提示樣式。
 * @param onClick 點擊簽到按鈕時的回調函式，預設為空實作，可用於觸發簽到 API 或跳轉簽到詳情頁。
 */
@Composable
fun HMClockIn(
    clockInCount: Int = 0,
    onClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier
            .width(74.dp)
            .height(28.dp)
            .paint(
                painter = painterResource(
                    if (clockInCount > 0) R.drawable.ic_common_clocked
                    else R.drawable.ic_common_unclock
                ),
                contentScale = ContentScale.Fit
            )
            .clickable { onClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (clockInCount > 0) {
            Column(
                modifier = Modifier.padding(start = 30.dp)
            ) {
                Text(
                    text = "已經連續簽到",
                    fontSize = 8.sp,
                    lineHeight = 10.sp,
                    color = AppColors.Black
                )
                Text(
                    text = buildAnnotatedString { // 构建富文本字符串
                        withStyle( // 第一段样式
                            androidx.compose.ui.text.SpanStyle(
                                fontWeight = FontWeight.SemiBold, // 半粗体
                                fontSize = 12.sp // 12sp字号
                            )
                        ) {
                            append("$clockInCount")
                        }
                        withStyle(androidx.compose.ui.text.SpanStyle(fontSize = 10.sp)) {
                            append("天")
                        }
                    },
                    lineHeight = 14.sp,
                    color = AppColors.Black
                )
            }
        } else {
            Text(
                text = "簽到",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = AppColors.Black,
                modifier = Modifier
                    .padding(start = 30.dp)
                    .offset(y = (-4).dp)
            )
        }
    }
}