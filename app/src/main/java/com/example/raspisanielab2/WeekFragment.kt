package com.example.raspisanielab2

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.raspisanielab2.adapter.ScheduleAdapter
import com.example.raspisanielab2.data.ScheduleProvider
import com.example.raspisanielab2.databinding.FragmentListBinding
import com.example.raspisanielab2.models.WeekType

class WeekFragment : Fragment(R.layout.fragment_list) {
    private var _binding: FragmentListBinding? = null
    private val binding: FragmentListBinding
        get() = requireNotNull(_binding)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentListBinding.bind(view)

        val realCurrentWeekType = ScheduleProvider.getCurrentWeekType()

        binding.weekTypeSwitch.isChecked = realCurrentWeekType == WeekType.EVEN
        updateList(realCurrentWeekType)

        binding.weekTypeSwitch.setOnCheckedChangeListener { _, isChecked ->
            val selectedType = if (isChecked) WeekType.EVEN else WeekType.ODD
            updateList(selectedType)

            binding.weekTypeSwitch.text = if (isChecked) "Показана ЧЁТНАЯ неделя" else "Показана НЕЧЁТНАЯ неделя"
        }
    }

    private fun updateList(type: WeekType) {
        val filteredList = ScheduleProvider.lessons
            .filter { it.weekType == type }
            .sortedWith(compareBy({ it.dayOfWeek }, { it.time }))

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = ScheduleAdapter(filteredList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}