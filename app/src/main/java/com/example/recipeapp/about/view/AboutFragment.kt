package com.example.recipeapp.about.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.recipeapp.R
import com.google.android.material.bottomnavigation.BottomNavigationView

class AboutFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_about, container, false)

        val back = view.findViewById<ImageView>(R.id.aboutBackIcon)
        back.setOnClickListener{
            findNavController().popBackStack()
        }

        return view
    }
}