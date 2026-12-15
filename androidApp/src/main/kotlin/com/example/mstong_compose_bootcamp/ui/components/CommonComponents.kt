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
 * 簽到組件
 *  - clockInCount > 0: 已连续打卡, 显示天数
 *  - clockInCount == 0: 未打卡, 显示"打卡"文字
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