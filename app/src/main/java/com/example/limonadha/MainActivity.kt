package com.example.limonadha

import android.os.Bundle
import android.util.Log
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var lemon: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        };
        var lemonState: Lemon = Lemon();
        lemonState.initLemon();
        lemon = findViewById(R.id.lemon);
        lemon.setOnClickListener {
            lemonState.squeezeLemon()
            drawLemon(lemonState)
            if (lemonState.state == 2) {
                // toast the squeeze count
                Toast.makeText(this, lemonState.squezzeCount.toString(), Toast.LENGTH_SHORT).show()
            }
            Log.d("Lemon", "clicked");
        }
        drawLemon(lemonState)
    }

    fun drawLemon(lemonState: Lemon) {
        when(lemonState.state) {
            1 -> lemon.setImageResource(R.drawable.lemon_tree)
            2 -> lemon.setImageResource(R.drawable.lemon_squeeze)
            3 -> lemon.setImageResource(R.drawable.lemon_drink)
            4 -> lemon.setImageResource(R.drawable.lemon_restart)
        }
    }
}