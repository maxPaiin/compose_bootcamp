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

/**
 * 首頁主頁面組件（開發中完整版首頁介面）
 *
 * 負責組合首頁的各項核心業務區塊，以垂直 [Column]（`fillMaxSize()`）由上而下串聯輪播圖、分類導航、題目列表與功能操作列。
 * 目前透過本檔案底部的 `Preview()` 進行獨立預覽與開發，尚未替換 [MainScreen] 中 `Routes.HOME` 所指向的佔位 [HomePage]。
 *
 * ### 頁面區塊組成（依程式碼中的呼叫順序，也就是畫面上由上到下的順序）
 * 1. **廣告／活動輪播區（[HMBanner]）**：載入三張本地輪播圖資源（`banner_ai`、`banner_pj`、`banner_qa`），提供自動與無限循環滑動展示。
 * 2. **題目分類導航區（[HMHomeCategorySection]）**：提供可橫向滾動的技術分類分頁列與右側篩選按鈕。
 * 3. **題目清單區（[LazyColumn]）**：以模擬的 [QuestionItem] 清單資料驅動，逐筆渲染 [HMQuestionItemRow] 並以 0.5dp 的 [HorizontalDivider] 分隔。
 * 4. **功能操作列（[Row]）**：整合掃碼圖示（`ic_home_scan`）、搜尋入口框（[HMSearchBox]，以 `weight(1f)` 佔滿中間剩餘寬度）
 *    與每日簽到按鈕（[HMClockIn]），並套用 `statusBarsPadding()` 避開狀態列。
 *    設計上這是「頂部」功能列，但目前程式碼中它是 `Column` 的**最後一個**子元件，因此會排在最下方（見下方「已知問題」）。
 *
 * ### 資料來源說明
 * - 輪播圖片與題目列表（`mockItems`）目前皆為本地靜態模擬資料，後續將改為透過網路請求載入。
 *
 * ### 💡 Compose 初學者重點
 * - **組合優於繼承**：首頁不是一個巨大的函式，而是由多個小 Composable（`HMBanner`、`HMHomeCategorySection`、
 *   `HMQuestionItemRow`…）像積木一樣**組合**而成，每個元件可以獨立預覽、測試與重用。
 * - **`Column` vs `LazyColumn`**：`Column` 會一次把所有子元件都畫出來，適合數量固定的少量內容；
 *   `LazyColumn` 只會建立「目前看得到」的項目，捲動時才建立新項目，適合長列表（類似傳統的 `RecyclerView`）。
 * - **`items(list) { item -> ... }`**：是 `LazyColumn` 專用的 DSL，對每筆資料呼叫一次 Lambda 產生該列的 UI。
 * - **`Modifier.weight(1f)`**：只能用在 `Row`/`Column` 的子元件上，表示「先讓其他固定尺寸的兄弟元件量完，剩下的空間給我」。
 *
 * ### ⚠️ 目前已知問題（學習時可對照觀察）
 * - `Column` 是**由上而下依序量測**子元件的：[HMHomeCategorySection] 內部根節點使用了 `fillMaxSize()`，
 *   會吃掉輪播圖以下的**全部剩餘高度**，導致後面的 `LazyColumn` 與功能操作列 `Row` 拿到的高度為 0 而看不見。
 *   常見修正方式：分類區改用 `fillMaxWidth()`，並讓 `LazyColumn` 使用 `Modifier.weight(1f)` 填滿剩餘空間。
 * - `LazyColumn` 與功能操作列 `Row` 也都使用了 `fillMaxSize()`，同樣會互相爭奪剩餘高度。
 * - 若要讓功能操作列顯示在頂部，需將 `Row` 移到 `Column` 的第一個位置。
 */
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
 * 首頁無限自動輪播圖組件
 *
 * 基於 [HorizontalPager] 實作的通用橫幅輪播元件，支援手動左右無限循環滑動、定時自動切換及底部頁面指示器，
 * 目前由 [Homepages] 呼叫以展示首頁推廣活動與專題海報。
 *
 * ### 核心機制
 * - **空資料防呆**：當 [images] 為空列表時直接返回，不渲染任何內容。
 * - **無限輪播原理**：將虛擬總頁數設為 [Int.MAX_VALUE] 並將初始頁設定於中間位置（`Int.MAX_VALUE / 2`），
 *   透過 `page % realCount` 映射至真實圖片索引，實現雙向近似無限滑動。
 * - **自動輪播**：透過 [LaunchedEffect] 綁定 `pagerState`，於背景協程每隔 [autoScrollInterval] 毫秒
 *   呼叫 `animateScrollToPage(currentPage + 1)` 平滑切換至下一頁。
 * - **視覺樣式**：圖片採 `2.65f` 寬高比、8dp 圓角與 [ContentScale.Crop] 裁切顯示；
 *   以 [Box] 將指示器列疊加在圖片底部（`Alignment.BottomCenter`），每個指示點為 `8.dp` 小圓角方塊，
 *   當前頁以 [AppColors.Red] 高亮，其餘以 50% 透明度的白色標示。
 *
 * ### 💡 Compose 初學者重點
 * - **`rememberPagerState(...)`**：建立並「記住」分頁器狀態（目前第幾頁、捲動偏移…）。
 *   `HMBanner` 每次重組時拿到的都是同一個狀態物件，所以輪播位置不會因重組而重置。
 * - **讀取 State 即自動訂閱**：`pagerState.currentPage` 是 Compose 可觀察的狀態；
 *   一旦翻頁，讀取它的 `realIndex` 會被重新計算，指示器顏色也就跟著自動更新，不需要寫任何監聽器。
 * - **`LaunchedEffect(key)`**：在 Composable 中啟動一個**協程（Coroutine）**來執行副作用（Side Effect）。
 *   - 它在元件第一次進入畫面時啟動，元件離開畫面時**自動取消**，所以 `while (true)` 無限迴圈不會造成記憶體洩漏。
 *   - 只有當 `key`（此處為 `pagerState`）改變時才會取消並重新啟動；一般重組不會重複啟動它。
 *   - 不能在 Composable 中直接呼叫 `delay()` 這類 `suspend` 函式，必須放進 `LaunchedEffect` 等協程作用域中。
 * - **`Box` 疊放**：`HorizontalPager` 與指示器 `Row` 都是 `Box` 的子元件，後寫的會疊在上層，因此指示器會浮在圖片上方。
 *
 * @param images 輪播圖片的 Android Drawable 資源 ID 列表（`@DrawableRes`）。
 * @param autoScrollInterval 自動切換下一頁的時間間隔（單位：毫秒），預設為 `3000L`（3 秒）。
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

