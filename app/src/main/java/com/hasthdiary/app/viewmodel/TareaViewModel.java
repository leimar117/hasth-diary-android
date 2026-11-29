package com.hasthdiary.app.viewmodel;

import com.hasthdiary.app.model.Tarea;
import com.hasthdiary.app.repository.FachadaRepositorio;
import java.util.List;

/** ViewModel desacoplado de la vista Android para gestión de rutinas. */
public class TareaViewModel {
    private final FachadaRepositorio repositorio;

    public TareaViewModel(FachadaRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Tarea registrar(String titulo, String categoria, Tarea.Prioridad prioridad) {
        return repositorio.agregarTarea(titulo, categoria, prioridad);
    }

    public boolean completar(int id) {
        return repositorio.completarTarea(id);
    }

    public List<Tarea> obtenerTodas() {
        return repositorio.listarTareas();
    }

    public double obtenerPorcentajeCumplimiento() {
        return repositorio.calcularCumplimientoPorcentaje();
    }
}
