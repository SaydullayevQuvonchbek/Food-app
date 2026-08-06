package com.quvonchbek.foodgo

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.RecyclerView

class FavoriteFragment : Fragment() {

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        return inflater.inflate(R.layout.fragment_favorite, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        // Dummy favorites data
        val favoriteBurgers = listOf(
            Burger(1, "Cheeseburger", "Wendy's Burger", 4.9, R.drawable.wendys_burger, 8.24, "The Cheeseburger Wendy's Burger is a classic...", 26),
            Burger(4, "Hamburger", "Fried Chicken Burger", 4.5, R.drawable.fried_chicken_burger, 26.99, "Indulge in our crispy and savory Fried Chicken Burger...", 14)
        )
        
        val adapter = BurgerAdapter(favoriteBurgers) { burger ->
            findNavController().navigate(R.id.action_favoriteFragment_to_detailsFragment)
        }
        
        val rvFavorites = view.findViewById<RecyclerView>(R.id.rvFavorites)
        rvFavorites.layoutManager = GridLayoutManager(requireContext(), 2)
        rvFavorites.adapter = adapter
    }
}
