package com.example.mstong_compose_bootcamp.model

import kotlinx.serialization.Serializable

@Serializable
data class QuestionItem(
    val id: String,
    /** 题干 */
    val stem: String,
    /** 难度 */
    val difficulty: Int = 0,
    /** 点赞数 */
    val likeCount: Int = 0,
    /** 浏览数 */
    val views: Int = 0,
    /** 是否已看 0-未看 1-已看 */
    val readFlag: Int = 0,
    /** 是否点赞 0-否 1-是 */
    val likeFlag: Int = 0,
    /** 是否收藏 0-否 1-是 */
    val collectFlag: Int = 0
)