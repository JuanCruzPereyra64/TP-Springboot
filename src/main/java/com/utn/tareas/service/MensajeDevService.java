package com.utn.tareas.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile("dev")
public class MensajeDevService implements MensajeService {
    @Override
    public void mostrarBienvenida() {
        System.out.println("==========================================");
        System.out.println("   MODO DESARROLLO - GESTIÓN DE TAREAS    ");
        System.out.println("==========================================");
        System.out.println("Bienvenido desarrollador. Logs detallados activos.");
    }

    @Override
    public void mostrarDespedida() {
        System.out.println("==========================================");
        System.out.println("   FIN DE SESIÓN DE DESARROLLO            ");
        System.out.println("==========================================");
    }
}
