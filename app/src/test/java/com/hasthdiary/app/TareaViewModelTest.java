package com.hasthdiary.app;

import com.hasthdiary.app.model.Tarea;
import com.hasthdiary.app.repository.FachadaRepositorio;
import com.hasthdiary.app.viewmodel.TareaViewModel;

/** Pruebas unitarias ejecutables con javac/java (sin dependencias externas). */
public class TareaViewModelTest {
    public static void main(String[] args) {
        TareaViewModel vm = new TareaViewModel(new FachadaRepositorio());
        Tarea t1 = vm.registrar("Estudiar Android MVVM", "Estudio", Tarea.Prioridad.ALTA);
        Tarea t2 = vm.registrar("Turno laboral", "Trabajo", Tarea.Prioridad.MEDIA);
        if (vm.obtenerTodas().size() != 2) throw new AssertionError("Deben existir 2 tareas");
        if (!vm.completar(t1.getId())) throw new AssertionError("No se completo tarea 1");
        if (vm.obtenerPorcentajeCumplimiento() != 50.0) throw new AssertionError("Cumplimiento esperado: 50.0%");
        boolean rechazoVacio = false;
        try {
            vm.registrar("   ", "Estudio", Tarea.Prioridad.BAJA);
        } catch (IllegalArgumentException ok) {
            rechazoVacio = true;
        }
        if (!rechazoVacio) throw new AssertionError("Debio rechazar titulo vacio");
        System.out.println("[OK] 4/4 pruebas unitarias Android MVVM aprobadas (Tarea, FachadaRepositorio, TareaViewModel)");
        System.out.println("     -> Tareas registradas: " + vm.obtenerTodas().size() + " | Completadas: 1 | Cumplimiento: " + vm.obtenerPorcentajeCumplimiento() + "%");
    }
}
