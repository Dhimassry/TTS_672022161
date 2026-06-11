package com.example.tts_edudashboard_672022161

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tts_edudashboard_672022161.databinding.ActivityDetailAccountBinding

class DetailAccountActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailAccountBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityDetailAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mengaktifkan judul dan tombol Back (<-) di App Bar
        supportActionBar?.title = getString(R.string.detail_appbar_title)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        // Menangkap data Bundle dari Intent yang dikirim oleh AccountFragment
        val bundle = intent.extras
        if (bundle != null) {
            val nama = bundle.getString("EXTRA_NAMA", "")
            val nim = bundle.getString("EXTRA_NIM", "")
            val ipk = bundle.getString("EXTRA_IPK", "")

            // Menerapkan String Formatting localization (mengganti %1$s dengan variabel)
            binding.tvDetailNama.text = getString(R.string.detail_nama, nama)
            binding.tvDetailNim.text = getString(R.string.detail_nim, nim)
            binding.tvDetailIpk.text = getString(R.string.detail_ipk, ipk)
        }
    }

    // Fungsi wajib agar tombol Back di App Bar berfungsi saat ditekan
    override fun onSupportNavigateUp(): Boolean {
        onBackPressedDispatcher.onBackPressed()
        return true
    }
}