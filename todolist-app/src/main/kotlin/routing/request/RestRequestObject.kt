package com.yjr.routing.request

import kotlinx.serialization.Serializable

@Serializable
class RestRequestObject<T> {
    var body: T

    constructor(body: T) {
        this.body = body
    }
}
