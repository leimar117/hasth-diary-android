package com.hasthdiary.app.model;

/** Entidad de dominio Tarea de Hasth-Diary (compatible con Android MVVM). */
public class Tarea {
    public enum Prioridad { BAJA, MEDIA, ALTA }
    public enum Estado { PENDIENTE, COMPLETADA, REPROGRAMADA }

    private final int id;
    private final String titulo;
    private final String categoria;
    private final Prioridad prioridad;
    private Estado estado;

    public Tarea(int id, String titulo, String categoria, Prioridad prioridad) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("El titulo de la tarea es obligatorio");
        }
        this.id = id;
        this.titulo = titulo.trim();
        this.categoria = categoria == null ? "Estudio" : categoria;
        this.prioridad = prioridad == null ? Prioridad.MEDIA : prioridad;
        this.estado = Estado.PENDIENTE;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getCategoria() { return categoria; }
    public Prioridad getPrioridad() { return prioridad; }
    public Estado getEstado() { return estado; }
    public void marcarCompletada() { this.estado = Estado.COMPLETADA; }
    public void reprogramar() { this.estado = Estado.REPROGRAMADA; }
}
