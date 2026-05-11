package com.example.desafio3.ui.viewmodel

import android.app.Application as App
import androidx.lifecycle.*
import com.example.desafio3.data.local.AppDatabase
import com.example.desafio3.data.model.Application
import com.example.desafio3.data.model.JobOffer
import com.example.desafio3.data.repository.JobRepository
import kotlinx.coroutines.launch

class JobViewModel(application: App) : AndroidViewModel(application) {
    private val repository: JobRepository
    
    private val _jobOffers = MutableLiveData<List<JobOffer>>()
    val jobOffers: LiveData<List<JobOffer>> = _jobOffers

    private val _loading = MutableLiveData<Boolean>()
    val loading: LiveData<Boolean> = _loading

    init {
        val dao = AppDatabase.getDatabase(application).applicationDao()
        repository = JobRepository(dao)
    }

    fun fetchJobOffers() {
        _loading.value = true
        viewModelScope.launch {
            _jobOffers.value = repository.getJobOffers()
            _loading.value = false
        }
    }

    fun applyToJob(application: Application) {
        viewModelScope.launch {
            repository.applyToJob(application)
        }
    }

    fun getMyApplications(candidatoId: String): LiveData<List<Application>> {
        return repository.getApplicationsForCandidato(candidatoId).asLiveData()
    }

    fun getAllApplications(): LiveData<List<Application>> {
        return repository.getAllApplications().asLiveData()
    }

    fun updateStatus(application: Application, newStatus: String) {
        viewModelScope.launch {
            repository.updateApplicationStatus(application.copy(resultado = newStatus))
        }
    }
}
