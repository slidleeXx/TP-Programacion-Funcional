import entidades.*;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.*;
import static java.util.stream.Collectors.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        System.out.println("\n Ejercicio Practico1 -> ALUMNOS ");
            List<Alumno> alumnos = Arrays.asList(
                    new Alumno("Ana", 20, 8.5, "Sistemas Operativos"),
                    new Alumno("Luis", 22, 6.0, "Comunicacion de Datos"),
                    new Alumno("Marta", 19, 9.0, "Desarrollo de Software"),
                    new Alumno("Juan", 21, 7.5, "Base de Datos"),
                    new Alumno("Pedro", 20, 5.5, "Paradigmas de Programacion"),
                    new Alumno("Sofia", 23, 10.0, "Base de Datos Avanzada")
            );

            //  Nombres aprobados (nota >= 7) en mayúsculas y ordenados
            List<String> aprobados = alumnos.stream()
                    .filter(a -> a.getNota() >= 7)
                    .map(a -> a.getNombre().toUpperCase())
                    .sorted() // ascendente a-z
                    .collect(toList());
            System.out.println("\n Aprobados: " + aprobados);

            // Promedio general de notas
            double promedioGeneral = alumnos.stream().collect(averagingDouble(Alumno::getNota));;
            System.out.println("\nPromedio general: " + promedioGeneral);

            // Agrupar por curso
            System.out.println("\n Alumnos por Curso : \s");
            Map<String, List<Alumno>> porCurso = alumnos.stream()
                    .collect(groupingBy(Alumno::getCurso));
            porCurso.forEach((curso, lista) -> System.out.println(curso + " lista Alumnos -> " + lista));

            // 3 mejores promedios
            List<Alumno> top3 = alumnos.stream()
                    .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                    .limit(3)
                    .collect(toList());
            System.out.println("\n Top 3 alumnos con mejores notas: " + top3);


        System.out.println("\n Ejercicio Practico2 -> Productos");

            List<Producto> productos = Arrays.asList(
                    new Producto("Monitor", "Electronica", 250, 15),
                    new Producto("Mouse", "Electrónica", 40, 100),
                    new Producto("Silla", "Muebles", 180, 20),
                    new Producto("Mesa", "Muebles", 220, 10),
                    new Producto("Lámpara", "Decoracion", 75, 30),
                    new Producto("Lámpara Minecraft", "Decoración", 115, 30)
            );

            // Precio > 100, ordenados descendentemente
            List<Producto> caros = productos.stream()
                    .filter(p -> p.getPrecio() > 100)
                    .sorted(Comparator.comparingDouble(Producto::getPrecio).reversed())
                    .collect(toList());
            caros.forEach(System.out::println);

            // Agrupar por categoría y sumar stock
            Map<String, Integer> stockPorCat = productos.stream()
                    .collect(groupingBy(Producto::getCategoria, summingInt(Producto::getStock)));
            System.out.println("Stock por categoria : "+stockPorCat);

            //  Generar String con nombre y precio separados por ';'
            String listaProductos = productos.stream()
                    .map(p -> p.getNombre() + " $" + p.getPrecio())
                    .collect(Collectors.joining("; "));
            System.out.println("Lista productos: " + listaProductos);

            //  Precio promedio general y por categoría
            double promGeneralPrecio = productos.stream()
                    .collect(averagingDouble(Producto::getPrecio));
            System.out.println("Precio promedio general: " + promGeneralPrecio);

            Map<String, Double> promPorCat = productos.stream()
                    .collect(groupingBy(Producto::getCategoria, averagingDouble(Producto::getPrecio)));
            System.out.println("Promedio por categoría: " + promPorCat);

        System.out.println("\n Ejercicio Practico3 -> Productos");

            List<Libro> libros = Arrays.asList(
                    new Libro("El Quijote", "Cervantes", 500, 120.5),
                    new Libro("Aprendiendo Java", "Deitel", 350, 95.0),
                    new Libro("La Odisea", "Homero", 280, 70.0),
                    new Libro("Clean Code", "Juan", 450, 130.0),
                    new Libro("Clean Los dias del Venado", "Neufer", 5450, 130.0)
            );

            //  Títulos con más de 300 páginas, ordenados alfabéticamente
            List<String> largos = libros.stream()
                    .filter(l -> l.getPaginas() > 300)
                    .map(Libro::getTitulo)
                    .sorted()
                    .collect(toList());
            System.out.println("Libros >300 páginas: " + largos);

            //  Promedio de páginas
            double promPaginas = libros.stream()
                    .collect(averagingInt(Libro::getPaginas));
            System.out.println("Promedio páginas: " + promPaginas);

            // Agrupar por autor y contar libros
            Map<String, Long> librosPorAutor = libros.stream()
                    .collect(groupingBy(Libro::getAutor, counting()));
            System.out.println("Libros por autor: " + librosPorAutor);

            //  Libro mas costoso
            libros.stream()
                    .max(Comparator.comparingDouble(Libro::getPrecio))
                    .ifPresent(l -> System.out.println("Libro más caro: " + l));

        System.out.println("\n Ejercicio Practico4 -> Productos");
                List<Empleado> empleados = Arrays.asList(
                    new Empleado("Ana", 25, "Ventas", 2500),
                    new Empleado("Luis", 30, "IT", 3200),
                    new Empleado("Marta", 22, "RRHH", 1800),
                    new Empleado("Pedro", 28, "IT", 2800),
                    new Empleado("Sofia", 20, "Ventas", 2100)
            );

            // Salario > 2000, ordenado descendente (mejores pagados a menos)
            List<Empleado> bienPagados = empleados.stream()
                    .filter(e -> e.getSalario() > 2000)
                    .sorted(Comparator.comparingDouble(Empleado::getSalario).reversed())
                    .collect(toList());
            System.out.println("\nEmpleados con salario > 2000 :");
            bienPagados.forEach(System.out::println);

            //  Salario promedio general
            double promSalario = empleados.stream()
                    .collect(averagingDouble(Empleado::getSalario));
            System.out.println("\nSalario promedio: " + promSalario);

            // Agrupar por departamento y sumar salarios
            Map<String, Double> totalSalarioDepto = empleados.stream()
                    .collect(groupingBy(Empleado::getDepartamento, summingDouble(Empleado::getSalario)));
            System.out.println("\nTotal salarios por departamento: " + totalSalarioDepto);

            //  Nombres de los 2 empleados más jóvenes
            List<String> jovenes = empleados.stream()
                    .sorted(Comparator.comparingInt(Empleado::getEdad))
                    .limit(2)
                    .map(Empleado::getNombre)
                    .collect(toList());
            System.out.println("\n 2 empleados más jovenes: " + jovenes);

    }
}