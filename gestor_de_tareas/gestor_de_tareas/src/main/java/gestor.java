import java.util.Scanner;
import java.util.ArrayList;

public class gestor {

    // datos generales
    public static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        // datos
        ArrayList<String> tareas = new ArrayList<>();
        ArrayList<Integer> prioridades = new ArrayList<>();
        int opcion = 0;

        // proceso
        while (opcion != 8) {

            // salida
            System.out.println(
                    "1. Agregar una nueva tarea\n" +
                            "2. Mostrar todas las tareas y sus prioridades\n" +
                            "3. Actualizar una tarea existente\n" +
                            "4. Eliminar una tarea\n" +
                            "5. Buscar una tarea por nombre\n" +
                            "6. Ordenar las tareas por prioridad\n" +
                            "7. Vaciar todas las tareas\n" +
                            "8. Salir del programa"
            );

            // salida
            System.out.print("Selecciona una opción: ");

            // entrada
            opcion = sc.nextInt();
            sc.nextLine();

            // proceso
            switch (opcion) {

                case 1: agregarTarea(tareas, prioridades);
                    break;

                case 2: mostrarTareas(tareas, prioridades);
                    break;

                case 3: actualizarTarea(tareas, prioridades);
                    break;

                case 4: eliminarTarea(tareas, prioridades);
                    break;

                case 5: buscarTarea(tareas, prioridades);
                    break;

                case 6: ordenarTareas(tareas, prioridades);
                    break;

                case 7: vaciarTareas(tareas, prioridades);
                    break;

                case 8:
                    System.out.println("Saliendo...");
                    break;

                default:
                    System.out.println("Elige del 1 al 8");
                    break;
            } // cierre del switch

        } // cierre del while
        } // main

    public static void mostrarTareas(ArrayList<String> tareas,
                                     ArrayList<Integer> prioridades) {

        // proceso
        for (int i = 0; i < tareas.size(); i++) {

            // salida
            System.out.println("Nº tarea: " + (i + 1));
            System.out.println("Descripción: " + tareas.get(i));
            System.out.println("Prioridad: " + prioridades.get(i));
        }
    }

    public static void agregarTarea(ArrayList<String> tareas,
                                    ArrayList<Integer> prioridades) {

        // datos
        String descripcion;
        int prioridad;

        // salida
        System.out.print("Dime la descripción: ");

        // entrada
        descripcion = sc.nextLine();

        // salida
        System.out.print("Dime la prioridad: ");

        // entrada
        prioridad = sc.nextInt();
        sc.nextLine();

        // proceso
        while (prioridad < 1 || prioridad > 3) {

            // salida
            System.out.println("Error, inténtalo otra vez");
            System.out.print("Dime la prioridad: ");

            // entrada
            prioridad = sc.nextInt();
            sc.nextLine();
        }

        // proceso
        tareas.add(descripcion);
        prioridades.add(prioridad);
    }



    public static void actualizarTarea(ArrayList<String> tareas,
                                       ArrayList<Integer> prioridades) {

        // datos
        String descripcion;
        int prioridad;
        int numTarea;

        // salida
        System.out.print("¿Qué tarea modificas? ");

        // entrada
        numTarea = sc.nextInt();
        sc.nextLine();

        // proceso
        if (numTarea >= 1 && numTarea <= tareas.size()) {

            // salida
            System.out.print("Dime la nueva descripción: ");

            // entrada
            descripcion = sc.nextLine();

            // salida
            System.out.print("Dime la nueva prioridad: ");

            // entrada
            prioridad = sc.nextInt();
            sc.nextLine();

            // proceso
            while (prioridad < 1 || prioridad > 3) {

                // salida
                System.out.println("Error");
                System.out.print("Dime la nueva prioridad: ");

                // entrada
                prioridad = sc.nextInt();
                sc.nextLine();
            }

            // proceso
            tareas.set(numTarea - 1, descripcion);
            prioridades.set(numTarea - 1, prioridad);

        } else {

            // salida
            System.out.println("La tarea no existe");
        }
    }

    public static void eliminarTarea(ArrayList<String> tareas,
                                     ArrayList<Integer> prioridades) {

        // datos
        int numTarea;

        // salida
        System.out.print("¿Qué tarea quieres eliminar? ");

        // entrada
        numTarea = sc.nextInt();
        sc.nextLine();

        // proceso
        if (numTarea >= 1 && numTarea <= tareas.size()) {

            tareas.remove(numTarea - 1);
            prioridades.remove(numTarea - 1);

        } else {

            // salida
            System.out.println("No existe la tarea");
        }
    }

    public static void buscarTarea(ArrayList<String> tareas,
                                   ArrayList<Integer> prioridades) {

        // datos
        String nomTarea;
        int posicion;

        // salida
        System.out.print("¿Qué tarea buscas? ");

        // entrada
        nomTarea = sc.nextLine();

        // proceso
        posicion = tareas.indexOf(nomTarea);

        if (posicion != -1) {

            // salida
            System.out.println("Sí existe");
            System.out.println("Prioridad: " + prioridades.get(posicion));

        } else {

            // salida
            System.out.println("No existe");
        }
    }
    public static void ordenarTareas(ArrayList<String> tareas,
                                     ArrayList<Integer> prioridades) {

        // datos
        int auxPrioridad;
        String auxTarea;

        // proceso
        for (int i = 0; i < prioridades.size() - 1; i++) {

            for (int j = 0; j < prioridades.size() - 1 - i; j++) {

                if (prioridades.get(j) > prioridades.get(j + 1)) {

                    // intercambiar prioridades
                    auxPrioridad = prioridades.get(j);
                    prioridades.set(j, prioridades.get(j + 1));
                    prioridades.set(j + 1, auxPrioridad);

                    // intercambiar tareas
                    auxTarea = tareas.get(j);
                    tareas.set(j, tareas.get(j + 1));
                    tareas.set(j + 1, auxTarea);
                }
            }
        }

        // salida
        System.out.println("Tareas ordenadas correctamente");
    }
    public static void vaciarTareas(ArrayList<String> tareas,
                                    ArrayList<Integer> prioridades) {

        // proceso
        tareas.clear();
        prioridades.clear();

        // salida
        System.out.println("Tareas vaciadas");
    }
    } //class