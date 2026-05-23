package com.example.emory.fragments

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.google.android.material.button.MaterialButton
import com.example.emory.R

class OnboardingFragment : Fragment(R.layout.fragment_onboarding) {

    private var currentSlide = 0

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnNext = view.findViewById<MaterialButton>(R.id.btnNext)
        val tvTitle = view.findViewById<TextView>(R.id.tvOnboardingTitle)
        val tvDesc = view.findViewById<TextView>(R.id.tvOnboardingDesc)
        val indicator1 = view.findViewById<View>(R.id.indicator1)
        val indicator2 = view.findViewById<View>(R.id.indicator2)
        val indicator3 = view.findViewById<View>(R.id.indicator3)

        btnNext.setOnClickListener {
            if (currentSlide < 2) {
                currentSlide++
                updateSlideUI(tvTitle, tvDesc, indicator1, indicator2, indicator3)
            } else {
                // Navigate to home screen
                findNavController().navigate(R.id.action_onboarding_to_home)
            }
        }
    }

    private fun updateSlideUI(
        tvTitle: TextView,
        tvDesc: TextView,
        i1: View,
        i2: View,
        i3: View
    ) {
        when (currentSlide) {
            1 -> {
                tvTitle.text = "Understand your emotional patterns"
                tvDesc.text = "Discover how your mood changes over time and reflect on what truly affects your day."
                i1.setBackgroundResource(R.drawable.unselected_dot)
                i2.setBackgroundResource(R.drawable.selected_dot)
                i3.setBackgroundResource(R.drawable.unselected_dot)
            }
            2 -> {
                tvTitle.text = "Your safe place to reflect"
                tvDesc.text = "A personal space to breathe, write, and understand yourself better — without pressure or judgment."
                i1.setBackgroundResource(R.drawable.unselected_dot)
                i2.setBackgroundResource(R.drawable.unselected_dot)
                i3.setBackgroundResource(R.drawable.selected_dot)
            }
        }
    }
}