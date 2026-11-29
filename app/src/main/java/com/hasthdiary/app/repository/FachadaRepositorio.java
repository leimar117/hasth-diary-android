package com.hasthdiary.app.repository;

import com.hasthdiary.app.model.Tarea;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Fachada de persistencia local/nube (patrón Facade + Repository). */
public class FachadaRepositorio {
    private final List<Tarea> tareas = new ArrayList<>();
    private int secuencia = 1;

    public Tarea agregarTarea(String titulo, String categoria, Tarea.Prioridad prioridad) {
        Tarea nueva = new Tarea(secuencia++, titulo, categoria, prioridad);
        tareas.add(nueva);
        return nueva;
    }

    public List<Tarea> listarTareas() {
        return Collections.unmodifiableList(tareas);
    }

    public boolean completarTarea(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) {
                t.marcarCompletada();
                return true;
            }
        }
        return false;
    }

    public double calcularCumplimientoPorcentaje() {
        if (tareas.isEmpty()) return 0.0;
        long comp = tareas.stream().filter(t -> t.getEstado() == Tarea.Estado.COMPLETADA).count();
        return Math.round((comp * 10000.0) / tareas.size()) / 100.0;
    }
}
