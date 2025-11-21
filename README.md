# Sistema de Gestión de Tareas - Spring Boot

Este proyecto es un Trabajo Práctico para la asignatura de **Programación III**. Consiste en una aplicación de consola desarrollada con **Spring Boot** que gestiona una lista de tareas (To-Do List), demostrando el uso de inyección de dependencias, perfiles y configuración externa.

## 📝 Descripción del Proyecto

La aplicación permite:
- Listar tareas existentes.
- Agregar nuevas tareas con prioridad (ALTA, MEDIA, BAJA).
- Marcar tareas como completadas.
- Ver estadísticas de tareas (total, completadas, pendientes).
- Gestionar el comportamiento de la aplicación mediante perfiles (`dev` y `prod`).

## ⚙️ Tecnologías Utilizadas

- **Java 21**: Lenguaje de programación.
- **Spring Boot 3.x**: Framework para el desarrollo de la aplicación.
- **Gradle**: Gestor de dependencias y construcción.
- **Lombok**: Librería para reducir el código boilerplate (getters, setters, constructores).
- **Spring Boot DevTools**: Herramientas para el desarrollo.

## 🚀 Instrucciones para Clonar y Ejecutar

### Prerrequisitos
- Tener instalado JDK 21.
- Tener instalado Git.

### Pasos
1. **Clonar el repositorio**:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd tareas
   ```

2. **Ejecutar la aplicación**:
   
   En Windows:
   ```bash
   gradlew bootRun
   ```
   
   En Linux/Mac:
   ```bash
   ./gradlew bootRun
   ```

## 🔧 Cómo cambiar entre profiles (dev/prod)

El perfil activo se configura en el archivo `src/main/resources/application.properties`.

### Modo Desarrollo (DEV)
Para activar el modo desarrollo:
```properties
spring.profiles.active=dev
```
**Características**:
- Muestra mensajes de bienvenida detallados.
- Límite de tareas bajo (10).
- Muestra estadísticas.
- Logs en nivel DEBUG.

### Modo Producción (PROD)
Para activar el modo producción:
```properties
spring.profiles.active=prod
```
**Características**:
- Mensajes concisos.
- Límite de tareas alto (1000).
- NO muestra estadísticas.
- Logs en nivel ERROR.

## 📸 Capturas de Pantalla

*(Espacio reservado para las capturas de pantalla de la ejecución en modo DEV y PROD)*

## 💭 Conclusiones Personales

Este trabajo práctico me ha permitido consolidar los conocimientos sobre los fundamentos de Spring Boot. He aprendido a:
- Estructurar un proyecto profesionalmente separando responsabilidades (Model, Repository, Service).
- Utilizar la inyección de dependencias para desacoplar componentes.
- Configurar la aplicación mediante archivos `.properties`.
- Utilizar perfiles para adaptar el comportamiento de la aplicación a diferentes entornos sin cambiar el código fuente.
- Implementar `CommandLineRunner` para ejecutar lógica al inicio de la aplicación.

## 👤 Autor

**Nombre**: Juan Carlos
**Legajo**: [Tu Legajo]
