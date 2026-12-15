package com.example.mstong_compose_bootcamp.ui.pages

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.mstong_compose_bootcamp.ui.navigation.Routes

/**
 * 底部導航欄「單一頁籤」的設定資料
 *
 * [MainScreen] 會建立一個 `List<TabItem>`，再以 `tabs.forEach { ... }` 逐一產生 `NavigationBarItem`，
 * 讓「要顯示哪些頁籤」由資料決定，而非在 UI 程式碼中重複寫四次幾乎相同的 `NavigationBarItem`。
 *
 * ### 💡 Compose 初學者重點
 * - 本類別**不是** Composable，只是單純的資料容器（`data class`）。
 * - 同時保存「選中」與「未選中」兩種圖示（實心 `Icons.Filled.*` / 空心 `Icons.Outlined.*`），
 *   由 [MainScreen] 依目前路由決定要畫哪一個，這是 Material 3 底部導航的標準視覺規範。
 *
 * @property name 頁籤顯示文字（同時作為圖示的 `contentDescription` 供無障礙朗讀）。
 * @property selectedIcon 頁籤**被選中**時顯示的圖示（通常為實心版）。
 * @property unselectedIcon 頁籤**未選中**時顯示的圖示（通常為空心版）。
 * @property route 點擊頁籤後要導航到的路由字串，取值自 [Routes]。
 */
data class TabItem(
    val name: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: String
)

/**
 * 應用程式主框架頁面（根級導航容器）
 *
 * 作為 Android 端進入點 [com.example.mstong_compose_bootcamp.MainActivity] 所掛載的頂層 Composable，
 * 負責統籌底部導航欄（[NavigationBar]）與四大主要分頁之間的路由切換與狀態保留。
 *
 * ### 頁面結構
 * 1. **底部導航欄（bottomBar）**：透過 [Scaffold] 配置 Material 3 的 [NavigationBar]，包含四個分頁項目（[TabItem]）：
 *    - **首頁**（[Routes.HOME]）：對應 [HomePage]
 *    - **項目**（[Routes.PROJECT]）：對應 [ProjectPage]
 *    - **面經**（[Routes.INTERVIEW]）：對應 [InterviewPage]
 *    - **我的**（[Routes.MINE]）：對應 [MinePage]
 * 2. **內容區域（NavHost）**：以 [Routes.HOME] 為起始目的地，依目前路由動態渲染對應分頁，
 *    並套用 [Scaffold] 提供的底部內邊距（`innerPadding.calculateBottomPadding()`）避免內容被底部導航欄遮擋。
 *
 * ### 狀態與導航行為
 * - 透過 `rememberNavController()` 管理導航堆疊，並以 `currentBackStackEntryAsState()` 監聽當前目的地，
 *   比對 `destination.hierarchy` 來即時切換各分頁的選中狀態與實心／空心圖示。
 * - 點擊分頁時使用 `popUpTo(findStartDestination().id) { saveState = true }`、`launchSingleTop = true`
 *   及 `restoreState = true`，確保切換分頁時保留各自頁面狀態且不重複建立實例。
 *
 * ### 💡 Compose 初學者重點
 * - **`Scaffold` 是「頁面骨架」**：它提供 `topBar`、`bottomBar`、`floatingActionButton` 等**插槽（Slot）**，
 *   你只要把 Composable 放進對應插槽，它就會幫你排好位置；主內容區的 Lambda 會拿到 `innerPadding`，
 *   代表「被 bottomBar 等佔掉的空間」，務必套用到內容上，否則內容會被導航欄蓋住。
 * - **`remember` 系列函式**：`rememberNavController()` 會在**重組（Recomposition）**之間保留同一個
 *   `NavController` 實例；若改用普通的 `NavHostController(...)`，每次重組都會產生新物件，導航狀態就會遺失。
 * - **`by` 委託 + `State`**：`val navBackStackEntry by navController.currentBackStackEntryAsState()` 取得的是一個
 *   Compose `State`。當使用者跳頁時這個 `State` 會改變，Compose 會**自動重新執行**讀取它的程式碼（重組），
 *   因此底部頁籤的選中狀態不需要手動更新——這就是 Compose「宣告式 UI」的核心：**UI = f(State)**。
 * - **`NavHost` 是「換頁容器」**：`composable(route) { ... }` 註冊「路由 → 頁面」對照表；
 *   `navController.navigate(route)` 時，`NavHost` 只會顯示對應路由的那一個頁面 Composable。
 */
@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val tabs = listOf(
        TabItem("首页", Icons.Filled.Home, Icons.Outlined.Home, Routes.HOME),
        TabItem("项目", Icons.Filled.Work, Icons.Outlined.Work, Routes.PROJECT),
        TabItem("面经", Icons.Filled.Work, Icons.Outlined.Work, Routes.INTERVIEW),
        TabItem("我的", Icons.Filled.Person, Icons.Outlined.Person, Routes.MINE),
    )

    // 获取用户点击了哪个Tab
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    Scaffold(
        bottomBar = {
            NavigationBar {
                tabs.forEach { tab ->
                    NavigationBarItem(
                        icon = {
                            Icon(
                                //判斷目前畫面的導航位置是否屬於這個 Tab，並決定要顯示「選中圖示」還是「未選中圖示」
                                if (currentDestination?.hierarchy?.any { it.route == tab.route } == true)
                                    tab.selectedIcon else tab.unselectedIcon,
                                contentDescription = tab.name
                            )
                        },
                        selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true,
                        onClick = {
                            navController.navigate(tab.route) {
                                // 1. 离开时保存页面状态
                                // 把栈中所有页面弹出，直到 NavGraph 的起始页面
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                // 2. 不要重复创建页面
                                launchSingleTop = true
                                // 3. 回来时恢复之前的状态
                                restoreState = true
                            }
                        },


                        label = {
                            Text(tab.name)
                        },

                        )

                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(bottom = innerPadding.calculateBottomPadding())
        ) {
            composable(Routes.HOME) { HomePage() }
            composable(Routes.PROJECT) { ProjectPage() }
            composable(Routes.INTERVIEW) { InterviewPage() }
            composable(Routes.MINE) { MinePage() }
        }
    }


}