package com.example.raspisanielab2.data

import com.example.raspisanielab2.models.Lesson
import com.example.raspisanielab2.models.WeekType
import java.util.Calendar

object ScheduleProvider {
    val lessons = listOf(
        // --- ПОНЕДЕЛЬНИК ---
        Lesson("Математический анализ", "09:00 - 10:30", "401", "Иванов И.И.", Calendar.MONDAY, WeekType.ODD),
        Lesson("История", "10:40 - 12:10", "204", "Петрова А.В.", Calendar.MONDAY, WeekType.ODD),
        Lesson("Информатика (Лаб)", "12:20 - 13:50", "105", "Степанов К.А.", Calendar.MONDAY, WeekType.ODD),

        Lesson("Физика", "09:00 - 10:30", "305", "Сидоров С.С.", Calendar.MONDAY, WeekType.EVEN),
        Lesson("Экономика", "10:40 - 12:10", "212", "Лисицына М.В.", Calendar.MONDAY, WeekType.EVEN),

        // --- ВТОРНИК ---
        Lesson("ООП (Лекция)", "09:00 - 10:30", "102", "Козлов Д.Р.", Calendar.TUESDAY, WeekType.ODD),
        Lesson("Дискретная математика", "10:40 - 12:10", "405", "Михайлов М.А.", Calendar.TUESDAY, WeekType.ODD),

        Lesson("ООП (Практика)", "09:00 - 10:30", "108", "Козлов Д.Р.", Calendar.TUESDAY, WeekType.EVEN),
        Lesson("Психология", "10:40 - 12:10", "501", "Морозова Е.В.", Calendar.TUESDAY, WeekType.EVEN),
        Lesson("Базы данных", "12:20 - 13:50", "203", "Павлов А.П.", Calendar.TUESDAY, WeekType.EVEN),

        // --- СРЕДА ---
        Lesson("Иностранный язык", "09:00 - 10:30", "210", "Кузнецова Е.Н.", Calendar.WEDNESDAY, WeekType.ODD),
        Lesson("Физкультура", "10:40 - 12:10", "Спортзал", "Смирнов К.С.", Calendar.WEDNESDAY, WeekType.ODD),

        Lesson("Иностранный язык", "09:00 - 10:30", "210", "Кузнецова Е.Н.", Calendar.WEDNESDAY, WeekType.EVEN),
        Lesson("Дискретная математика", "14:00 - 15:30", "405", "Михайлов М.А.", Calendar.WEDNESDAY, WeekType.EVEN),
        Lesson("Социология", "15:40 - 17:10", "302", "Федоров В.В.", Calendar.WEDNESDAY, WeekType.EVEN),

        // --- ЧЕТВЕРГ ---
        Lesson("Теория вероятностей", "09:00 - 10:30", "408", "Григорьев С.Т.", Calendar.THURSDAY, WeekType.ODD),
        Lesson("Алгоритмы и структуры", "10:40 - 12:10", "110", "Белов Г.А.", Calendar.THURSDAY, WeekType.ODD),
        Lesson("Физкультура", "12:20 - 13:50", "Спортзал", "Смирнов К.С.", Calendar.THURSDAY, WeekType.ODD),

        Lesson("Правоведение", "10:40 - 12:10", "303", "Дмитриев Р.О.", Calendar.THURSDAY, WeekType.EVEN),
        Lesson("Алгоритмы (Лаб)", "12:20 - 13:50", "112", "Белов Г.А.", Calendar.THURSDAY, WeekType.EVEN),

        // --- ПЯТНИЦА ---
        Lesson("Сети и телекоммуникации", "09:00 - 10:30", "201", "Алексеев П.Б.", Calendar.FRIDAY, WeekType.ODD),
        Lesson("Архитектура ЭВМ", "10:40 - 12:10", "205", "Николаев Д.С.", Calendar.FRIDAY, WeekType.ODD),

        Lesson("Сети (Лаб)", "09:00 - 10:30", "207", "Алексеев П.Б.", Calendar.FRIDAY, WeekType.EVEN),
        Lesson("Культурология", "12:20 - 13:50", "409", "Тихонова И.В.", Calendar.FRIDAY, WeekType.EVEN),
        Lesson("Операционные системы", "14:00 - 15:30", "115", "Волков С.М.", Calendar.FRIDAY, WeekType.EVEN),

        // --- СУББОТА ---
        Lesson("Самостоятельная работа", "10:40 - 12:10", "Библиотека", "-", Calendar.SATURDAY, WeekType.ODD),
        Lesson("Проектная деятельность", "09:00 - 10:30", "Технопарк", "Борисов А.А.", Calendar.SATURDAY, WeekType.EVEN)
    )

    fun getCurrentWeekType(): WeekType {
        val weekOfYear = Calendar.getInstance().get(Calendar.WEEK_OF_YEAR)
        return if (weekOfYear % 2 == 0) WeekType.EVEN else WeekType.ODD
    }
}