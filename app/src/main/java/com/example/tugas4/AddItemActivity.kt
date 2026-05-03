package com.example.tugas4

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.tugas4.databinding.ActivityAddItemBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddItemActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddItemBinding
    private val database by lazy { AppDatabase.getInstance(applicationContext) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.buttonSimpan.setOnClickListener {
            val nama = binding.editNamaBarang.text.toString().trim()
            val jumlahText = binding.editJumlah.text.toString().trim()
            val kondisi = binding.editKondisi.text.toString().trim()

            if (nama.isEmpty() || jumlahText.isEmpty() || kondisi.isEmpty()) {
                Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val jumlah = jumlahText.toIntOrNull()
            if (jumlah == null) {
                Toast.makeText(this, R.string.error_jumlah_invalid, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                withContext(Dispatchers.IO) {
                    database.itemDao().insert(
                        Item(
                            namaBarang = nama,
                            jumlah = jumlah,
                            kondisi = kondisi
                        )
                    )
                }
                finish()
            }
        }
    }
}
