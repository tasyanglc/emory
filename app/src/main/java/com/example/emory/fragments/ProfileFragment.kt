package com.example.emory.fragments

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.emory.R
import com.example.emory.data.JournalRepository
import com.example.emory.databinding.FragmentProfileBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar

// Halaman Profil Pengguna dengan M3 MaterialToolbar, Option Menu, M3 Dialog, dan Snackbar (Soal FP)
class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        updateUI()

        binding.btnEditName.setOnClickListener {
            showEditNameDialog()
        }

        // Menerapkan Option Menu pada MaterialToolbar M3 (Materi Pertemuan 6 & Soal FP)
        // Toolbar profil merujuk ke resource menu/profile_menu.xml
        binding.toolbarProfile.setOnMenuItemClickListener { menuItem ->
            when (menuItem.itemId) {
                R.id.menu_about -> {
                    // Menampilkan M3 Dialog Informasi (Soal FP)
                    showAboutDialog()
                    true
                }
                R.id.menu_help -> {
                    Toast.makeText(requireContext(), "Opening Help & Support...", Toast.LENGTH_SHORT).show()
                    true
                }
                else -> false
            }
        }

        // Menerapkan M3 Dialog & Snackbar untuk Konfirmasi Log Out (Soal FP)
        binding.btnLogOut.setOnClickListener {
            MaterialAlertDialogBuilder(requireContext())
                .setTitle("Log Out")
                .setMessage("Are you sure you want to log out from Emory?")
                .setPositiveButton("Log Out") { dialog, _ ->
                    dialog.dismiss()
                    // Menampilkan Snackbar dengan tombol Aksi (Soal FP)
                    Snackbar.make(binding.root, "Logged out successfully!", Snackbar.LENGTH_LONG)
                        .setAction("Undo") {
                            Toast.makeText(requireContext(), "Undo Log Out action!", Toast.LENGTH_SHORT).show()
                        }
                        .show()
                }
                .setNegativeButton("Cancel") { dialog, _ ->
                    dialog.dismiss()
                }
                .show()
        }
    }

    override fun onResume() {
        super.onResume()
        updateUI() // Segarkan metrik data saat fragment aktif kembali
    }

    private fun updateUI() {
        binding.tvProfileName.text = JournalRepository.getUsername()
        binding.tvStatEntriesCount.text = JournalRepository.getEntries().size.toString()
        binding.tvStatStreak.text = "${JournalRepository.getStreak()} Days"
        binding.tvStatDominantMood.text = JournalRepository.getDominantMood()
    }

    private fun showEditNameDialog() {
        val builder = AlertDialog.Builder(requireContext())
        builder.setTitle("Edit Username")

        val input = EditText(requireContext())
        input.setText(JournalRepository.getUsername())
        input.setSelection(input.text.length)
        builder.setView(input)

        builder.setPositiveButton("Save") { dialog, _ ->
            val newName = input.text.toString().trim()
            if (newName.isNotEmpty()) {
                JournalRepository.setUsername(newName)
                updateUI()
                Toast.makeText(requireContext(), "Username updated!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(requireContext(), "Name cannot be empty", Toast.LENGTH_SHORT).show()
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.cancel()
        }

        builder.show()
    }

    // Fungsi M3 Dialog Informasi (Materi Soal FP)
    private fun showAboutDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("About Emory App")
            .setMessage("Emory adalah aplikasi jurnal refleksi diri yang dikembangkan menggunakan panduan Material Design 3 dan Kotlin dasar untuk membantu menjaga kesehatan mental harian Anda.")
            .setPositiveButton("Awesome") { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}