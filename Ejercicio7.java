/**
 * @author Richard Fabricio Ajila Zari
 */
import java.util.Scanner;

public class Ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int cantidad = 0;
        int suma = 0;

        System.out.println("Ingrese números positivos. Para terminar escriba un número negativo.");
        System.out.print("Número: ");
        numero = sc.nextInt();

        // Repetitiva while: se detiene al ingresar un número negativo
        while (numero >= 0) {
            cantidad++;
            suma += numero;
            System.out.print("Número: ");
            numero = sc.nextInt();
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Cantidad de números ingresados: " + cantidad);
        System.out.println("Suma total: " + suma);
    }
}
