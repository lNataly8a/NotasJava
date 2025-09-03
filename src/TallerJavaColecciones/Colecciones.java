package TallerJavaColecciones;

import java.util.*;

public class Colecciones {

    // Actividad 1 Lista Tareas

    public static void listaTareas(){
        ArrayList<String> tareas = new ArrayList<>();
        tareas.add("Sacar al perro");
        tareas.add("Limpiar la cocina");
        tareas.add("Hacer el almuerzo");
        tareas.add("Lavar la ropa");
        tareas.add("Barrer el piso");
        System.out.println("Lista de tareas pendientes: ");
        for (int i = 0; i < tareas.size(); i++) {
            System.out.println("-" + tareas.get(i));
        }

        Scanner scanner = new Scanner(System.in);
        System.out.println("Ha completado una tarea el dia de hoy?: (si/no)");
        String tareaCompletada = scanner.nextLine();
        if(tareaCompletada.equals("si")){
            System.out.println("Ingrese la tarea que completó: ");
            String removerTarea = scanner.nextLine();
            tareas.remove(removerTarea);
            System.out.println("Muy bien!, Completaste la tarea: " + removerTarea);
            System.out.println("Tareas pendientes: ");
            for (int i = 0; i < tareas.size(); i++) {
                System.out.println("-" + tareas.get(i));
            }
        } else {
            System.out.println("¿Pa qué hora las tareas???");
        }

    }

    // Actividad 2 Lista Libros

    public static void listaLibros(){
        Set<String> libros = new HashSet<>();
        libros.add("El Quijote de la mancha");
        libros.add("El principito");
        libros.add("Escalera al cielo");
        libros.add("Inferno");
        libros.add("Origen");
        libros.add("Psicoanalista");

        System.out.println("Lista de libros disponibles");
        for(String libro : libros){
            System.out.println("- " + libro);
        }
        Scanner scanner = new Scanner(System.in);
        System.out.println("Desea verificar la disponibilidad de un libro? (si/no)");
        String verificarLibro = scanner.nextLine();
        if (verificarLibro.equals("si")){
            System.out.println("Ingrese el libro que desea verificar: ");
            String libroVerificado = scanner.nextLine();
            if (libros.contains(libroVerificado)){
                System.out.println("El libro se encuentra disponible!");
            } else {
                System.out.println("Lo sentimos, el libro no se encuentra disponible");
            }
        } else {
            System.out.println("Leer es importante... Lo esperamos de vuelta :)");
        }
        if(libros.isEmpty()){
            System.out.println("Lo sentimos, actualmente no hay libros disponibles... A la gente le gusta leeer ;)");
        } else {
            System.out.println("Hay " + libros.size() + " libros disponibles en este momento");
        }
    }

    // Actividad 3 Directorio Trabajadores

    public static void directorioTrabajadores() {
        Map<String, Double> directorio = new HashMap<>();
        directorio.put("Juan David", 1000.0);
        directorio.put("Luis Moreno", 1500.0);
        directorio.put("Jessica Alexandra", 1400.0);
        directorio.put("Luisa Alfonso", 1600.0);

        System.out.println("Directorio de Trabajadores: ");
        for(String trabajadores : directorio.keySet()){
            System.out.println(trabajadores + ":$" + directorio.get(trabajadores));
        }

        //Actualizar Salario
        Scanner scanner = new Scanner(System.in);
        System.out.println("Desea actualizar el salario de un Trabajador?: (si/no)");
        String actualizarSalario = scanner.nextLine();
        if (actualizarSalario.equals("si")){
            System.out.print("Ingrese el nombre del trabajador a actualizar: ");
            String nombreActualizar = scanner.nextLine();
            if (directorio.containsKey(nombreActualizar)) {
                System.out.print("Nuevo salario: ");
                double nuevoSalario = scanner.nextDouble();
                scanner.nextLine();
                directorio.put(nombreActualizar, nuevoSalario);
                System.out.println("Salario actualizado correctamente.");
                System.out.println("\nDirectorio actualizado:");
                for (String trabajador : directorio.keySet()) {
                    System.out.println(trabajador + ": $" + directorio.get(trabajador));
                }
            } else {
                System.out.println("El trabajador no existe en el directorio.");
            }
        }else {
            System.out.println("No se Modificaron Salarios");
        }

        // Promedio Salario
        if (directorio.isEmpty()) {
            System.out.println("No hay trabajadores en el directorio.");
        } else {
            double suma = 0;
            for (double s : directorio.values()) {
                suma += s;
            }
            double promedio = suma / directorio.size();
            System.out.println("\nSalario promedio: $" + promedio);
        }
    }
}
