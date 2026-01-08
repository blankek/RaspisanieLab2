package com.example.raspisanielab2

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.raspisanielab2.adapter.ScheduleAdapter
import com.example.raspisanielab2.data.ScheduleProvider
import com.example.raspisanielab2.databinding.FragmentListBinding
import java.util.Calendar

class TodayFragment : Fragment(R.layout.fragment_list) {
    private var _binding: FragmentListBinding? = null
    private val binding: FragmentListBinding
        get() = requireNotNull(_binding)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentListBinding.bind(view)

        val currentDay = Calendar.getInstance().get(Calendar.DAY_OF_WEEK)
        val currentWeekType = ScheduleProvider.getCurrentWeekType()

        val filteredList = ScheduleProvider.lessons.filter {
            it.dayOfWeek == currentDay && it.weekType == currentWeekType
        }.sortedBy { it.time }

        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = ScheduleAdapter(filteredList)
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}