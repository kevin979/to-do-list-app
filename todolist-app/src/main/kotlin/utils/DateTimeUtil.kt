package com.yjr.utils

import java.text.SimpleDateFormat
import java.util.*

class DateTimeUtil {
    companion object {
        fun getCurrentTimeLong(): Long {
            return System.currentTimeMillis()
        }

        fun longToDateTimeStr(time: Long): String {
            return longToDateTime(time, "yyyy-MM-dd HH:mm:ss")
        }

        fun longToDateStr(time: Long): String {
            return longToDateTime(time, "yyyy-MM-dd")
        }

        fun stringToDateTimeLong(str: String): Long {
            val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            return formatter.parse(str).time
        }

        private fun longToDateTime(time: Long, pattern: String): String {
            val date = Date(time)
            val formatter = SimpleDateFormat(pattern, Locale.getDefault())
            return formatter.format(date)
        }
    }
}