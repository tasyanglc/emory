package com.example.emory.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.emory.R
import com.example.emory.data.Mood
import com.example.emory.data.JournalRepository
import com.example.emory.databinding.FragmentWriteBinding

class WriteFragment : Fragment() {

    private var _binding: FragmentWriteBinding? = null
    private val binding get() = _binding!!

    private var selectedMood: Mood? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Map mood buttons
        val moodButtons = mapOf(
            Mood.HAPPY to Pair(binding.btnMoodHappy, Pair(binding.ivMoodHappy, binding.tvMoodHappy)),
            Mood.CALM to Pair(binding.btnMoodCalm, Pair(binding.ivMoodCalm, binding.tvMoodCalm)),
            Mood.TIRED to Pair(binding.btnMoodTired, Pair(binding.ivMoodTired, binding.tvMoodTired)),
            Mood.SAD to Pair(binding.btnMoodSad, Pair(binding.ivMoodSad, binding.tvMoodSad)),
            Mood.MAD to Pair(binding.btnMoodMad, Pair(binding.ivMoodMad, binding.tvMoodMad)),
            Mood.STRESS to Pair(binding.btnMoodStress, Pair(binding.ivMoodStress, binding.tvMoodStress))
        )

        // Set click listeners for mood buttons
        moodButtons.forEach { (mood, views) ->
            views.first.setOnClickListener {
                selectMood(mood, moodButtons)
            }
        }

        binding.btnSave.setOnClickListener {
            val title = binding.etTitle.text.toString().trim()
            val story = binding.etStory.text.toString().trim()

            if (selectedMood == null) {
                Toast.makeText(requireContext(), "Please select how you are feeling!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (title.isEmpty() || story.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save entry to repository
            JournalRepository.addEntry(title, story, selectedMood!!)

            Toast.makeText(requireContext(), "Reflection saved successfully", Toast.LENGTH_SHORT).show()

            // Reset UI
            binding.etTitle.text.clear()
            binding.etStory.text.clear()
            clearMoodSelection(moodButtons)
        }
    }

    private fun selectMood(mood: Mood, moodButtons: Map<Mood, Pair<LinearLayout, Pair<ImageView, TextView>>>) {
        selectedMood = mood
        moodButtons.forEach { (m, views) ->
            val layout = views.first
            val iv = views.second.first
            val tv = views.second.second
            if (m == mood) {
                layout.setBackgroundResource(R.drawable.bg_mood_button_selected)
                iv.setColorFilter(ContextCompat.getColor(requireContext(), android.R.color.white))
                tv.setTextColor(ContextCompat.getColor(requireContext(), android.R.color.white))
            } else {
                layout.setBackgroundResource(R.drawable.bg_mood_button_unselected)
                iv.setColorFilter(ContextCompat.getColor(requireContext(), R.color.text_primary))
                tv.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_primary))
            }
        }
    }

    private fun clearMoodSelection(moodButtons: Map<Mood, Pair<LinearLayout, Pair<ImageView, TextView>>>) {
        selectedMood = null
        moodButtons.forEach { (_, views) ->
            val layout = views.first
            val iv = views.second.first
            val tv = views.second.second
            layout.setBackgroundResource(R.drawable.bg_mood_button_unselected)
            iv.setColorFilter(ContextCompat.getColor(requireContext(), R.color.text_primary))
            tv.setTextColor(ContextCompat.getColor(requireContext(), R.color.text_primary))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}