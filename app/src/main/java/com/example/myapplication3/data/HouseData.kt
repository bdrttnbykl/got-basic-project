package com.example.myapplication3.data

import android.graphics.Color
import com.example.myapplication3.data.House
import com.example.myapplication3.R

object HouseData {

    val houses = listOf(
        // Stark
        House(
            "House Stark",
            R.drawable.stark,   // senin dosyanın ismi stark.jpg
            listOf(Color.parseColor("#A8A8A8"), Color.WHITE)
        ),

        // Lannister
        House(
            "House Lannister",
            R.drawable.lannister,   // lannister.jpg
            listOf(Color.parseColor("#8B0000"), Color.parseColor("#FFD700"))
        ),

        // Targaryen
        House(
            "House Targaryen",
            R.drawable.targaryen,   // targar...jpg
            listOf(Color.BLACK, Color.parseColor("#B22222"))
        ),

        // Baratheon
        House(
            "House Baratheon",
            R.drawable.baratheon,   // baratheon_jpg → baratheon
            listOf(Color.parseColor("#FFEB3B"), Color.BLACK)
        ),

        // Greyjoy
        House(
            "House Greyjoy",
            R.drawable.greyjoy,   // greyjoy.jpg
            listOf(Color.BLACK, Color.parseColor("#DAA520"))
        ),

        // Martell
        House(
            "House Martell",
            R.drawable.martell,   // martell.jpg
            listOf(Color.parseColor("#FF8C00"), Color.parseColor("#FF4500"))
        ),

        // Mormont
        House(
            "House Mormont",
            R.drawable.mormont,   // mormont.jpg
            listOf(Color.parseColor("#14532D"), Color.parseColor("#15803D"))
        ),

        // Arryn
        House(
            "House Arryn",
            R.drawable.arryn,   // arryn.jpg
            listOf(
                Color.parseColor("#1E40AF"),
                Color.parseColor("#2563EB")
            )
        )

    )
}
