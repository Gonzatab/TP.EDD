import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class NombresPorInicial {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // HashMap donde la clave es la inicial y el valor es la lista de nombres
        HashMap<Character, ArrayList<String>> nombresPorInicial = new HashMap<>();

        System.out.println("=== AGRUPAR NOMBRES POR INICIAL ===");
        System.out.println("Ingrese nombres (escriba 'fin' para terminar):");

        // Ingreso de nombres
        while (true) {
            System.out.print("Nombre: ");
            String nombre = entrada.nextLine().trim();

            if (nombre.equalsIgnoreCase("fin")) {
                break; // fin del ingreso
            }

            if (nombre.isEmpty()) continue; // ignorar entradas vacías

            // Obtener la inicial en mayúscula
            char inicial = Character.toUpperCase(nombre.charAt(0));

            // Si la inicial no existe en el mapa, crear una nueva lista
            nombresPorInicial.putIfAbsent(inicial, new ArrayList<>());

            // Agregar el nombre a la lista correspondiente
            nombresPorInicial.get(inicial).add(nombre);
        }

        // Mostrar todo el mapa (opcional)
        System.out.println("\n=== NOMBRES AGRUPADOS POR INICIAL ===");
        for (Map.Entry<Character, ArrayList<String>> entry : nombresPorInicial.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }

        // Pedir una letra y mostrar los nombres que comienzan con ella
        System.out.print("\nIngrese una letra para ver los nombres que comienzan con ella: ");
        char letraBuscada = Character.toUpperCase(entrada.nextLine().charAt(0));

        ArrayList<String> lista = nombresPorInicial.get(letraBuscada);

        if (lista != null && !lista.isEmpty()) {
            System.out.println("\nNombres que comienzan con '" + letraBuscada + "':");
            for (String nombre : lista) {
                System.out.println("- " + nombre);
            }
        } else {
            System.out.println("\nNo hay nombres que comiencen con '" + letraBuscada + "'.");
        }

        entrada.close();
    }
}
