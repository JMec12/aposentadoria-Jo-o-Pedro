package com.example.aposentadoria

import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.aposentadoria.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val items = listOf("MASCULINO", "FEMININO")

        val adapter = ArrayAdapter(this, androidx.appcompat.R.layout.support_simple_spinner_dropdown_item, items)

        binding.spinnerSexo.adapter = adapter

        binding.buttonCalcular.setOnClickListener {
            val sexoSelecionado = binding.spinnerSexo.selectedItem as String
            var idade= binding.editTextIdade.text.toString().toLongOrNull()
            var resultado: Long
            if (idade != null){

                if (sexoSelecionado.trim()=="MASCULINO") {
                    resultado = 65 - idade
                }else{
                    resultado = 62 - idade
                }
                if (resultado > 1){
                    binding.textViewResultado.text="Faltam $resultado anos para você se aposentar."
                }
                if (resultado < 1){
                    binding.textViewResultado.text="Já pode se aposentar."
                }
            }
            else{
                binding.textViewResultado.text="Digite sua idade"
            }
        }
    }
}