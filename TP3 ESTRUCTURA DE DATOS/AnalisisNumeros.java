import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class AnalisisNumeros {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        System.out.println("=== ANÁLISIS DE NÚMEROS ===");
        System.out.println("Ingrese números enteros (ingrese un número negativo para finalizar):");

        // 1. Agregar números hasta ingresar un negativo
        while (true) {
            System.out.print("Número: ");
            int num = entrada.nextInt();

            if (num < 0) {
                break; // finaliza el ingreso
            }

            numeros.add(num);
        }

        if (numeros.isEmpty()) {
            System.out.println("\n⚠️ No se ingresaron números válidos.");
        } else {
            // 2. Calcular mayor, menor y promedio
            int mayor = numeros.get(0);
            int menor = numeros.get(0);
            int suma = 0;

            for (int n : numeros) {
                if (n > mayor) mayor = n;
                if (n < menor) menor = n;
                suma += n;
            }

            double promedio = (double) suma / numeros.size();

            System.out.println("\n=== RESULTADOS ===");
            System.out.println("Mayor número: " + mayor);
            System.out.println("Menor número: " + menor);
            System.out.println("Promedio: " + promedio);

            // 3. Eliminar duplicados
            Set<Integer> sinDuplicados = new HashSet<>(numeros);
            ArrayList<Integer> listaFinal = new ArrayList<>(sinDuplicados);

            System.out.println("\n=== LISTA FINAL SIN DUPLICADOS ===");
            for (int n : listaFinal) {
                System.out.println(n);
            }
        }

        entrada.close();
    }
}
