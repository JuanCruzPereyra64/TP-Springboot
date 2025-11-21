package com.utn.tareas;

import com.utn.tareas.model.Prioridad;
import com.utn.tareas.service.MensajeService;
import com.utn.tareas.service.TareaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TareasApplication implements CommandLineRunner {

    private final TareaService tareaService;
    private final MensajeService mensajeService;

    public TareasApplication(TareaService tareaService, MensajeService mensajeService) {
        this.tareaService = tareaService;
        this.mensajeService = mensajeService;
    }

    public static void main(String[] args) {
        SpringApplication.run(TareasApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // 1. Mostrar mensaje de bienvenida
        mensajeService.mostrarBienvenida();

        // 2. Mostrar la configuración actual
        tareaService.imprimirConfiguracion();

        System.out.println("\n--- 3. LISTAR TAREAS INICIALES ---");
        tareaService.listarTodas().forEach(System.out::println);

        System.out.println("\n--- 4. AGREGAR NUEVA TAREA ---");
        tareaService.agregarTarea("Preparar presentación final", Prioridad.ALTA);

        System.out.println("\n--- 5. LISTAR TAREAS PENDIENTES ---");
        tareaService.listarPendientes().forEach(System.out::println);

        System.out.println("\n--- 6. MARCAR TAREA COMO COMPLETADA ---");
        // Marcamos la tarea con ID 1 (generada en el constructor del repo)
        tareaService.marcarComoCompletada(1L);

        System.out.println("\n--- 7. MOSTRAR ESTADÍSTICAS ---");
        System.out.println(tareaService.obtenerEstadisticas());

        System.out.println("\n--- 8. LISTAR TAREAS COMPLETADAS ---");
        tareaService.listarCompletadas().forEach(System.out::println);

        // 9. Mostrar mensaje de despedida
        mensajeService.mostrarDespedida();
    }
}
