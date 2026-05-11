package com.example.desafio3.data.local

import androidx.room.*
import com.example.desafio3.data.model.Application
import kotlinx.coroutines.flow.Flow

@Dao
interface ApplicationDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertApplication(application: Application)

    @Update
    suspend fun updateApplication(application: Application)

    @Query("SELECT * FROM applications WHERE candidatoId = :candidatoId")
    fun getApplicationsByCandidato(candidatoId: String): Flow<List<Application>>

    @Query("SELECT * FROM applications")
    fun getAllApplications(): Flow<List<Application>>
}
