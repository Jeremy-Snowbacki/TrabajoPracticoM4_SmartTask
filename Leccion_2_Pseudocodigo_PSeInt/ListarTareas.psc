Proceso ListarTareas
    Dimension tareas[100]
    Definir contador Como Entero
    contador <- 2
    tareas[1] <- "Estudiar Java"
    tareas[2] <- "Hacer ejercicio"
	
    Escribir "LISTA DE TAREAS"
    Para i <- 1 Hasta contador Con Paso 1
        Escribir i, ". ", tareas[i]
    FinPara
FinProceso
