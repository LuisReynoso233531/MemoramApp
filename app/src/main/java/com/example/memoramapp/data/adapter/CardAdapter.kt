package com.example.memoramapp.data.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.memoramapp.R
import com.example.memoramapp.data.Card
import com.example.memoramapp.data.viewHolder.CardViewHolder

class CardAdapter(
    private var cards: List<Card>,
    private val onCardClick: (Int) -> Unit
) : RecyclerView.Adapter<CardViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cards, parent, false)
        return CardViewHolder(view)
    }

    override fun onBindViewHolder(holder: CardViewHolder, position: Int) {
        val card = cards[position]
        holder.cardText.text = if (card.isUp || card.isMatched){
            card.emoji
        } else {
            "???"
        }

        holder.cardText.setOnClickListener {
            onCardClick(position)
        }
    }

    override fun getItemCount():Int{
        return cards.size
    }

    fun updateCards(newCards: List<Card>) {
        cards = newCards
        notifyDataSetChanged()
    }
}







