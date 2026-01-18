package com.yjr.routing.response

import com.yjr.enumerate.ResponseStatusEnum
import kotlinx.serialization.Serializable

@Serializable
class RestResponseObject<T> {
    var status: String
    var body: T? = null

    constructor(status: ResponseStatusEnum, body: T) {
        this.status = status.code
        this.body = body
    }
}
