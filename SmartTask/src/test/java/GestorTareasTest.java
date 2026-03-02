import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase GestorTareas
 */
@DisplayName("Pruebas de la clase GestorTareas")
public class GestorTareasTest {
    
    private GestorTareas gestor;

    @BeforeEach
    public void setUp() {
        gestor = new GestorTareas();
    }

    @Test
    @DisplayName("Creación del gestor")
    public void testCreacionGestor() {
        assertNotNull(gestor);
    } // Verifica que el gestor se crea correctamente

    @Test
    @DisplayName("ObtenerProximoId incrementa correctamente")
    public void testObtenerProximoId() {
        int id1 = gestor.obtenerProximoId();
        int id2 = gestor.obtenerProximoId();
        int id3 = gestor.obtenerProximoId();
        
        assertEquals(1, id1);
        assertEquals(2, id2);
        assertEquals(3, id3);
    } // Verifica que el ID se incrementa correctamente

    @Test
    @DisplayName("Agregar una tarea")
    public void testAgregarTarea() {
        TareaNormal tarea1 = new TareaNormal(gestor.obtenerProximoId(), "Tarea 1");
        TareaUrgente tarea2 = new TareaUrgente(gestor.obtenerProximoId(), "Tarea 2");
        
        assertDoesNotThrow(() -> {
            gestor.agregarTarea(tarea1);
            gestor.agregarTarea(tarea2);
        });
    } // Verifica que se pueden agregar tareas sin que haya errores

    @Test
    @DisplayName("Marcar tarea como completada")
    public void testMarcarComoCompletada() {
        TareaNormal tarea = new TareaNormal(gestor.obtenerProximoId(), "Tarea completar");
        gestor.agregarTarea(tarea);
        
        assertFalse(tarea.isCompletado());
        gestor.marcarComoCompletada(1);
        assertTrue(tarea.isCompletado());
    } // Verifica que una tarea se marca como completada correctamente

    @Test
    @DisplayName("Marcar tarea inválida no causa error")
    public void testMarcarComoCompletadaInvalido() {
        assertDoesNotThrow(() -> {
            gestor.marcarComoCompletada(999);
        });
    } // Verifica que marcar una tarea con número inválido no lanza excepciones

    @Test
    @DisplayName("Eliminar una tarea")
    public void testEliminarTarea() {
        TareaNormal tarea1 = new TareaNormal(gestor.obtenerProximoId(), "Tarea 1");
        TareaNormal tarea2 = new TareaNormal(gestor.obtenerProximoId(), "Tarea 2");
        
        gestor.agregarTarea(tarea1);
        gestor.agregarTarea(tarea2);
        
        assertDoesNotThrow(() -> {
            gestor.eliminarTarea(1);
        });
    } // Verifica que se puede eliminar una tarea sin que haya errores

    @Test
    @DisplayName("Eliminar tarea con número inválido")
    public void testEliminarTareaInvalida() {
        assertDoesNotThrow(() -> {
            gestor.eliminarTarea(999);
        });
    } // Verifica que eliminar una tarea con número inválido no cause errores

    @Test
    @DisplayName("Listar tareas no lanza excepciones")
    public void testListarTareas() {
        TareaNormal tarea = new TareaNormal(gestor.obtenerProximoId(), "Listar");
        gestor.agregarTarea(tarea);
        
        assertDoesNotThrow(() -> {
            gestor.listarTareas();
        });
    } // Verifica que listar tareas no tenga errores, incluso con tareas agregadas

    @Test
    @DisplayName("Agregar múltiples tareas normales")
    public void testAgregarMultiplasTareasnormales() {
        for (int i = 0; i < 5; i++) {
            TareaNormal tarea = new TareaNormal(gestor.obtenerProximoId(), "Normal " + i);
            assertDoesNotThrow(() -> gestor.agregarTarea(tarea));
        }
    } // Verifica que se pueden agregar múltiples tareas normales sin errores

    @Test
    @DisplayName("Agregar múltiples tareas urgentes")
    public void testAgregarMultiplasTareasUrgentes() {
        for (int i = 0; i < 5; i++) {
            TareaUrgente tarea = new TareaUrgente(gestor.obtenerProximoId(), "Urgente " + i);
            assertDoesNotThrow(() -> gestor.agregarTarea(tarea));
        }
    } // Verifica que se pueden agregar múltiples tareas urgentes sin errores

