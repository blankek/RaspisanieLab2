package com.example.raspisanielab2.models

data class Lesson(
    val title: String,
    val time: String,
    val room: String,
    val teacher: String,
    val dayOfWeek: Int,
    val weekType: WeekType
)
enum class WeekType{
    EVEN,
    ODD
}