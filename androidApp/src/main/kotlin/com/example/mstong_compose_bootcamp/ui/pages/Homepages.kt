package com.example.mstong_compose_bootcamp.ui.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mstong_compose_bootcamp.R
import com.example.mstong_compose_bootcamp.model.QuestionItem
import com.example.mstong_compose_bootcamp.model.QuestionType
import com.example.mstong_compose_bootcamp.ui.components.HMClockIn
import com.example.mstong_compose_bootcamp.ui.components.HMQuestionItemRow
import com.example.mstong_compose_bootcamp.ui.components.HMSearchBox
import com.example.mstong_compose_bootcamp.ui.theme.AppColors
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun Homepages() {
    Column(modifier = Modifier.fillMaxSize()){
        // ->輪播圖(模擬)
        HMBanner(listOf(
            R.drawable.banner_ai,
            R.drawable.banner_pj,
            R.drawable.banner_qa
        ))
        // ->头部导航栏
        HMHomeCategorySection()

        //測試用....
        val mockItems = listOf(
                QuestionItem("1", "ArkUI的容器组件有哪些？说说它们的使用场景", 3, 14, 16211, 1),
        QuestionItem("2", "ArkTS中this的常用场景及使用注意事项", 1, 7, 6726, 0),
        QuestionItem("3", "鸿蒙应用的生命周期管理如何实现", 5, 22, 8342, 1),
        )

        LazyColumn(modifier = Modifier
            .fillMaxSize()
            .background(AppColors.GrayBg)) {
            items(mockItems) { item ->
                HMQuestionItemRow(item)
                HorizontalDivider(
                    color = AppColors.GrayBorder,
                    thickness = 0.5.dp,
                    modifier = Modifier.padding(horizontal = 16.dp)
                )
            }
        }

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

@Composable
fun HMHomeCategorySection() {
    // 模拟数据 - 后续替换为网络数据
    val mockTypes = listOf(
        QuestionType(1, "ArkTS", 1),
        QuestionType(2, "ArkUI", 1),
        QuestionType(3, "鸿蒙", 1),
        QuestionType(4, "HTML5", 0),
        QuestionType(5, "CSS3", 0),
    )
    var activeIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color.Red)
    ) {
        // 分类的tab行
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(color = Color.Blue)
        ) {
            SecondaryScrollableTabRow(
                activeIndex,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 48.dp),  // 右侧留空间给筛选按钮
                edgePadding = 16.dp,
                divider = { HorizontalDivider(thickness = 0.5.dp, color = AppColors.GrayBorder) },
                indicator = { }  // 禁用默认指示器, 下划线移到Tab内容内部
            ) {
                mockTypes.forEachIndexed { index, type ->
                    Tab(
                        modifier = Modifier.height(48.dp),
                        selected = activeIndex == index,
                        onClick = { activeIndex = index }
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = type.name,
                                    fontSize = 15.sp,
                                    color = if (activeIndex == index) AppColors.Black else AppColors.Gray01
                                )
                                // 选中下划线
                                Box(
                                    modifier = Modifier
                                        .padding(top = 4.dp)
                                        .then(
                                            if (activeIndex == index) Modifier
                                                .width(20.dp)
                                                .height(2.dp)
                                                .background(AppColors.Black)
                                            else Modifier.height(2.dp)
                                        )
                                )
                            }
                            // 加在這裡：NEW 標記圖片
                            if (type.displayNewestFlag == 1) {
                                Image(
                                    painter = painterResource(R.drawable.ic_home_new),
                                    contentDescription = "new",
                                    modifier = Modifier
                                        .padding(start = 5.dp)
                                        .width(32.dp)
                                        .height(14.dp),
                                    contentScale = ContentScale.Fit
                                )
                            }
                        }
                    }
                }
            }
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(48.dp)
                    .clickable { /* 后续实现筛选弹窗 */ },
                contentAlignment = Alignment.Center
            ) {
                // 渐变背景遮罩 - 让Tab文字过渡消失
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(Color.Transparent, Color.White),
                                startX = 0f
                            )
                        )
                )
                Image(
                    painter = painterResource(R.drawable.ic_home_filter),
                    contentDescription = "筛选",
                    modifier = Modifier.size(24.dp),
                    contentScale = ContentScale.Fit
                )
            }
        }
    }
}

@Composable
@Preview
fun Preview(){
    Homepages()
}