    @Test
    @DisplayName("Mezcla de tareas normales y urgentes")
    public void testMezclasTareas() {
        for (int i = 0; i < 3; i++) {
            TareaNormal normal = new TareaNormal(gestor.obtenerProximoId(), "Normal " + i);
            TareaUrgente urgente = new TareaUrgente(gestor.obtenerProximoId(), "Urgente " + i);
            
            assertDoesNotThrow(() -> {
                gestor.agregarTarea(normal);
                gestor.agregarTarea(urgente);
            });
        }
    } // Verifica que se pueden agregar tareas normales y urgentes sin errores

    @Test
    @DisplayName("Marcar múltiples tareas como completadas")
    public void testMarcarMultiplesTareasCompletadas() {
        TareaNormal t1 = new TareaNormal(gestor.obtenerProximoId(), "T1");
        TareaNormal t2 = new TareaNormal(gestor.obtenerProximoId(), "T2");
        TareaNormal t3 = new TareaNormal(gestor.obtenerProximoId(), "T3");
        
        gestor.agregarTarea(t1);
        gestor.agregarTarea(t2);
        gestor.agregarTarea(t3);
        
        assertFalse(t1.isCompletado());
        assertFalse(t2.isCompletado());
        assertFalse(t3.isCompletado());
        
        gestor.marcarComoCompletada(1);
        gestor.marcarComoCompletada(2);
        
        assertTrue(t1.isCompletado());
        assertTrue(t2.isCompletado());
        assertFalse(t3.isCompletado());
    } // Verifica que se pueden marcar múltiples tareas como completadas correctamente

    @Test
    @DisplayName("Eliminar y agregar tareas")
    public void testEliminarYAgregarTareas() {
        TareaNormal t1 = new TareaNormal(gestor.obtenerProximoId(), "Para eliminar");
        TareaNormal t2 = new TareaNormal(gestor.obtenerProximoId(), "Permanente");
        
        gestor.agregarTarea(t1);
        gestor.agregarTarea(t2);
        
        gestor.eliminarTarea(1);
        
        TareaNormal t3 = new TareaNormal(gestor.obtenerProximoId(), "Nueva");
        assertDoesNotThrow(() -> gestor.agregarTarea(t3));
    } // Verifica que se puede eliminar una tarea y luego agregar otra sin problemas

    @Test
    @DisplayName("Marcar tarea en rango válido")
    public void testMarcarComoCompletadaRangoValido() {
        TareaNormal t1 = new TareaNormal(1, "T1");
        TareaNormal t2 = new TareaNormal(2, "T2");
        
        gestor.agregarTarea(t1);
        gestor.agregarTarea(t2);
        
        gestor.marcarComoCompletada(1);
        assertTrue(t1.isCompletado());
        
        gestor.marcarComoCompletada(2);
        assertTrue(t2.isCompletado());
    } // Verifica que se pueden marcar tareas como completadas usando números válidos

    @Test
    @DisplayName("Eliminar en posición válida")
    public void testEliminarEnPosicionValida() {
        TareaNormal t1 = new TareaNormal(1, "T1");
        TareaNormal t2 = new TareaNormal(2, "T2");
        TareaNormal t3 = new TareaNormal(3, "T3");
        
        gestor.agregarTarea(t1);
        gestor.agregarTarea(t2);
        gestor.agregarTarea(t3);
        
        assertDoesNotThrow(() -> gestor.eliminarTarea(2));
    } // Verifica que se puede eliminar una tarea en una posición válida sin errores

    @Test
    @DisplayName("Agregar tarea interfaz Accionable")
    public void testAgregarTareaAccionable() {
        Accionable tarea = new TareaNormal(1, "Test");
        assertDoesNotThrow(() -> gestor.agregarTarea(tarea));
    } // Verifica que se puede agregar una tarea usando la interfaz Accionable sin errores

    @Test
    @DisplayName("Listar varias tareas")
    public void testListarVariasTareas() {
        TareaNormal t1 = new TareaNormal(1, "A");
        TareaUrgente t2 = new TareaUrgente(2, "B");
        TareaNormal t3 = new TareaNormal(3, "C");
        
        gestor.agregarTarea(t1);
        gestor.agregarTarea(t2);
        gestor.agregarTarea(t3);
        
        assertDoesNotThrow(() -> gestor.listarTareas());
    } // Verifica que se pueden listar varias tareas sin errores, incluso con diferentes tipos de tareas
}
 