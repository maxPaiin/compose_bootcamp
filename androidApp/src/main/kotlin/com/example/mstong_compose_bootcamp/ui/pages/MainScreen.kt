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
 * tabItem 數據類
 */
data class TabItem(
    val name: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route: String
)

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