package com.hasthdiary.app.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.hasthdiary.app.R
import com.hasthdiary.app.model.Tarea
import com.hasthdiary.app.repository.FachadaRepositorio
import com.hasthdiary.app.viewmodel.TareaViewModel

class MainActivity : AppCompatActivity() {
    private val viewModel = TareaViewModel(FachadaRepositorio())

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        viewModel.registrar("Entregar módulos móviles GA8", "Estudio", Tarea.Prioridad.ALTA)
        findViewById<TextView>(R.id.tvResumen).text =
            "Tareas activas: ${viewModel.obtenerTodas().size} · Cumplimiento: ${viewModel.obtenerPorcentajeCumplimiento()}%"
    }
}
