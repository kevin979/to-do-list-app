package com.yjr.enumerate

import kotlinx.serialization.Serializable

@Serializable
enum class StatusConstantEnum {
    TO_DO("待辦", "#AAAAAA"),
    RUNNING("執行中", "#00DD00"),
    COMPLETE("已完成", "#FF0000"),
    PENDING("暫停", "#000088");

    val code: String
    val color: String

    constructor(code: String, color: String) {
        this.code = code
        this.color = color
    }
}