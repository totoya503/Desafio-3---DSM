package com.example.desafio3.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.desafio3.R
import com.example.desafio3.data.model.Application
import com.example.desafio3.databinding.FragmentCandidateHomeBinding
import com.example.desafio3.ui.adapters.JobOfferAdapter
import com.example.desafio3.ui.viewmodel.AuthViewModel
import com.example.desafio3.ui.viewmodel.JobViewModel
import com.google.firebase.auth.FirebaseAuth

class CandidateHomeFragment : Fragment() {

    private var _binding: FragmentCandidateHomeBinding? = null
    private val binding get() = _binding!!
    private val jobViewModel: JobViewModel by viewModels()
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCandidateHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvJobOffers.layoutManager = LinearLayoutManager(context)
        
        binding.btnMyApps.setOnClickListener {
            findNavController().navigate(R.id.action_candidateHomeFragment_to_myApplicationsFragment)
        }

        jobViewModel.fetchJobOffers()
        observeViewModel()
    }

    private fun observeViewModel() {
        jobViewModel.jobOffers.observe(viewLifecycleOwner) { offers ->
            binding.rvJobOffers.adapter = JobOfferAdapter(offers) { offer ->
                val currentUser = FirebaseAuth.getInstance().currentUser
                if (currentUser != null) {
                    val application = Application(
                        candidatoId = currentUser.uid,
                        candidatoNombre = currentUser.displayName ?: currentUser.email ?: "Candidato",
                        ofertaId = offer.id,
                        ofertaTitulo = offer.title,
                        empresa = offer.company,
                        descripcion = offer.description,
                        salario = offer.salary
                    )
                    jobViewModel.applyToJob(application)
                    Toast.makeText(context, "Postulación enviada con éxito", Toast.LENGTH_SHORT).show()
                }
            }
        }

        jobViewModel.loading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
