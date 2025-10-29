package com.kiki.a040_pertemuan4

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface PendudukDao {

	@Insert(onConflict = OnConflictStrategy.IGNORE)
	fun insert(dataPenduduk: DataPenduduk)

	@Update
	fun update(dataPenduduk: DataPenduduk)

	@Delete
	fun delete(dataPenduduk: DataPenduduk)

	// Query ambil semua data (menggunakan LiveData)
	@Query("SELECT * FROM tb_penduduk ORDER BY id ASC")
	fun getAllPenduduk(): LiveData<List<DataPenduduk>>

	// Query ambil semua data secara langsung (tanpa LiveData)
	@Query("SELECT * FROM tb_penduduk ORDER BY id ASC")
	fun getAllPendudukNow(): List<DataPenduduk>

	// Query ambil data by ID
	@Query("SELECT * FROM tb_penduduk WHERE id = :pendudukId LIMIT 1")
	fun getPendudukById(pendudukId: Int): DataPenduduk
}
