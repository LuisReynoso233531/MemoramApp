package com.example.memoramapp.data.viewHolder

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.memoramapp.R
import com.example.memoramapp.data.Card

class CardViewHolder(view: View): RecyclerView.ViewHolder(view) {

    val cardText: TextView = itemView.findViewById(R.id.cardText)

    private fun render(card: Card){
        cardText.text = card.emoji
    }

}