package com.example.selfamorning

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.selfamorning.data.Quote
import kotlin.random.Random

class MainActivity : AppCompatActivity() {

    private lateinit var tvQuote: TextView
    private lateinit var tvAuthor: TextView
    private lateinit var btnNewQuote: Button

    private val quotes = listOf(
        Quote("Be yourself", "Oscar Widle"),
        Quote("Stay hungry, stay foolish", "Steve Jobs"),
        Quote("Simplicity is key", "Leonardo de Vince"),
        Quote("Stay hopeful, stay alive", "Adnan")

    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }

        tvQuote = findViewById(R.id.tvQuote)
        tvAuthor = findViewById(R.id.tvAuthor)
        btnNewQuote = findViewById(R.id.btnNewQuote)

        btnNewQuote.setOnClickListener {

            val randomQuote = quotes[Random.nextInt(quotes.size)]

            tvQuote.text = "\"${randomQuote.text}\""
            tvAuthor.text = "-- ${randomQuote.author}"

        }

    }
}