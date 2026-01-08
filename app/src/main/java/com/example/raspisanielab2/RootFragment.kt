package com.example.raspisanielab2

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import com.example.raspisanielab2.databinding.FragmentListBinding
import com.example.raspisanielab2.databinding.FragmentRootBinding

class RootFragment : Fragment(R.layout.fragment_root) {
    private var _binding: FragmentRootBinding? = null
    private val binding: FragmentRootBinding
        get() = requireNotNull(_binding)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentRootBinding.bind(view)

        binding.bottomNav.setOnItemSelectedListener { item ->
            val fragment = when (item.itemId) {
                R.id.dayFragment -> TodayFragment()
                R.id.weekFragment -> WeekFragment()
                else -> TodayFragment()
            }

            childFragmentManager.beginTransaction()
                .replace(R.id.root_container, fragment)
                .commit()
            true
        }

        if (childFragmentManager.findFragmentById(R.id.root_container) == null) {
            binding.bottomNav.selectedItemId = R.id.dayFragment
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}