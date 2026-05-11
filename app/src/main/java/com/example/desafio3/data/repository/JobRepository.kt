package com.example.desafio3.data.repository

import com.example.desafio3.data.local.ApplicationDao
import com.example.desafio3.data.model.Application
import com.example.desafio3.data.model.JobOffer
import com.example.desafio3.data.remote.RetrofitClient
import kotlinx.coroutines.flow.Flow

class JobRepository(private val applicationDao: ApplicationDao) {
    private val apiService = RetrofitClient.apiService

    suspend fun getJobOffers(): List<JobOffer> {
        return try {
            apiService.getJobOffers()
        } catch (e: Exception) {
            emptyList()
        }
    }

    suspend fun addJobOffer(jobOffer: JobOffer): Result<Unit> {
        return try {
            apiService.addJobOffer(jobOffer)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun applyToJob(application: Application) {
        applicationDao.insertApplication(application)
    }

    suspend fun updateApplicationStatus(application: Application) {
        applicationDao.updateApplication(application)
    }

    fun getApplicationsForCandidato(candidatoId: String): Flow<List<Application>> {
        return applicationDao.getApplicationsByCandidato(candidatoId)
    }

    fun getAllApplications(): Flow<List<Application>> {
        return applicationDao.getAllApplications()
    }
}
