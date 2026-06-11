package com.example.tts_edudashboard_672022161

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.tts_edudashboard_672022161.databinding.FragmentAccountBinding

class AccountFragment : Fragment() {

    private var _binding: FragmentAccountBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnSimpanProfil.setOnClickListener {
            // Mengambil teks dari input
            val nama = binding.etNama.text.toString().trim()
            val nim = binding.etNim.text.toString().trim()
            val ipkStr = binding.etIpk.text.toString().trim()

            // 1. Validasi pastikan semua field terisi
            if (nama.isEmpty()) {
                binding.etNama.error = getString(R.string.error_kosong)
                return@setOnClickListener
            }
            if (nim.isEmpty()) {
                binding.etNim.error = getString(R.string.error_kosong)
                return@setOnClickListener
            }
            if (ipkStr.isEmpty()) {
                binding.etIpk.error = getString(R.string.error_kosong)
                return@setOnClickListener
            }

            // 2. Validasi khusus rentang nilai IPK (0.00 - 4.00)
            val ipk = ipkStr.toDoubleOrNull()
            if (ipk == null || ipk < 0.00 || ipk > 4.00) {
                binding.etIpk.error = getString(R.string.error_ipk_invalid)
                return@setOnClickListener
            }

            // 3. Jika validasi lolos, kirim data dengan Bundle dan Explicit Intent
            val bundle = Bundle().apply {
                putString("EXTRA_NAMA", nama)
                putString("EXTRA_NIM", nim)
                putString("EXTRA_IPK", ipkStr)
            }

            // (Perhatian: Baris di bawah ini akan merah sementara sampai kita membuat DetailAccountActivity)
            val intent = Intent(requireContext(), DetailAccountActivity::class.java).apply {
                putExtras(bundle)
            }
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}