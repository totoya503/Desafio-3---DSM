package com.example.desafio3.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.desafio3.databinding.FragmentInterviewerHomeBinding
import com.example.desafio3.ui.adapters.ApplicationAdapter
import com.example.desafio3.ui.viewmodel.JobViewModel

class InterviewerHomeFragment : Fragment() {

    private var _binding: FragmentInterviewerHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: JobViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentInterviewerHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvApplications.layoutManager = LinearLayoutManager(context)

        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.getAllApplications().observe(viewLifecycleOwner) { applications ->
            binding.rvApplications.adapter = ApplicationAdapter(
                applications = applications,
                isInterviewer = true,
                onApprove = { app ->
                    viewModel.updateStatus(app, "Aprobado")
                    Toast.makeText(context, "Solicitud aprobada", Toast.LENGTH_SHORT).show()
                },
                onReject = { app ->
                    viewModel.updateStatus(app, "Rechazado")
                    Toast.makeText(context, "Solicitud rechazada", Toast.LENGTH_SHORT).show()
                }
            )
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
