package com.yjr.utils

import com.yjr.enumerate.YNEnum

class EnumUtil {
    companion object {
        fun strToBoolean(value: String): Boolean {
            return value == YNEnum.Y.code
        }
    }
}