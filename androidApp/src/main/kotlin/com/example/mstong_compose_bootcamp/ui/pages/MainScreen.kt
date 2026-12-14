package com.example.mstong_compose_bootcamp.ui.pages

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.compose.rememberNavController
import com.example.mstong_compose_bootcamp.ui.navigation.Routes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Work
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

/**
 * tabItem 數據類
 */
data class TabItem(
    val name:String,
    val selectIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route:String
)

@Composable
fun MainScreen(){
    val navController = rememberNavController()
    val tabs = listOf(
        TabItem("首页", Icons.Filled.Home, Icons.Outlined.Home, Routes.HOME),
        TabItem("项目", Icons.Filled.Work, Icons.Outlined.Work, Routes.PROJECT),
        TabItem("面经", Icons.Filled.Work, Icons.Outlined.Work, Routes.INTERVIEW),
        TabItem("我的", Icons.Filled.Person, Icons.Outlined.Person, Routes.MINE),
    )

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ){
        composable(Routes.HOME) { HomePage() }
        composable(Routes.PROJECT) { ProjectPage() }
        composable(Routes.INTERVIEW) { InterviewPage() }
        composable(Routes.MINE) { MinePage() }
    }
}