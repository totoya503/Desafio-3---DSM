package com.example.desafio3.data.remote

import com.example.desafio3.data.model.JobOffer
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {
    @GET("jobs")
    suspend fun getJobOffers(): List<JobOffer>

    @POST("jobs")
    suspend fun addJobOffer(@Body jobOffer: JobOffer): JobOffer

    companion object {
        const val BASE_URL = "https://68163b7232debfe95dbdd500.mockapi.io/academic/v1/"
    }
}
