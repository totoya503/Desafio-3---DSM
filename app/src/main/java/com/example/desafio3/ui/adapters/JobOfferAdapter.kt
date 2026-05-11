package com.example.desafio3.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.desafio3.data.model.JobOffer
import com.example.desafio3.databinding.ItemJobOfferBinding

class JobOfferAdapter(
    private val offers: List<JobOffer>,
    private val onApplyClick: (JobOffer) -> Unit
) : RecyclerView.Adapter<JobOfferAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemJobOfferBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemJobOfferBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val offer = offers[position]
        holder.binding.apply {
            tvTitle.text = offer.title
            tvCompany.text = offer.company
            tvDescription.text = offer.description
            tvSalary.text = "Salario: $${offer.salary}"
            btnApply.setOnClickListener { onApplyClick(offer) }
        }
    }

    override fun getItemCount() = offers.size
}
