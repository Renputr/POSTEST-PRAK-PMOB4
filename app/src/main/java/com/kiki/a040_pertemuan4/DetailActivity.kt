package com.kiki.a040_pertemuan4

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class DetailActivity : AppCompatActivity() {

    private lateinit var pendudukDao: PendudukDao

    private lateinit var tvNama: TextView
    private lateinit var tvNIK: TextView
    private lateinit var tvAlamat: TextView
    private lateinit var tvJenisKelamin: TextView
    private lateinit var tvStatus: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 🔹 Inisialisasi DAO
        val db = DatabaseData.getDatabase(this)
        pendudukDao = db.pendudukDao()

        // 🔹 Inisialisasi TextView
        tvNama = findViewById(R.id.tvNama)
        tvNIK = findViewById(R.id.tvNIK)
        tvAlamat = findViewById(R.id.tvAlamat)
        tvJenisKelamin = findViewById(R.id.tvJenisKelamin)
        tvStatus = findViewById(R.id.tvStatus)

        // 🔹 Ambil id dari Intent
        val pendudukId = intent.getIntExtra("penduduk_id", -1)

        if (pendudukId != -1) {
            tampilkanDetail(pendudukId)
        } else {
            tvNama.text = "Data tidak ditemukan!"
        }
    }

    private fun tampilkanDetail(id: Int) {
        lifecycleScope.launch(Dispatchers.IO) {
            val data = pendudukDao.getPendudukById(id)
            withContext(Dispatchers.Main) {
                if (data != null) {
                    tvNama.text = "Nama: ${data.namaLengkap}"
                    tvNIK.text = "NIK: ${data.nik}"
                    tvAlamat.text =
                        "Alamat: RT ${data.rt}/RW ${data.rw}, ${data.desa}, ${data.kecamatan}, ${data.kabupaten}"
                    tvJenisKelamin.text = "Jenis Kelamin: ${data.jenisKelamin}"
                    tvStatus.text = "Status Pernikahan: ${data.statusPernikahan}"
                } else {
                    tvNama.text = "Data tidak ditemukan di database!"
                }
            }
        }
    }
}
