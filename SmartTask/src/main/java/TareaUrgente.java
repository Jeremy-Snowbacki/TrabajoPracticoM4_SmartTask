/**
 * Clase que representa una tarea urgente (herencia de Tarea).
 */
public class TareaUrgente extends Tarea {
    public TareaUrgente(int id, String nombre) {
        super(id, nombre, 3); // prioridad alta por defecto
    }

    @Override
    public void mostrarInfo() {
        System.out.println(getId() + ". " + getNombre() + " (Tarea Urgente, Prioridad: " + getPrioridad() + ")");
    }
}
