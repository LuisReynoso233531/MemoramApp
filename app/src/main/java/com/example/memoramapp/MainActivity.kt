package com.example.memoramapp

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.memoramapp.data.adapter.CardAdapter
import com.example.memoramapp.viewModel.GameViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var movesText: TextView
    private lateinit var timerText: TextView
    private lateinit var resetButton: Button

    private lateinit var adapter: CardAdapter
    private val viewModel: GameViewModel by viewModels()

    private var startTime = 0L
    private val handler = Handler(Looper.getMainLooper())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        initComponent()
        initUI()
        initListener()

    }
    private fun initComponent(){
        recyclerView = findViewById(R.id.recyclerView)
        movesText = findViewById(R.id.movesText)
        timerText = findViewById(R.id.timerText)
        resetButton = findViewById(R.id.resetButton)
    }

    private fun initUI(){
        adapter = CardAdapter(emptyList()) { index -> viewModel.onCardClicked(index) }
        recyclerView.layoutManager = GridLayoutManager(this, 4)
        recyclerView.adapter = adapter
    }

    private fun initListener(){
        viewModel.cards.observe(this) { adapter.updateCards(it) }
        viewModel.moves.observe(this) { movesText.text = "Movimientos: $it" }
        viewModel.gameIsFinished.observe(this) {
            if (it) {
                Toast.makeText(this, "¡Ganaste! Bv", Toast.LENGTH_LONG).show()
                handler.removeCallbacks(timerRunnable)
            }
        }
        resetButton.setOnClickListener {
            viewModel.resetGame()
            startTime = System.currentTimeMillis()
            handler.removeCallbacks(timerRunnable)
            handler.post(timerRunnable)
        }


        resetButton.performClick()
    }
    private val timerRunnable = object : Runnable {
        override fun run() {
            val elapsed = (System.currentTimeMillis() - startTime) / 1000
            timerText.text = "Tiempo: $elapsed s"
            handler.postDelayed(this, 1000)
        }
    }

}


