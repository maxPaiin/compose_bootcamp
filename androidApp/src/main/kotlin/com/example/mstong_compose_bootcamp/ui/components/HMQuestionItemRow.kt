package com.example.mstong_compose_bootcamp.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mstong_compose_bootcamp.model.QuestionItem
import com.example.mstong_compose_bootcamp.ui.theme.AppColors

/**
 * 題目列表單筆條目組件
 *
 * 用於在題庫列表（例如 [com.example.mstong_compose_bootcamp.ui.pages.Homepages] 中的 `LazyColumn`）中
 * 呈現單一道面試題的摘要資訊，採白底全寬卡片式列佈局（內邊距 `16.dp`、上下區塊間距 `10.dp`）。
 *
 * ### 佈局結構
 * 1. **頂部標題列（[Row]）**：
 *    - 左側呼叫 [HMTag] 依據 [QuestionItem.difficulty] 顯示對應的難度等級標籤（簡單／一般／困難）。
 *    - 右側以 `weight(1f)` 顯示題幹文字 [QuestionItem.stem]（15sp Medium），限制單行顯示，超出寬度時以省略號（[TextOverflow.Ellipsis]）截斷。
 * 2. **底部統計列（[Row]）**：
 *    - 依序以 13sp 灰色文字（[AppColors.Gray01]）展示「點讚數（[QuestionItem.likeCount]）」與「瀏覽數（[QuestionItem.views]）」。
 *    - 當 [QuestionItem.readFlag] 等於 `1` 時，額外於右側顯示「已看过」已讀標記。
 *
 * ### 💡 Compose 初學者重點
 * - **一筆資料 → 一個 Composable**：`LazyColumn` 的 `items(list) { item -> HMQuestionItemRow(item) }` 會為每筆
 *   [QuestionItem] 呼叫一次本函式。本元件只依賴傳入的 [item]，不讀取任何外部狀態，屬於**無狀態元件**，
 *   當 `item` 沒有變化時 Compose 可以跳過它的重組（Skip），列表捲動更流暢。
 * - **巢狀佈局**：外層 `Column`（直向）包兩個 `Row`（橫向），是 Compose 中最常見的版面拆解方式——
 *   先把設計稿切成「上下幾塊」，再把每塊切成「左右幾塊」。
 * - **`Arrangement.spacedBy(10.dp)`**：讓 `Column` 的子元件之間自動保持固定間距，不必手動插入 `Spacer`。
 * - **`if (...) { Text(...) }`**：Compose 中「顯示／隱藏」元件就是普通的 `if` 判斷——條件不成立時該元件根本不會被建立。
 * - **元件組合**：難度標籤直接重用 [HMTag]，而不是在此重寫一次標籤樣式。
 *
 * @param item 題目資料模型 [QuestionItem]，提供題幹、難度、點讚數、瀏覽數與已讀狀態等顯示欄位。
 */
@Composable
fun HMQuestionItemRow(item: QuestionItem) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        // 难度标签 + 题干
        Row(verticalAlignment = Alignment.CenterVertically) {
            HMTag(difficulty = item.difficulty)
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = item.stem,
                fontSize = 15.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }
        // 底部数据
        Row {
            Text("点赞 ${item.likeCount}", fontSize = 13.sp, color = AppColors.Gray01)
            Text("浏览 ${item.views}", fontSize = 13.sp, color = AppColors.Gray01, modifier = Modifier.padding(horizontal = 12.dp))
            if (item.readFlag == 1) {
                Text("已看过", fontSize = 13.sp, color = AppColors.Gray01)
            }
        }
    }
}