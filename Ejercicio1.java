/**
 * @author Richard Fabricio Ajila Zari
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // los decimales se escriben con punto

        // Declaración de variables
        String nombre;
        int edad;
        String carrera;
        double estatura;

        // Entrada de datos
        System.out.print("Ingrese su nombre: ");
        nombre = sc.nextLine();
        System.out.print("Ingrese su edad: ");
        edad = sc.nextInt();
        sc.nextLine(); // limpia el salto de línea pendiente
        System.out.print("Ingrese su carrera: ");
        carrera = sc.nextLine();
        System.out.print("Ingrese su estatura (en metros, ej. 1.70): ");
        estatura = sc.nextDouble();

        // Salida de datos
        System.out.println("\n--- DATOS INGRESADOS ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
        System.out.println("Carrera: " + carrera);
        System.out.println("Estatura: " + estatura + " m");
    }
}
