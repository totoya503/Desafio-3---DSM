package com.example.desafio3.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.desafio3.data.model.Application
import com.example.desafio3.databinding.ItemApplicationBinding

class ApplicationAdapter(
    private val applications: List<Application>,
    private val isInterviewer: Boolean = false,
    private val onApprove: ((Application) -> Unit)? = null,
    private val onReject: ((Application) -> Unit)? = null
) : RecyclerView.Adapter<ApplicationAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemApplicationBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemApplicationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val app = applications[position]
        holder.binding.apply {
            tvOfferTitle.text = app.ofertaTitulo
            tvCompany.text = app.empresa
            tvDescription.text = app.descripcion
            tvSalary.text = if (app.salario.isNotEmpty()) "Salario: $${app.salario}" else ""
            tvCandidateName.text = "Candidato: ${app.candidatoNombre}"
            tvStatus.text = "Estado: ${app.resultado}"

            if (isInterviewer && app.resultado == "Pendiente") {
                layoutActions.visibility = View.VISIBLE
                btnApprove.setOnClickListener { onApprove?.invoke(app) }
                btnReject.setOnClickListener { onReject?.invoke(app) }
            } else {
                layoutActions.visibility = View.GONE
            }
        }
    }

    override fun getItemCount() = applications.size
}
