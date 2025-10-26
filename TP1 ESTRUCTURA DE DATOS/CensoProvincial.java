import java.util.Scanner;

public class CensoProvincial {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Variables para acumular datos
        int totalPersonas = 0;
        int totalVarones = 0;
        int totalMujeres = 0;
        int varones1665 = 0;

        // Variables para guardar los datos de la persona de mayor edad
        int docMayor = 0;
        int edadMayor = 0;
        char sexoMayor = ' ';

        System.out.println("=== CENSO PROVINCIAL ===");
        System.out.println("Ingrese 0 como número de documento para finalizar.\n");

        while (true) {
            System.out.print("Ingrese número de documento: ");
            int documento = entrada.nextInt();

            if (documento == 0) {
                break; // Fin del ingreso
            }

            System.out.print("Ingrese edad: ");
            int edad = entrada.nextInt();

            System.out.print("Ingrese sexo (M/F): ");
            char sexo = entrada.next().toUpperCase().charAt(0);

            totalPersonas++;

            // Contar varones y mujeres
            if (sexo == 'M') {
                totalVarones++;

                // Varones entre 16 y 65 años
                if (edad >= 16 && edad <= 65) {
                    varones1665++;
                }
            } else if (sexo == 'F') {
                totalMujeres++;
            }

            // Verificar si es la persona de mayor edad
            if (edad > edadMayor) {
                edadMayor = edad;
                docMayor = documento;
                sexoMayor = sexo;
            }

            System.out.println(); // línea separadora
        }

        // Calcular porcentaje de varones entre 16 y 65 años
        double porcentajeVarones = 0;
        if (totalVarones > 0) {
            porcentajeVarones = (varones1665 * 100.0) / totalVarones;
        }

        // Mostrar resultados
        System.out.println("\n=== RESULTADOS DEL CENSO ===");
        System.out.println("Cantidad total de personas censadas: " + totalPersonas);
        System.out.println("Cantidad de varones: " + totalVarones);
        System.out.println("Cantidad de mujeres: " + totalMujeres);
        System.out.println("Porcentaje de varones entre 16 y 65 años: " + porcentajeVarones + "%");

        if (totalPersonas > 0) {
            System.out.println("\nPersona de mayor edad:");
            System.out.println("Documento: " + docMayor);
            System.out.println("Edad: " + edadMayor);
            System.out.println("Sexo: " + sexoMayor);
        } else {
            System.out.println("\nNo se ingresaron datos.");
        }

        entrada.close();
    }
}
