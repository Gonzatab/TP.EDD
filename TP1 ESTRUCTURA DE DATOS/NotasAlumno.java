import java.util.Scanner;

public class NotasAlumno {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // 1. Pedir cantidad de notas
        System.out.print("Ingrese la cantidad de notas del alumno: ");
        int n = entrada.nextInt();

        // 2. Crear el vector según la cantidad ingresada
        double[] notas = new double[n];

        // 3. Cargar las notas en el vector
        for (int i = 0; i < n; i++) {
            System.out.print("Ingrese la nota " + (i + 1) + ": ");
            notas[i] = entrada.nextDouble();
        }

        // 4. Calcular la nota más alta y el promedio
        double max = notas[0];
        double suma = 0;

        for (int i = 0; i < n; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
            suma += notas[i];
        }

        double promedio = suma / n;

        // 5. Mostrar resultados
        System.out.println("\nLa nota más alta es: " + max);
        System.out.println("El promedio de notas es: " + promedio);

        entrada.close();
    }
}