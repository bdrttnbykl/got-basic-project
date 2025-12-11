package com.example.myapplication3

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CharacterAdapter(
    private var characterList: List<CharacterEntity>,
    private val onItemClick: (CharacterEntity) -> Unit
) : RecyclerView.Adapter<CharacterAdapter.CharacterViewHolder>() {

    inner class CharacterViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val img: ImageView = itemView.findViewById(R.id.characterImage)
        val name: TextView = itemView.findViewById(R.id.characterName)
        val desc: TextView = itemView.findViewById(R.id.characterDesc)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CharacterViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_character, parent, false)
        return CharacterViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: CharacterViewHolder,
        position: Int
    ) {
        val item = characterList[position]

        val context = holder.itemView.context
        val resId = context.resources.getIdentifier(
            item.image,
            "drawable",
            context.packageName
        )

        if (resId != 0) {
            holder.img.setImageResource(resId)
        } else {
            holder.img.setImageResource(R.drawable.ic_launcher_foreground)
        }

        holder.name.text = item.name
        holder.desc.text = item.description

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }
    }

    override fun getItemCount(): Int = characterList.size

    // 🔥 KRİTİK EKLEME
    fun updateList(newList: List<CharacterEntity>) {
        characterList = newList
        notifyDataSetChanged()
    }
}

