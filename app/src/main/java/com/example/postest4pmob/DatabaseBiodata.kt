package com.example.postest4pmob
//M. Agung Pratama - 2300018005
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.postest4pmob.BiodataDao

@Database(entities = [Biodata::class], version = 1, exportSchema = false)
abstract class DatabaseBiodata : RoomDatabase() {
    abstract fun biodataDao(): BiodataDao

    companion object {
        @Volatile
        private var INSTANCE: DatabaseBiodata? = null

        fun getDatabase(context: Context): DatabaseBiodata {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    DatabaseBiodata::class.java,
                    "db_biodata"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