/**
 * 首頁題目分類導航區塊組件
 *
 * 由 [Homepages] 呼叫，提供首頁題庫的橫向可捲動分類頁籤（[SecondaryScrollableTabRow]）與右側固定篩選入口，
 * 讓使用者可依技術領域快速切換檢視對應題目。
 *
 * ### UI 結構與互動行為
 * 1. **分類頁籤列（[SecondaryScrollableTabRow]）**：
 *    - 以 [QuestionType] 資料清單動態產生各分類 [Tab]（目前使用 `ArkTS`、`ArkUI`、`鸿蒙`、`HTML5`、`CSS3` 模擬資料）。
 *    - 右側預留 `48.dp` 內邊距以容納篩選按鈕，並停用預設指示器，改於各 [Tab] 內部自行繪製 `20.dp × 2.dp` 的黑色選中底線。
 *    - 透過 `activeIndex`（`remember { mutableIntStateOf(0) }`）維護當前選中分類索引，並切換文字顏色（選中為 [AppColors.Black]，未選中為 [AppColors.Gray01]）。
 *    - 當分類的 `QuestionType.displayNewestFlag == 1` 時，在分類名稱右側附加 `ic_home_new`（「NEW」）角標圖片。
 * 2. **右側篩選按鈕（[Box]）**：
 *    - 固定對齊於分類列右上角（`48.dp × 48.dp`），底層疊加由透明過渡至白色的水平漸層遮罩（[Brush.horizontalGradient]），
 *      使被捲動至右側的分類文字平滑淡出而不顯突兀。
 *    - 內含 `ic_home_filter` 篩選圖示，點擊事件預留供後續實作篩選條件彈窗。
 *
 * ### 💡 Compose 初學者重點
 * - **`var activeIndex by remember { mutableIntStateOf(0) }`** 是 Compose 最核心的狀態寫法，拆開來看：
 *   - `mutableIntStateOf(0)`：建立一個「可觀察」的整數狀態，初始值 0（第一個分類）。
 *   - `remember { ... }`：讓這個狀態在**重組**之間被保留；少了 `remember`，每次重組都會被重設回 0。
 *   - `by`：Kotlin 屬性委託，讓你可以直接讀寫 `activeIndex`，不必寫 `activeIndex.value`。
 *   - 點擊 `Tab` 執行 `activeIndex = index` → 狀態改變 → Compose 自動重組，文字顏色與底線隨之更新。
 * - **`Modifier.then(...)`**：用來「接上」另一段 Modifier，搭配 `if/else` 可依條件套用不同樣式
 *   （選中時畫出 `20.dp` 寬的黑色底線，未選中時只保留 `2.dp` 高度佔位，避免選中切換時文字上下跳動）。
 * - **狀態提升（State Hoisting）的下一步**：目前 `activeIndex` 與模擬資料都在元件內部，外部無法得知使用者選了哪個分類；
 *   日後串接題目列表時，通常會把它們改為參數（如 `types: List<QuestionType>`、`selectedIndex: Int`、`onSelect: (Int) -> Unit`），
 *   由 [Homepages] 持有狀態並傳入，讓列表能跟著分類切換。
 *
 * ### ⚠️ 目前已知問題
 * - 外層 `Column` 使用 `background(Color.Red)`、內層 `Box` 使用 `background(Color.Blue)`，應為開發時用來觀察佈局範圍的除錯色，正式版需移除。
 * - 外層 `Column` 使用 `fillMaxSize()`，在 [Homepages] 中會佔滿剩餘高度並擠掉下方的題目列表，建議改為 `fillMaxWidth()`。
 */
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