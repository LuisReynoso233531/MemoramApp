package com.example.memoramapp.viewModel

import android.os.Handler
import android.os.Looper
import androidx.core.os.postDelayed
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.memoramapp.data.Card


class GameViewModel: ViewModel() {
    private val emojis = listOf("\uD83E\uDD73","\uD83D\uDC7E","\uD83E\uDD71","\uD83D\uDC27","\uD83C\uDF57","\uD83D\uDDA5\uFE0F")
    private var indexCarSelected: Int?=null
    private val cardList = MutableLiveData<List<Card>>()
    val cards: LiveData<List<Card>>get() = cardList
    private val movesCount = MutableLiveData(0)
    val moves: LiveData<Int>get()= movesCount
    private val pointsEarned = MutableLiveData(0)
    val points: LiveData<Int>get()=pointsEarned
    private val finishGame = MutableLiveData(false)
    val gameIsFinished: LiveData<Boolean>get()=finishGame

    init {
        resetGame()
    }
    fun resetGame() {
        val shuffled = (emojis + emojis).shuffled().mapIndexed { index, emoji ->
            Card(id = index, emoji = emoji)
        }
        cardList.value = shuffled
        movesCount.value = 0
        pointsEarned.value = 0
        finishGame.value = false
        indexCarSelected = null
    }

    fun onCardClicked(index: Int) {
        val currentCards = cardList.value ?: return
        val card = currentCards[index]

        if (card.isUp || card.isMatched) return

        val updatedCards = currentCards.toMutableList()
        updatedCards[index] = card.copy(isUp = true)

        if (indexCarSelected != null) {
            val firstIndex = indexCarSelected!!
            movesCount.value = movesCount.value?.plus(1)
            val firstCard = updatedCards[firstIndex]

            if (firstCard.emoji == card.emoji) {
                updatedCards[firstIndex] = firstCard.copy(isMatched = true)
                updatedCards[index] = card.copy(isMatched = true)
                pointsEarned.value = pointsEarned.value?.plus(1)

                if (pointsEarned.value == emojis.size) {
                    finishGame.value = true
                }
            } else {
                Handler(Looper.getMainLooper()).postDelayed({
                    updatedCards[firstIndex] = updatedCards[firstIndex].copy(isUp = false)
                    updatedCards[index] = updatedCards[index].copy(isUp = false)
                    cardList.value = updatedCards
                }, 800)
            }
            indexCarSelected = null
        } else {
            indexCarSelected = index
        }

        cardList.value = updatedCards
    }

}


