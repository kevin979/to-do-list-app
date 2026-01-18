package com.yjr.enumerate

import kotlinx.serialization.Serializable

@Serializable
enum class ResponseStatusEnum {
    SUCCESS("0"),
    EXCEPTION("-1");

    val code: String

    constructor(code: String) {
        this.code = code
    }
}