package com.yjr.enumerate

enum class YNEnum {
    Y("Y"),
    N("N");

    val code: String

    constructor(code: String) {
        this.code = code
    }
}