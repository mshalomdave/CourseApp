package com.example.courseapp

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MainActivity : AppCompatActivity() {
    private var counter=0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val counterText: TextView =findViewById(R.id.counterText)
        val incrementButton: Button = findViewById(R.id.incrementButton)
        val decrementButton: Button = findViewById(R.id.decrementButton)
        val resetButton: Button =findViewById(R.id.resetButton)
        val mainLayout: LinearLayout =findViewById(R.id.main)

        incrementButton.setOnClickListener {
            counter++
            counterText.text=counter.toString()
            blinkRandomColor(mainLayout)
        }

        decrementButton.setOnClickListener {
            if(counter>0) {
                counter--
                counterText.text = counter.toString()
                blinkRandomColor(mainLayout)
            }
        }
        resetButton.setOnClickListener {
            counter=0
            counterText.text=counter.toString()
            blinkRandomColor(mainLayout)
            Toast.makeText(this,"Counter Reset!",Toast.LENGTH_SHORT).show()
        }
    }

    private fun blinkRandomColor(layout: LinearLayout){
        val randomColor= Color.rgb(
            Random.nextInt(256),
            Random.nextInt(256),
            Random.nextInt(256))

        layout.setBackgroundColor(randomColor)
        Handler(Looper.getMainLooper()).postDelayed({
            layout.setBackgroundColor(Color.parseColor("#DDA2A2"))
        },500)

    }
}