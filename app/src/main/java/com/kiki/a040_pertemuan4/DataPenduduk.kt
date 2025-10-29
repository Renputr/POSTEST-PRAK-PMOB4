package com.kiki.a040_pertemuan4

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tb_penduduk")
data class DataPenduduk(
	@PrimaryKey(autoGenerate = true)
	@ColumnInfo(name = "id")
	var id: Int = 0,

	@ColumnInfo(name = "nama_lengkap")
	var namaLengkap: String,

	@ColumnInfo(name = "nik")
	var nik: String,

	@ColumnInfo(name = "kabupaten")
	var kabupaten: String,

	@ColumnInfo(name = "kecamatan")
	var kecamatan: String,

	@ColumnInfo(name = "desa")
	var desa: String,

	@ColumnInfo(name = "rt")
	var rt: String,

	@ColumnInfo(name = "rw")
	var rw: String,

	@ColumnInfo(name = "jenis_kelamin")
	var jenisKelamin: String,

	@ColumnInfo(name = "status_pernikahan")
	var statusPernikahan: String,
)
