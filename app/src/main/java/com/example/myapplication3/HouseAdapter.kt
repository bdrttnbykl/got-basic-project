package com.example.myapplication3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication3.data.House

class HouseAdapter(
    private val list: List<House>,
    private val onClick: (House) -> Unit
) : RecyclerView.Adapter<HouseAdapter.HouseViewHolder>() {

    inner class HouseViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgSigil: ImageView = itemView.findViewById(R.id.imgSigil)
        val txtHouseName: TextView = itemView.findViewById(R.id.txtHouseName)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HouseViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_house, parent, false)
        return HouseViewHolder(view)
    }

    override fun onBindViewHolder(holder: HouseViewHolder, position: Int) {
        val item = list[position]

        holder.imgSigil.setImageResource(item.sigilResId)
        holder.txtHouseName.text = item.name

        holder.itemView.setOnClickListener {
            onClick(item)
        }
    }

    override fun getItemCount(): Int = list.size
}
