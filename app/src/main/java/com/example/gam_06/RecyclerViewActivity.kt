package com.example.gam_06

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.gam_06.R

class RecyclerViewActivity : AppCompatActivity() {

    private lateinit var adaptador: AC
    private val hacer = mutableListOf<DC>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recycler_view)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnA: Button = findViewById(R.id.rvAgregar)
        val et: EditText = findViewById(R.id.rvET)

        val rv: RecyclerView = findViewById(R.id.rv)
        rv.layoutManager = LinearLayoutManager(this)
        adaptador = AC(this, hacer)
        rv.adapter = adaptador

        btnA.setOnClickListener {
            val texto = et.text.toString()
            if (texto.isNotEmpty()) {
                hacer.add(DC(texto))
                adaptador.notifyItemInserted(hacer.size - 1)
                rv.scrollToPosition(hacer.size - 1)
                et.text.clear()
            } else {
                Toast.makeText(this, "La tarea no fue agregada", Toast.LENGTH_SHORT).show()
            }
        }

    }
}