/**
 * Clase base que representa una tarea genérica en el programa SmartTask.
 */
public class Tarea implements Accionable {
    private int id;
    private String nombre;
    private int prioridad;
    private boolean completado;

    public Tarea(int id, String nombre, int prioridad) {
        this.id = id;
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completado = false;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public int getPrioridad() { return prioridad; }
    public boolean isCompletado() { return completado; }

    // Implementación de métodos de la interfaz
    @Override
    public void mostrarInfo() {
        System.out.println(id + ". " + nombre + " (Prioridad: " + prioridad + ", Completada: " + completado + ")");
    }

    @Override
    public void marcarComoCompletada() {
        this.completado = true;
        System.out.println("La tarea '" + nombre + "' fue marcada como completada.");
    }
}
