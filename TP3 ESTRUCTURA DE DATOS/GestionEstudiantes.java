import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

// Clase que representa a un estudiante
class Estudiante {
    String nombre;
    int edad;
    double notaPromedio;

    public Estudiante(String nombre, int edad, double notaPromedio) {
        this.nombre = nombre;
        this.edad = edad;
        this.notaPromedio = notaPromedio;
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Edad: " + edad + " | Nota promedio: " + notaPromedio;
    }
}

// Clase principal
public class GestionEstudiantes {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        ArrayList<Estudiante> lista = new ArrayList<>();

        System.out.println("=== GESTIÓN DE ESTUDIANTES ===");

        // 1. Permitir agregar nuevos estudiantes
        String continuar;
        do {
            System.out.print("\nIngrese nombre del estudiante: ");
            String nombre = entrada.nextLine();

            System.out.print("Ingrese edad: ");
            int edad = entrada.nextInt();

            System.out.print("Ingrese nota promedio: ");
            double nota = entrada.nextDouble();
            entrada.nextLine(); // limpiar buffer

            lista.add(new Estudiante(nombre, edad, nota));

            System.out.print("¿Desea agregar otro estudiante? (s/n): ");
            continuar = entrada.nextLine().toLowerCase();
        } while (continuar.equals("s"));

        // 2. Mostrar todos los estudiantes con nota mayor a 7
        System.out.println("\n=== ESTUDIANTES CON NOTA MAYOR A 7 ===");
        for (Estudiante e : lista) {
            if (e.notaPromedio > 7) {
                System.out.println(e);
            }
        }

        // 3. Eliminar estudiantes con nota menor a 4
        Iterator<Estudiante> it = lista.iterator();
        while (it.hasNext()) {
            Estudiante e = it.next();
            if (e.notaPromedio < 4) {
                it.remove();
            }
        }

        // 4. Mostrar la lista final
        System.out.println("\n=== LISTA FINAL DE ESTUDIANTES ===");
        for (Estudiante e : lista) {
            System.out.println(e);
        }

        entrada.close();
    }
}
