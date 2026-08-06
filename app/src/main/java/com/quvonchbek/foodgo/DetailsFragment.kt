package com.quvonchbek.foodgo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.quvonchbek.foodgo.databinding.FragmentDetailsBinding
import com.bumptech.glide.Glide
import androidx.navigation.fragment.findNavController

class DetailsFragment : Fragment() {
    private var _binding: FragmentDetailsBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Dummy data for Details based on screenshot
        val burger = Burger(1, "Cheeseburger", "Wendy's Burger", 4.9, R.drawable.wendys_burger, 8.24, "The Cheeseburger Wendy's Burger is a classic fast food burger that packs a punch of flavor in every bite. Made with a juicy beef patty cooked to perfection, it's topped with melted American cheese, crispy lettuce, ripe tomato, and crunchy pickles.", 26)
        
        binding.tvName.text = "${burger.name} ${burger.brand}"
        binding.tvRating.text = "${burger.rating} - ${burger.timeMinutes} mins"
        binding.tvDescription.text = burger.description
        binding.tvPrice.text = "$${burger.price}"
        
        Glide.with(requireContext()).load(burger.imageRes).into(binding.ivBurger)
        
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
        
        // Setup quantity controls
        var quantity = 2
        binding.tvQuantity.text = quantity.toString()
        binding.btnPlus.setOnClickListener {
            quantity++
            binding.tvQuantity.text = quantity.toString()
        }
        binding.btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                binding.tvQuantity.text = quantity.toString()
            }
        }
        
        binding.btnOrderNow.setOnClickListener {
            findNavController().navigate(R.id.action_detailsFragment_to_customizeFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
