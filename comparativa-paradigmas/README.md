## UNIVERSIDAD DE LAS FUERZAS ARMADAS ESPE
## PRIMER PARCIAL ACTIVIDAD 2 

# Comparativa de Paradigmas de Programación

## Link del Repositorio del deber
## NOVILLO BETANCOURT SAMANTHA SOLEDAD PROGRAMACION AVAVNZADA NRC 30405
[https://github.com/SamanthaNovillo/Comparativa-Paradigmas](https://github.com/SamanthaNovillo/Comparativa-Paradigmas)

## Descripción del Proyecto
Este proyecto implementa el mismo algoritmo de procesamiento de inventario usando **dos paradigmas diferentes** dentro de Spring Boot 3.4+:

- El Paradigma Imperativo: Uso de bucles `for`, `if/else` y acumuladores manuales
- El Paradigma Funcional: Uso de **Streams API**, `filter`, `collect`, `reduce`

##  Algoritmo Implementado
Dado un conjunto de **10,000 registros de hardware**:
1. Filtrar equipos comprados en los últimos 5 años y estado `ACTIVO`
2. Agrupar por categoría (Laptop, PC, Servidor)
3. Calcular valor total y precio promedio por categoría
4. Retornar el equipo más caro de cada categoría



## Comparamos los paradigmas en las líneas del código

 Si el paradigma es que tiene 45 líneas la diferencia es base pero si es funcional entonces son 28 líneas pero es un 38% menos código
Analizando nos da un enfoque funcional significativamente el código boilerplate, elimina la necesidad de los bucles explícitos
 Igual modo se elimina acumuladores manuales y y variables el código es mas conciso y expresivo


La legibilidad es que si observamos al imperativo es fácil seguir paso a paso pero verboso pero con tantos detalles de implementación
Por otro lado la funcional es un código declarativo que expresa que hacer en lugar de como hacerlo
Con el análisis vamos que si el imperativo hace que cualquier programador con conocimientos básicos pueda entenderlo pero si requiere leer línea por línea para comprender la lógica
 Si es el funcional entonces una vez conoces el Streams API el código es mas intuitivo y autodocumentado las operaciones encadenadas muestran claramente el flujo de datos

## UN EJEMPLO DE COMPRACION ES:

## IMPERATIVO MAS LINEAS Y MENOS LEGIBLE

List<HardwareEntity> filtrados = new ArrayList<>();
for (HardwareEntity h : todos) {
if (h.getEstado().equals("ACTIVO") &&
h.getFechaCompra().isAfter(fechaLimite)) {
filtrados.add(h);
}
}

## FUNCIONAL - Más conciso, más legible
todos.stream()
.filter(h -> h.getEstado().equals("ACTIVO") &&
h.getFechaCompra().isAfter(fechaLimite))
.collect(Collectors.toList());