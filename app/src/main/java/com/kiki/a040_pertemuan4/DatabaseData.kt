package com.kiki.a040_pertemuan4

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [DataPenduduk::class], version = 1, exportSchema = false)
abstract class DatabaseData : RoomDatabase() {

	// Ganti BarangDao → PendudukDao (DAO baru)
	abstract fun pendudukDao(): PendudukDao

	companion object {
		@Volatile
		private var INSTANCE: DatabaseData? = null

		fun getDatabase(context: Context): DatabaseData {
			return INSTANCE ?: synchronized(this) {
				val instance = Room.databaseBuilder(
					context.applicationContext,
					DatabaseData::class.java,
					"db_penduduk" // ganti nama database agar sesuai
				).build()
				INSTANCE = instance
				instance
			}
		}
	}
}
