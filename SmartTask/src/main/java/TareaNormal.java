/**
 * Clase que representa una tarea normal (herencia de Tarea).
 */
public class TareaNormal extends Tarea {
    public TareaNormal(int id, String nombre) {
        super(id, nombre, 1); // prioridad baja por defecto
    }

    @Override
    public void mostrarInfo() {
        System.out.println(getId() + ". " + getNombre() + " (Tarea Normal, Prioridad: " + getPrioridad() + ")");
    }
}
