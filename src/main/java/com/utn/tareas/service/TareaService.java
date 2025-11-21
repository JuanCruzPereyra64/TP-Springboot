package com.utn.tareas.service;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import com.utn.tareas.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    @Value("${app.nombre}")
    private String nombreApp;

    @Value("${app.max-tareas}")
    private int maxTareas;

    @Value("${app.mostrar-estadisticas}")
    private boolean mostrarEstadisticas;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public void agregarTarea(String descripcion, Prioridad prioridad) {
        if (tareaRepository.contar() >= maxTareas) {
            System.out.println("ERROR: No se pueden agregar más tareas. Límite alcanzado: " + maxTareas);
            return;
        }
        Tarea nuevaTarea = new Tarea(descripcion, prioridad);
        tareaRepository.guardar(nuevaTarea);
        System.out.println("Tarea agregada: " + descripcion);
    }

    public List<Tarea> listarTodas() {
        return tareaRepository.obtenerTodas();
    }

    public List<Tarea> listarPendientes() {
        return tareaRepository.obtenerTodas().stream()
                .filter(t -> !t.isCompletada())
                .collect(Collectors.toList());
    }

    public List<Tarea> listarCompletadas() {
        return tareaRepository.obtenerTodas().stream()
                .filter(Tarea::isCompletada)
                .collect(Collectors.toList());
    }

    public void marcarComoCompletada(Long id) {
        tareaRepository.buscarPorId(id).ifPresentOrElse(
                t -> {
                    t.setCompletada(true);
                    System.out.println("Tarea " + id + " marcada como completada.");
                },
                () -> System.out.println("Tarea no encontrada con ID: " + id));
    }

    public String obtenerEstadisticas() {
        if (!mostrarEstadisticas) {
            return "Estadísticas deshabilitadas por configuración.";
        }
        List<Tarea> todas = tareaRepository.obtenerTodas();
        long total = todas.size();
        long completadas = todas.stream().filter(Tarea::isCompletada).count();
        long pendientes = total - completadas;

        return String.format("""
                --- ESTADÍSTICAS ---
                Total: %d
                Completadas: %d
                Pendientes: %d
                --------------------
                """, total, completadas, pendientes);
    }

    public void imprimirConfiguracion() {
        System.out.println("Configuración Actual:");
        System.out.println("App: " + nombreApp);
        System.out.println("Máx Tareas: " + maxTareas);
        System.out.println("Mostrar Estadísticas: " + mostrarEstadisticas);
    }
}
