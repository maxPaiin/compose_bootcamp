package com.example.mstong_compose_bootcamp.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mstong_compose_bootcamp.R
import com.example.mstong_compose_bootcamp.ui.theme.AppColors

/**
 * 膠囊造型搜尋入口組件
 *
 * 通用假搜尋框元件（本身不具備文字輸入能力，僅作為點擊跳轉至獨立搜尋頁的視覺入口），
 * 目前應用於 [com.example.mstong_compose_bootcamp.ui.pages.Homepages] 功能操作列中央。
 *
 * ### 視覺與無障礙設計
 * - 固定高度 `32.dp`，套用 `16.dp` 全圓角裁切（膠囊外型）與水平 `8.dp` 內邊距，內部元素水平與垂直皆置中對齊。
 * - 左側呈現 `14.dp` 搜尋放大鏡圖示（`ic_common_search`），其 `contentDescription` 設為 `null`，
 *   避免螢幕閱讀器（TalkBack）在朗讀提示文字時重複播報裝飾性圖示。
 * - 圖示右側間隔 `5.dp` 顯示 `14.sp` 的提示文字（[placeholder]），整塊區域可點擊並觸發 [onClick]。
 *
 * ### 💡 Compose 初學者重點
 * - **接收外部 `modifier` 參數**：可重用元件應該開放一個 `modifier: Modifier = Modifier` 參數，
 *   並把它放在**自己 Modifier 鏈的最前面**（`modifier.height(...)...`）。這樣呼叫端就能決定元件的外部尺寸與位置，
 *   例如 `Homepages` 傳入 `Modifier.weight(1f)` 讓搜尋框佔滿 `Row` 的剩餘寬度——這是元件本身無法得知的資訊。
 *   （Compose 官方慣例通常把 `modifier` 列為第一個有預設值的參數。）
 * - **Modifier 順序決定效果**：`clip(圓角) → background(底色) → clickable → padding(內距)`：
 *   - 先 `clip` 再 `background`，底色才會是圓角的；順序反過來會變成方形底色。
 *   - `clickable` 放在 `padding` 之前，點擊範圍與水波紋（Ripple）會涵蓋整個膠囊，而不只是內縮後的內容區。
 * - **為什麼是「假」搜尋框？** 真正的輸入框（`TextField`）需要管理輸入文字狀態與鍵盤；
 *   首頁只需要一個「入口」，所以用 `Row + Image + Text` 模擬外觀，點擊後再導航到真正的搜尋頁即可。
 *
 * @param placeholder 顯示於搜尋框中央的提示文字，預設為 `"搜索題目"`。
 * @param placeholderColor 提示文字的顏色，預設為 [AppColors.Gray02]。
 * @param backgroundColor 搜尋框膠囊背景色，預設為 [AppColors.GrayBg]。
 * @param modifier 外部傳入的修飾符，常用於控制寬度（如 `Modifier.weight(1f)`）或外邊距，預設為 [Modifier]。
 * @param onClick 點擊搜尋框時觸發的回調函式，預設為空實作，一般用於導航至搜尋頁面。
 */
@Composable
fun HMSearchBox(
    placeholder: String = "搜索題目",
    placeholderColor: Color = AppColors.Gray02,
    backgroundColor: Color = AppColors.GrayBg,
    modifier: Modifier = Modifier,
    onClick: () -> Unit = {},
) {
    Row(
        modifier = modifier
            .height(32.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    )  {
        // 搜索圖標
        Image(
            painter = painterResource(R.drawable.ic_common_search),
            // 圖標只是裝飾，文字已經說明了用途，設為 null 避免 TalkBack 重複朗讀
            contentDescription = null,
            modifier = Modifier.size(14.dp),
            contentScale = ContentScale.Fit,
        )
        // 圖標和文字之間的間距
        Spacer(modifier = Modifier.width(5.dp))
        // 提示文字
        Text(
            text = placeholder,
            fontSize = 14.sp,
            color = placeholderColor,
        )
    }
}
