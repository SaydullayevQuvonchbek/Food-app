package com.quvonchbek.foodgo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.quvonchbek.foodgo.databinding.FragmentHomeBinding

import androidx.recyclerview.widget.GridLayoutManager
import androidx.navigation.fragment.findNavController

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        val burgers = listOf(
            Burger(1, "Cheeseburger", "Wendy's Burger", 4.9, R.drawable.wendys_burger, 8.24, "The Cheeseburger Wendy's Burger is a classic fast food burger that packs a punch of flavor in every bite.", 26),
            Burger(2, "Hamburger", "Veggie Burger", 4.8, R.drawable.veggie_burger, 9.99, "Enjoy our delicious Hamburger Veggie Burger, made with a savory blend of fresh vegetables and herbs.", 14),
            Burger(3, "Hamburger", "Chicken Burger", 4.6, R.drawable.chicken_burger, 12.48, "Our chicken burger is a delicious and healthier alternative to traditional beef burgers.", 42),
            Burger(4, "Hamburger", "Fried Chicken Burger", 4.5, R.drawable.fried_chicken_burger, 26.99, "Indulge in our crispy and savory Fried Chicken Burger, hand-breaded and deep-fried to perfection.", 14)
        )
        
        val adapter = BurgerAdapter(burgers) { burger ->
            findNavController().navigate(R.id.action_homeFragment_to_detailsFragment)
        }
        
        binding.rvBurgers.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvBurgers.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
