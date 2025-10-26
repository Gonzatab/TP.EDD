import java.util.Scanner;

public class ControlCamiones {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Cantidad fija de camiones
        final int CANT_CAMIONES = 30;

        // Vectores para almacenar los datos de cada camión
        String[] patentes = new String[CANT_CAMIONES];
        String[] choferes = new String[CANT_CAMIONES];
        String[] tipoCarga = new String[CANT_CAMIONES];
        String[] horaEgreso = new String[CANT_CAMIONES];

        int camionesTe = 0; // contador de camiones con carga de té

        System.out.println("=== CONTROL DE EGRESO DE CAMIONES ===");

        // Cargar los datos de los 30 camiones
        for (int i = 0; i < CANT_CAMIONES; i++) {
            System.out.println("\nCamión N° " + (i + 1));

            System.out.print("Ingrese la patente: ");
            patentes[i] = entrada.nextLine();

            System.out.print("Ingrese nombre y apellido del chofer: ");
            choferes[i] = entrada.nextLine();

            System.out.print("Ingrese tipo de carga (madera / yerba / té): ");
            tipoCarga[i] = entrada.nextLine().toLowerCase();

            System.out.print("Ingrese hora de egreso (formato HH:MM): ");
            horaEgreso[i] = entrada.nextLine();

            // Contar los que transportan té
            if (tipoCarga[i].equals("té") || tipoCarga[i].equals("te")) {
                camionesTe++;
            }
        }

        // Mostrar resultados
        System.out.println("\n=== LISTADO DE CAMIONES ===");
        for (int i = 0; i < CANT_CAMIONES; i++) {
            System.out.println("\nCamión N° " + (i + 1));
            System.out.println("Patente: " + patentes[i]);
            System.out.println("Chofer: " + choferes[i]);
            System.out.println("Tipo de carga: " + tipoCarga[i]);
            System.out.println("Hora de egreso: " + horaEgreso[i]);
        }

        System.out.println("\nCantidad de camiones que transportan té: " + camionesTe);

        entrada.close();
    }
}
