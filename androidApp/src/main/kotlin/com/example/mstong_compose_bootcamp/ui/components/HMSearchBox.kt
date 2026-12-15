package com.example.mstong_compose_bootcamp.ui.components

import android.R.attr.onClick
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
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mstong_compose_bootcamp.R
import com.example.mstong_compose_bootcamp.ui.theme.AppColors

/**
 * 搜索框組件（僅作為入口，點擊後跳轉到搜索頁，本身不可輸入）
 *
 * @param onClick          點擊搜索框時的回調（必填，放在第一位）
 * @param modifier         外部傳入的修飾符，用於控制寬度、外邊距等
 * @param placeholder      提示文字
 * @param placeholderColor 提示文字顏色
 * @param backgroundColor  搜索框背景色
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
