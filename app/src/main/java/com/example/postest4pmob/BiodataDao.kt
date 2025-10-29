package com.example.postest4pmob
//M. Agung Pratama - 2300018005
import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.postest4pmob.Biodata

@Dao
interface BiodataDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insert(biodata: Biodata)

    @Query("DELETE FROM biodata")
    fun deleteAll()

    @Query("SELECT * FROM biodata ORDER BY id ASC")
    fun getAllSync(): List<Biodata>

    @Query("SELECT * FROM biodata ORDER BY id ASC")
    fun getAllLive(): LiveData<List<Biodata>>
}
