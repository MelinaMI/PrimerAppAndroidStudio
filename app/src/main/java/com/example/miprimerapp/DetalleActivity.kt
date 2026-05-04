package com.example.miprimerapp
import java.text.NumberFormat
import java.util.Locale
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.miprimerapp.databinding.ActivityDetalleBinding
import java.text.NumberFormat.getCurrencyInstance

class DetalleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetalleBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val monto = intent.getDoubleExtra("MONTO", 0.0)
        val cantidad = intent.getIntExtra("CANTIDAD", 1)

        val resultado = monto / cantidad

        val formato = getCurrencyInstance(Locale("es", "AR"))
        formato.minimumFractionDigits = 2
        formato.maximumFractionDigits = 2

        val resultadoFormateado = formato.format(resultado)

        binding.textResultado.text = "$resultadoFormateado"
        binding.textDetalle.text = "Total: ${formato.format(monto)} dividido entre $cantidad personas"

        binding.btnVolver.setOnClickListener {
            finish()
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}