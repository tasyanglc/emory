package com.example.emory.fragments

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.example.emory.R
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SplashFragment : Fragment(R.layout.fragment_splash) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Delay 2.5 detik lalu navigasi ke Onboarding
        viewLifecycleOwner.lifecycleScope.launch {
            delay(2500)
            // Pastikan action ini sesuai dengan ID di nav_graph.xml
            findNavController().navigate(R.id.action_splash_to_onboarding)
        }
    }
}