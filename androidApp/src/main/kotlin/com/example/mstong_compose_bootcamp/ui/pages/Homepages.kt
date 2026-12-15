package com.example.mstong_compose_bootcamp.ui.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mstong_compose_bootcamp.R
import com.example.mstong_compose_bootcamp.ui.components.HMClockIn
import com.example.mstong_compose_bootcamp.ui.components.HMSearchBox
import com.example.mstong_compose_bootcamp.ui.theme.AppColors
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun Homepages() {
    Column(modifier = Modifier.fillMaxSize()){
        // 头部导航栏
        Row(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .height(64.dp)
                .background(Color.White)
                .padding(horizontal = 16.dp)
        ){
            //左側掃碼圖表
            Image(
                painter = painterResource(id = R.drawable.ic_home_scan),
                contentDescription = "Scan Icon",
                modifier = Modifier.size(24.dp),
                contentScale = ContentScale.Fit
            )
            Spacer(modifier = Modifier.width(16.dp))
            //檢索框
            HMSearchBox(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(16.dp))
            HMClockIn()
        }
    }
}
/**
 * 轮播图组件
 * 支持无限轮播 + 自动轮播 + 指示器
 *
 * 无限轮播原理: pageCount设为Int.MAX_VALUE, 起始页在中间位置,
 * 通过 page % realCount 映射到真实数据, 实现左右无限滑动
 *
 * @param images 图片资源ID列表
 * @param autoScrollInterval 自动轮播间隔(毫秒), 默认3000ms
 */
@Composable
fun HMBanner(
    images: List<Int>,
    autoScrollInterval: Long = 3000L
){
    val realCount = images.size
    if (realCount == 0) return

    // 无限轮播: 虚拟页数为Int.MAX_VALUE, 通过取模映射到真实数据
    val virtualCount = Int.MAX_VALUE
    val startIndex = virtualCount / 2  // 从中间开始, 确保左右都能滑动

    // 创建并记住 HorizontalPager 的状态对象，用来控制和监听翻页
    val pagerState = rememberPagerState(
        initialPage = startIndex,      // ① 初始显示第几页
        pageCount = { virtualCount }   // ② 一共有多少页
    )

    // 当前页映射到真实索引
    val realIndex = pagerState.currentPage % realCount

    // 自动轮播 - 只需+1, 因为虚拟页无穷大
    LaunchedEffect(pagerState) {
        while (true) {
            delay(autoScrollInterval.milliseconds)
            pagerState.animateScrollToPage(pagerState.currentPage + 1)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp)
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxWidth(),
        ) { page ->
            val index = page % realCount  // 虚拟页 → 真实索引
            Image(
                painter = painterResource(images[index]),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .aspectRatio(2.65f),
                contentScale = ContentScale.Crop
            )
        }

        // 指示器叠加在图片右下角
        Row(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(end = 28.dp, bottom = 8.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(realCount) { index ->
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(
                            if (realIndex == index) AppColors.Red
                            else AppColors.White.copy(alpha = 0.5f)
                        )
                )
                Spacer(modifier = Modifier.width(4.dp))
            }
        }
    }
}