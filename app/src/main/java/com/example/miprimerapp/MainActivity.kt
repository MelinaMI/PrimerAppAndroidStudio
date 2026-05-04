package com.example.miprimerapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.addTextChangedListener
import com.example.miprimerapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.inputMonto.addTextChangedListener {
            binding.totalInputLayout.error = null
        }

        binding.inputCantidad.addTextChangedListener {
            binding.cantidadInputLayout.error = null
        }

        binding.btnCalcular.setOnClickListener {
            val montoText = binding.inputMonto.text.toString()
            val cantPersonasText = binding.inputCantidad.text.toString()

            if (montoText.isBlank()) {
                binding.totalInputLayout.error = "Ingresá el monto"
                return@setOnClickListener
            } else {
                binding.totalInputLayout.error = null
            }
            if (cantPersonasText.isBlank()) {
                binding.cantidadInputLayout.error = "Ingresá la cantidad de personas"
                return@setOnClickListener
            } else {
                binding.totalInputLayout.error = null
            }

            val monto = montoText.toDouble()
            val cantidad = cantPersonasText.toInt()

            if (monto == null) {
                binding.totalInputLayout.error = "Monto inválido"
                return@setOnClickListener
            }

            if (cantidad == null || cantidad <= 0) {
                binding.cantidadInputLayout.error = "Debe ser mayor a 0"
                return@setOnClickListener
            }

            val intent = Intent(this, DetalleActivity::class.java)
            intent.putExtra("MONTO", monto)
            intent.putExtra("CANTIDAD", cantidad)
            startActivity(intent)
        }
    }
}

