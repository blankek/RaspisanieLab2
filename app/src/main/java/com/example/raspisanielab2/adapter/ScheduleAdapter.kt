package com.example.raspisanielab2.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.raspisanielab2.data.ScheduleProvider.lessons
import com.example.raspisanielab2.databinding.ItemLessonBinding
import com.example.raspisanielab2.models.Lesson
import com.example.raspisanielab2.models.WeekType

class ScheduleAdapter(private val lessons: List<Lesson>) :
    RecyclerView.Adapter<ScheduleAdapter.ScheduleViewHolder>() {

    class ScheduleViewHolder(
        val binding: ItemLessonBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(lesson: Lesson) {
            val dayName = when(lesson.dayOfWeek) {
                2 -> "ПОНЕДЕЛЬНИК"
                3 -> "ВТОРНИК"
                4 -> "СРЕДА"
                5 -> "ЧЕТВЕРГ"
                6 -> "ПЯТНИЦА"
                7 -> "СУББОТА"
                else -> "ВОСКРЕСЕНЬЕ"
            }

            val weekTypeText = if (lesson.weekType == WeekType.EVEN) "Чётная" else "Нечётная"

            with(binding) {
                textDayLabel.text = dayName
                textWeekTypeLabel.text = weekTypeText
                textTime.text = lesson.time
                textTitle.text = lesson.title
                textRoom.text = "Ауд. ${lesson.room}"
                textTeacher.text = lesson.teacher
            }
        }
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ScheduleViewHolder {
        val context = parent.context
        val inflater = LayoutInflater.from(context)
        val binding = ItemLessonBinding.inflate(inflater, parent, false)

        return ScheduleViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ScheduleViewHolder,
        position: Int
    ) {
        holder.bind(lessons[position])
    }


    override fun getItemCount() = lessons.size
}