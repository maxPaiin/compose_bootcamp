package com.example.mstong_compose_bootcamp.model

import kotlinx.serialization.Serializable

@Serializable
data class QuestionType(
    val id : Int ,
    val name : String ,
    val displayNewestFlag: Int
)