package com.example.mstong_compose_bootcamp.ui.pages

import androidx.compose.ui.graphics.vector.ImageVector

/**
 * tabItem 數據類
 */
data class TabItem(
    val name:String,
    val selectIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val route:String
)