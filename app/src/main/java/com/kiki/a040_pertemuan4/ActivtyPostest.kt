package com.kiki.a040_pertemuan4

import android.os.Bundle
import android.text.InputFilter
import android.text.InputType
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class ActivityPostest : AppCompatActivity() {

    private lateinit var etNamaLengkap: EditText
    private lateinit var etNIK: EditText
    private lateinit var etKabupaten: EditText
    private lateinit var etKecamatan: EditText
    private lateinit var etDesa: EditText
    private lateinit var etRT: EditText
    private lateinit var etRW: EditText
    private lateinit var rgJenisKelamin: RadioGroup
    private lateinit var rbLaki: RadioButton
    private lateinit var rbPerempuan: RadioButton
    private lateinit var spStatus: Spinner
    private lateinit var btnSimpan: Button
    private lateinit var btnReset: Button
    private lateinit var tvDaftar: TextView

    private lateinit var pendudukDao: PendudukDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_postest)

        // 🔹 Inisialisasi database dan DAO
        val db = DatabaseData.getDatabase(this)
        pendudukDao = db.pendudukDao()

        // 🔹 Inisialisasi komponen UI
        etNamaLengkap = findViewById(R.id.etNamaLengkap)
        etNIK = findViewById(R.id.etNIK)
        etKabupaten = findViewById(R.id.etKabupaten)
        etKecamatan = findViewById(R.id.etKecamatan)
        etDesa = findViewById(R.id.etDesa)
        etRT = findViewById(R.id.etRT)
        etRW = findViewById(R.id.etRW)
        rgJenisKelamin = findViewById(R.id.rgJenisKelamin)
        rbLaki = findViewById(R.id.rbLaki)
        rbPerempuan = findViewById(R.id.rbPerempuan)
        spStatus = findViewById(R.id.spStatus)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnReset = findViewById(R.id.btnReset)
        tvDaftar = findViewById(R.id.tvDaftar)

        // 🟢 Batasi input NIK hanya angka & maksimal 16 digit
        etNIK.inputType = InputType.TYPE_CLASS_NUMBER
        etNIK.filters = arrayOf(InputFilter.LengthFilter(16))

        // 🔹 Tombol Simpan
        btnSimpan.setOnClickListener {
            simpanData()
        }

        // 🔹 Tombol Reset
        btnReset.setOnClickListener {
            resetData()
        }

        // 🔹 Tampilkan data awal
        tampilkanDataPenduduk()
    }

    private fun simpanData() {
        val nama = etNamaLengkap.text.toString().trim()
        val nik = etNIK.text.toString().trim()
        val kabupaten = etKabupaten.text.toString().trim()
        val kecamatan = etKecamatan.text.toString().trim()
        val desa = etDesa.text.toString().trim()
        val rt = etRT.text.toString().trim()
        val rw = etRW.text.toString().trim()

        val kelamin = when (rgJenisKelamin.checkedRadioButtonId) {
            R.id.rbLaki -> "Laki-Laki"
            R.id.rbPerempuan -> "Perempuan"
            else -> ""
        }

        val status = spStatus.selectedItem.toString()

        // 🔹 Validasi input kosong
        if (nama.isEmpty() || nik.isEmpty() || kabupaten.isEmpty() || kecamatan.isEmpty()
            || desa.isEmpty() || rt.isEmpty() || rw.isEmpty() || kelamin.isEmpty()
        ) {
            Toast.makeText(this, "Semua data harus diisi!", Toast.LENGTH_LONG).show()
            return
        }

        // 🔹 Validasi panjang NIK
        if (nik.length != 16) {
            Toast.makeText(this, "NIK harus terdiri dari 16 angka!", Toast.LENGTH_LONG).show()
            return
        }

        // 🔹 Simpan ke database pakai coroutine
        lifecycleScope.launch(Dispatchers.IO) {
            val dataBaru = DataPenduduk(
                namaLengkap = nama,
                nik = nik,
                kabupaten = kabupaten,
                kecamatan = kecamatan,
                desa = desa,
                rt = rt,
                rw = rw,
                jenisKelamin = kelamin,
                statusPernikahan = status
            )

            pendudukDao.insert(dataBaru)

            withContext(Dispatchers.Main) {
                Toast.makeText(this@ActivityPostest, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                resetInput()
                tampilkanDataPenduduk()
            }
        }
    }

    private fun tampilkanDataPenduduk() {
        lifecycleScope.launch(Dispatchers.IO) {
            val dataList = pendudukDao.getAllPendudukNow()
            val daftar = dataList.joinToString("\n\n") {
                "${it.id}. ${it.namaLengkap} (${it.jenisKelamin})\n" +
                        "NIK: ${it.nik}\n" +
                        "Alamat: ${it.desa}, ${it.kecamatan}, ${it.kabupaten} (RT ${it.rt}/RW ${it.rw})\n" +
                        "Status: ${it.statusPernikahan}"
            }

            withContext(Dispatchers.Main) {
                if (dataList.isEmpty()) {
                    tvDaftar.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."
                } else {
                    tvDaftar.text = "Daftar Warga Negara:\n$daftar"
                }
            }
        }
    }

    private fun resetInput() {
        etNamaLengkap.text.clear()
        etNIK.text.clear()
        etKabupaten.text.clear()
        etKecamatan.text.clear()
        etDesa.text.clear()
        etRT.text.clear()
        etRW.text.clear()
        rgJenisKelamin.clearCheck()
        spStatus.setSelection(0)
    }

    private fun resetData() {
        lifecycleScope.launch(Dispatchers.IO) {
            val semuaData = pendudukDao.getAllPendudukNow()
            semuaData.forEach { pendudukDao.delete(it) }

            withContext(Dispatchers.Main) {
                tvDaftar.text = "Daftar Warga Negara:\nBelum ada data warga yang tersimpan."
                Toast.makeText(this@ActivityPostest, "Semua data telah dihapus", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
