import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ListaTareas {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<String> tareas = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\n=== GESTOR DE TAREAS ===");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Insertar tarea en posición específica");
            System.out.println("3. Eliminar tarea por nombre");
            System.out.println("4. Mostrar tareas ordenadas alfabéticamente");
            System.out.println("5. Salir");
            System.out.print("Elija una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la tarea a agregar: ");
                    String nuevaTarea = entrada.nextLine();
                    tareas.add(nuevaTarea);
                    System.out.println("✅ Tarea agregada correctamente.");
                    break;

                case 2:
                    if (tareas.isEmpty()) {
                        System.out.println("⚠️ La lista está vacía, primero agregue alguna tarea.");
                        break;
                    }
                    System.out.print("Ingrese la tarea a insertar: ");
                    String tareaInsertar = entrada.nextLine();

                    System.out.print("Ingrese la posición (0 a " + tareas.size() + "): ");
                    int posicion = entrada.nextInt();
                    entrada.nextLine();

                    if (posicion >= 0 && posicion <= tareas.size()) {
                        tareas.add(posicion, tareaInsertar);
                        System.out.println("✅ Tarea insertada en la posición " + posicion + ".");
                    } else {
                        System.out.println("⚠️ Posición inválida.");
                    }
                    break;

                case 3:
                    System.out.print("Ingrese el nombre exacto de la tarea a eliminar: ");
                    String tareaEliminar = entrada.nextLine();
                    if (tareas.remove(tareaEliminar)) {
                        System.out.println("🗑️ Tarea eliminada correctamente.");
                    } else {
                        System.out.println("⚠️ No se encontró la tarea con ese nombre.");
                    }
                    break;

                case 4:
                    if (tareas.isEmpty()) {
                        System.out.println("⚠️ No hay tareas en la lista.");
                    } else {
                        ArrayList<String> tareasOrdenadas = new ArrayList<>(tareas);
                        Collections.sort(tareasOrdenadas);
                        System.out.println("\n📋 TAREAS ORDENADAS:");
                        for (String t : tareasOrdenadas) {
                            System.out.println("- " + t);
                        }
                    }
                    break;

                case 5:
                    System.out.println("👋 Saliendo del gestor...");
                    break;

                default:
                    System.out.println("⚠️ Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 5);

        entrada.close();
    }
}
