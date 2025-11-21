package com.utn.tareas.repository;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class TareaRepository {
    private final List<Tarea> tareas = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public TareaRepository() {
        // Inicializar con datos de ejemplo
        guardar(new Tarea("Estudiar Spring Boot", Prioridad.ALTA));
        guardar(new Tarea("Hacer ejercicio", Prioridad.MEDIA));
        guardar(new Tarea("Leer un libro", Prioridad.BAJA));
        guardar(new Tarea("Comprar víveres", Prioridad.MEDIA));
    }

    public Tarea guardar(Tarea tarea) {
        if (tarea.getId() == null) {
            tarea.setId(idGenerator.getAndIncrement());
            tareas.add(tarea);
        } else {
            // Si ya tiene ID, verificamos si existe para actualizar o agregar si no está
            // (aunque en memoria es por referencia)
            buscarPorId(tarea.getId()).ifPresentOrElse(
                    existing -> {
                        // Ya existe, no hacemos nada porque es referencia en memoria,
                        // pero si fuera persistencia real aquí haríamos update.
                        // Para evitar duplicados si se pasa un objeto nuevo con ID existente:
                        int index = tareas.indexOf(existing);
                        tareas.set(index, tarea);
                    },
                    () -> tareas.add(tarea) // Si tiene ID pero no está en la lista
            );
        }
        return tarea;
    }

    public long contar() {
        return tareas.size();
    }

    public List<Tarea> obtenerTodas() {
        return new ArrayList<>(tareas);
    }

    public Optional<Tarea> buscarPorId(Long id) {
        return tareas.stream()
                .filter(t -> t.getId().equals(id))
                .findFirst();
    }

    public boolean eliminarPorId(Long id) {
        return tareas.removeIf(t -> t.getId().equals(id));
    }
}
