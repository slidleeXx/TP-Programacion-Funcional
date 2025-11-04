# TP-Programacion-Funcional
Trabajo Practico Integrador uso de Streams + Funciones Lambda Java 
Este proyecto muestra el uso práctico de Streams, Expresiones Lambda y Collectors en Java 8+, aplicados a diferentes dominios (alumnos, productos, libros y empleados).
Cada ejercicio ejemplifica operaciones comunes como filtrado, mapeo, ordenamiento, agrupamiento, reducción y promedios.

 
Cómo ejecutar el proyecto
Requisitos previos

Java JDK 8 o superior (se recomienda JDK 17 o más).
Un entorno de desarrollo (IntelliJ IDEA, VS Code, Eclipse, etc.) o terminal con javac y java.

Estructura de proyecto:
src/
├── entidades/
│   ├── Alumno.java
│   ├── Empleado.java
│   ├── Libro.java
|   ├── Persona.java
│   └── Producto.java
└── Main.java

Pasos para ejecutar
- Importar proyecto
- Compilar Clases
- Ejecutar Main Class
Descripción de los ejercicios

Ejercicio 1 – Alumnos

Modela una lista de alumnos y aplica operaciones con Streams:

Filtrar y transformar: muestra los nombres de los alumnos aprobados (nota ≥ 7) en mayúsculas y ordenados alfabéticamente.

Reducción: calcula el promedio general de notas.

Agrupamiento: agrupa alumnos por curso usando Collectors.groupingBy().

Ordenamiento y límite: obtiene los 3 mejores promedios con sorted() + limit().

- Conceptos usados: filter, map, sorted, collect, averagingDouble, groupingBy, limit.


Ejercicio 2 – Productos

Trabaja con productos, categorías, precios y stock:

Lista los productos con precio mayor a 100, ordenados de forma descendente.

Agrupa productos por categoría y calcula el stock total por grupo.

Usa Collectors.joining(";") para crear una cadena con nombre y precio de todos los productos.

Calcula el precio promedio general y el promedio por categoría.

- Conceptos usados: filter, sorted, groupingBy, summingInt, joining, averagingDouble.

Ejercicio 3 – Libros

Demuestra agrupamientos, conteos y comparaciones:

Muestra títulos de libros con más de 300 páginas, ordenados alfabéticamente.

Calcula el promedio de páginas de todos los libros.

Agrupa por autor y cuenta cuántos libros tiene cada uno usando Collectors.counting().

Obtiene el libro más caro con max(Comparator.comparingDouble(...)).

- Conceptos usados: filter, map, sorted, groupingBy, counting, max.

Ejercicio 4 – Empleados

Aplica filtrado, promedio y agrupamiento en datos de empleados:

Lista los empleados con salario > 2000, ordenados de mayor a menor.

Calcula el salario promedio general con averagingDouble().

Agrupa empleados por departamento, sumando sus salarios con summingDouble().

Obtiene los 2 empleados más jóvenes usando sorted() + limit().

- Conceptos usados: filter, sorted, groupingBy, summingDouble, averagingDouble, limit, map.
  
