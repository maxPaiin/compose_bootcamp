package com.example.mstong_compose_bootcamp.ui.pages

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mstong_compose_bootcamp.R
import com.example.mstong_compose_bootcamp.ui.components.HMClockIn
import com.example.mstong_compose_bootcamp.ui.components.HMSearchBox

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