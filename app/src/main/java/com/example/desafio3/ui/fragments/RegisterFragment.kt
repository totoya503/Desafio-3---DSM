package com.example.desafio3.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.desafio3.R
import com.example.desafio3.databinding.FragmentRegisterBinding
import com.example.desafio3.ui.viewmodel.AuthViewModel

class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentRegisterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rgRol.setOnCheckedChangeListener { _, checkedId ->
            binding.layoutCandidatoExtra.visibility = if (checkedId == R.id.rbCandidato) View.VISIBLE else View.GONE
        }

        binding.btnRegister.setOnClickListener {
            val nombre = binding.etNombre.text.toString()
            val apellido = binding.etApellido.text.toString()
            val email = binding.etEmail.text.toString()
            val pass = binding.etPassword.text.toString()
            val rol = if (binding.rbCandidato.isChecked) "Candidato" else "Entrevistador"
            
            val exp = binding.etExp.text.toString().toIntOrNull() ?: 0
            val titulo = binding.etTitulo.text.toString()

            if (nombre.isNotEmpty() && apellido.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty()) {
                viewModel.register(nombre, apellido, email, pass, rol, exp, titulo)
            } else {
                Toast.makeText(context, "Por favor completa los campos obligatorios", Toast.LENGTH_SHORT).show()
            }
        }

        observeViewModel()
    }

    private fun observeViewModel() {
        viewModel.user.observe(viewLifecycleOwner) { user ->
            if (user != null) {
                if (user.rol == "Candidato") {
                    findNavController().navigate(R.id.action_registerFragment_to_candidateHomeFragment)
                } else {
                    findNavController().navigate(R.id.action_registerFragment_to_interviewerHomeFragment)
                }
            }
        }

        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
