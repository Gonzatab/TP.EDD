import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Reserva {
    String nombre;
    String telefono;

    public Reserva(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Teléfono: " + telefono;
    }
}

public class ReservaAsientos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        HashMap<String, Reserva> reservas = new HashMap<>();

        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE RESERVA DE ASIENTOS ===");
            System.out.println("1. Realizar nueva reserva");
            System.out.println("2. Eliminar reserva");
            System.out.println("3. Mostrar todas las reservas");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = entrada.nextInt();
            entrada.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1: // Realizar reserva
                    System.out.print("\nIngrese el nombre del cliente: ");
                    String nombre = entrada.nextLine();

                    System.out.print("Ingrese el teléfono del cliente: ");
                    String telefono = entrada.nextLine();

                    System.out.print("Ingrese la ubicación del asiento (ejemplo: A1, B3, C5): ");
                    String asiento = entrada.nextLine().toUpperCase();

                    if (reservas.containsKey(asiento)) {
                        System.out.println("⚠️ El asiento " + asiento + " ya está reservado por:");
                        System.out.println(reservas.get(asiento));
                    } else {
                        reservas.put(asiento, new Reserva(nombre, telefono));
                        System.out.println("✅ Reserva realizada con éxito para el asiento " + asiento + ".");
                    }
                    break;

                case 2: // Eliminar reserva
                    System.out.print("\nIngrese la ubicación del asiento a liberar: ");
                    String asientoEliminar = entrada.nextLine().toUpperCase();

                    if (reservas.containsKey(asientoEliminar)) {
                        reservas.remove(asientoEliminar);
                        System.out.println("🗑️ La reserva del asiento " + asientoEliminar + " ha sido eliminada.");
                    } else {
                        System.out.println("⚠️ No existe ninguna reserva para el asiento " + asientoEliminar + ".");
                    }
                    break;

                case 3: // Mostrar todas las reservas
                    if (reservas.isEmpty()) {
                        System.out.println("\nNo hay reservas registradas actualmente.");
                    } else {
                        System.out.println("\n=== LISTADO DE RESERVAS ===");
                        for (Map.Entry<String, Reserva> entry : reservas.entrySet()) {
                            System.out.println("Asiento " + entry.getKey() + " → " + entry.getValue());
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n👋 Saliendo del sistema de reservas...");
                    break;

                default:
                    System.out.println("⚠️ Opción inválida. Intente nuevamente.");
            }

        } while (opcion != 4);

        entrada.close();
    }
}
