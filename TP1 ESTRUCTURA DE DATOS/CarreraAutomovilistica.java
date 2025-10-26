import java.util.Scanner;

public class CarreraAutomovilistica {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        final int CANT_COMPETIDORES = 12;

        // Vectores para guardar datos
        int[] numeroVehiculo = new int[CANT_COMPETIDORES];
        double[] tiempo = new double[CANT_COMPETIDORES];

        System.out.println("=== CARRERA AUTOMOVILÍSTICA ===");

        // Ingreso de datos
        for (int i = 0; i < CANT_COMPETIDORES; i++) {
            System.out.println("\nCompetidor N° " + (i + 1));
            System.out.print("Ingrese número de vehículo: ");
            numeroVehiculo[i] = entrada.nextInt();

            System.out.print("Ingrese tiempo (en segundos): ");
            tiempo[i] = entrada.nextDouble();
        }

        // Buscar el menor tiempo y su vehículo correspondiente
        double mejorTiempo = tiempo[0];
        int vehiculoGanador = numeroVehiculo[0];

        for (int i = 1; i < CANT_COMPETIDORES; i++) {
            if (tiempo[i] < mejorTiempo) {
                mejorTiempo = tiempo[i];
                vehiculoGanador = numeroVehiculo[i];
            }
        }

        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Vehículo ganador: " + vehiculoGanador);
        System.out.println("Mejor tiempo realizado: " + mejorTiempo + " segundos");

        entrada.close();
    }
}
