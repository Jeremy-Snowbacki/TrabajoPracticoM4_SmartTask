Proceso EliminarTarea
    Dimension tareas[100]
    Definir contador, num, i Como Entero
    contador <- 2
    tareas[1] <- "Estudiar Java"
    tareas[2] <- "Hacer ejercicio"
	
    Escribir "Ingrese el número de la tarea a eliminar:"
    Leer num
	
    Si num >= 1 Y num <= contador Entonces
        Para i <- num Hasta contador-1 Con Paso 1
            tareas[i] <- tareas[i+1]
        FinPara
        contador <- contador - 1
        Escribir "Tarea eliminada correctamente."
    SiNo
        Escribir "Número inválido."
    FinSi
FinProceso
