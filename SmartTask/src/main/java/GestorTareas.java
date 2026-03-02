/**
 * Gestor de Tareas - Clase que maneja la lógica de gestión de tareas, incluyendo agregar, listar, marcar como completada y eliminar tareas.
 */
public class GestorTareas {
    private Accionable[] tareas;
    private int contador;
    private int contadorId;

    public GestorTareas() {
        tareas = new Accionable[100];
        contador = 0;
        contadorId = 0;
    }

    public int obtenerProximoId() {
        return ++contadorId;
    }

    public void agregarTarea(Accionable tarea) {
        contador++;
        tareas[contador] = tarea;
        System.out.println("Tarea agregada correctamente.");
    }

    public void listarTareas() {
        System.out.println("== LISTA DE TAREAS ==");
        for (int i = 1; i <= contador; i++) {
            tareas[i].mostrarInfo();
        }
    }

    public void marcarComoCompletada(int num) {
        if (num >= 1 && num <= contador) {
            tareas[num].marcarComoCompletada();
        } else {
            System.out.println("Número inválido.");
        }
    }

    public void eliminarTarea(int num) {
        if (num >= 1 && num <= contador) {
            for (int i = num; i < contador; i++) {
                tareas[i] = tareas[i + 1];
            }
            contador--;
            System.out.println("Tarea eliminada correctamente.");
        } else {
            System.out.println("Número inválido.");
        }
    }

    public int getContador() {
        return contador;
    }

    public Accionable getTarea(int num) {
        if (num >= 1 && num <= contador) {
            return tareas[num];
        }
        return null;
    }
}
