package com.quvonchbek.foodgo

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.quvonchbek.foodgo.databinding.ItemBurgerBinding

class BurgerAdapter(
    private val burgers: List<Burger>,
    private val onBurgerClick: (Burger) -> Unit
) : RecyclerView.Adapter<BurgerAdapter.BurgerViewHolder>() {

    inner class BurgerViewHolder(private val binding: ItemBurgerBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(burger: Burger) {
            binding.tvName.text = burger.name
            binding.tvBrand.text = burger.brand
            binding.tvRating.text = burger.rating.toString()
            
            Glide.with(binding.root.context)
                .load(burger.imageRes)
                .into(binding.ivBurger)
                
            binding.root.setOnClickListener {
                onBurgerClick(burger)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BurgerViewHolder {
        val binding = ItemBurgerBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BurgerViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BurgerViewHolder, position: Int) {
        holder.bind(burgers[position])
    }

    override fun getItemCount() = burgers.size
}
