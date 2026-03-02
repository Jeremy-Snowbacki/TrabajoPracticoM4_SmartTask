import java.util.Scanner;

/**
 * Clase principal del programa SmartTask, que proporciona una interfaz de usuario para gestionar tareas.
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorTareas gestor = new GestorTareas();
        int opcion;

        do {
            System.out.println("\n== MENÚ SMARTTASK ==");
            System.out.println("1. Agregar tarea normal");
            System.out.println("2. Agregar tarea urgente");
            System.out.println("3. Listar tareas");
            System.out.println("4. Marcar tarea como completada");
            System.out.println("5. Eliminar tarea");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese nombre de la tarea: ");
                    String nombreNormal = sc.nextLine();
                    gestor.agregarTarea(new TareaNormal(gestor.obtenerProximoId(), nombreNormal));
                    break;

                case 2:
                    System.out.print("Ingrese nombre de la tarea: ");
                    String nombreUrgente = sc.nextLine();
                    gestor.agregarTarea(new TareaUrgente(gestor.obtenerProximoId(), nombreUrgente));
                    break;

                case 3:
                    gestor.listarTareas();
                    break;

                case 4:
                    System.out.print("Ingrese el número de la tarea a marcar como completada: ");
                    int numComp = sc.nextInt();
                    gestor.marcarComoCompletada(numComp);
                    break;

                case 5:
                    System.out.print("Ingrese el número de la tarea a eliminar: ");
                    int numElim = sc.nextInt();
                    gestor.eliminarTarea(numElim);
                    break;

                case 6:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 6);

        sc.close();
    }
}
