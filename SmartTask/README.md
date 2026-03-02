# SmartTask - Gestor de Tareas Personales

## Descripción

**SmartTask** es una aplicación de consola desarrollada en **Java** como proyecto final del **Módulo 4: Fundamentos de Programación en Java**. La aplicación permite gestionar tareas personales de manera sencilla y eficiente.

## Características Principales

- ✅ **Agregar tareas**: Crear nuevas tareas con dos niveles de prioridad
  - Tareas normales (prioridad baja)
  - Tareas urgentes (prioridad alta)
- 📋 **Listar tareas**: Visualizar todas las tareas registradas
- ✔️ **Marcar como completada**: Indicar cuándo una tarea ha sido finalizada
- 🗑️ **Eliminar tareas**: Remover tareas de la lista
- 🎯 **Sistema de prioridades**: Las tareas pueden tener diferentes niveles de importancia

## Estructura del Proyecto

### Clases Principales

| Clase | Descripción |
|-------|-------------|
| `Main.java` | Punto de entrada de la aplicación con menú interactivo |
| `GestorTareas.java` | Gestiona la colección de tareas (agregar, eliminar, listar) |
| `Tarea.java` | Clase base que representa una tarea genérica |
| `TareaNormal.java` | Clase que hereda de Tarea para tareas de baja prioridad |
| `TareaUrgente.java` | Clase que hereda de Tarea para tareas de alta prioridad |
| `Accionable.java` | Interfaz que define operaciones comunes para las tareas |

## Menú de la Aplicación

```
== MENÚ SMARTTASK ==
1. Agregar tarea normal
2. Agregar tarea urgente
3. Listar tareas
4. Marcar tarea como completada
5. Eliminar tarea
6. Salir
```

## Requisitos

- Java 8 o superior
- Maven (para compilar y ejecutar)

## Cómo Compilar y Ejecutar

### Con Maven

```bash
# Compilar el proyecto
mvn clean compile

# Ejecutar la aplicación
mvn exec:java -Dexec.mainClass="Main"
```

### Directamente con Java

```bash
# Compilar
javac -d bin\main\java src\main\java\*.java

# Ejecutar
java -cp bin\main\java Main
```

## Conceptos de Programación Utilizados

- **Herencia**: Las clases `TareaNormal` y `TareaUrgente` heredan de `Tarea`
- **Interfaces**: Implementación de la interfaz `Accionable` para definir contrato común
- **Polimorfismo**: Uso de métodos sobrecargados y overriding
- **Arreglos**: Gestión de múltiples tareas en un arreglo
- **Menú interactivo**: Uso de `Scanner` para entrada del usuario

## Ejemplo de Uso

```
== MENÚ SMARTTASK ==
1. Agregar tarea normal
2. Agregar tarea urgente
...
Seleccione una opción: 1
Ingrese nombre de la tarea: Hacer la compra
Tarea agregada correctamente.

Seleccione una opción: 2
Ingrese nombre de la tarea: Reunión importante
Tarea agregada correctamente.

Seleccione una opción: 3
== LISTA DE TAREAS ==
1. Hacer la compra (Tarea Normal, Prioridad: 1)
2. Reunión importante (Tarea Urgente, Prioridad: 3)
```

## Autor
Jeremy Angulo Pinoleo

Proyecto Final - Módulo 4: Fundamentos de Programación en Java

Este Archivo fue generado con la IA de Copilot
