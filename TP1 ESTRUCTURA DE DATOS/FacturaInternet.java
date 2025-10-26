import java.util.Scanner;

public class FacturaInternet {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        final int CANT_CLIENTES = 5;

        // Vectores para guardar los datos
        int[] dni = new int[CANT_CLIENTES];
        int[] tipoServicio = new int[CANT_CLIENTES];
        double[] montoPagar = new double[CANT_CLIENTES];

        System.out.println("=== FACTURACIÓN SERVICIO DE INTERNET ===");

        // Ingreso de datos
        for (int i = 0; i < CANT_CLIENTES; i++) {
            System.out.println("\nCliente N° " + (i + 1));

            System.out.print("Ingrese DNI del cliente: ");
            dni[i] = entrada.nextInt();

            System.out.println("Seleccione tipo de servicio:");
            System.out.println("1. Internet 30 megas  → $750");
            System.out.println("2. Internet 50 megas  → $1100");
            System.out.println("3. Internet 100 megas → $1500 (5% de descuento)");
            System.out.print("Opción: ");
            tipoServicio[i] = entrada.nextInt();

            // Calcular monto según servicio
            switch (tipoServicio[i]) {
                case 1:
                    montoPagar[i] = 750;
                    break;
                case 2:
                    montoPagar[i] = 1100;
                    break;
                case 3:
                    montoPagar[i] = 1500 * 0.95; // aplica 5% de descuento
                    break;
                default:
                    System.out.println("Opción inválida, se asigna $0.");
                    montoPagar[i] = 0;
            }
        }

        // Mostrar resultados
        System.out.println("\n=== RESUMEN DE FACTURACIÓN ===");
        for (int i = 0; i < CANT_CLIENTES; i++) {
            System.out.println("\nCliente N° " + (i + 1));
            System.out.println("DNI: " + dni[i]);
            System.out.println("Tipo de servicio: " + tipoServicio[i]);
            System.out.println("Monto a pagar: $" + montoPagar[i]);
        }

        entrada.close();
    }
}
