/**
 * @author Richard Fabricio Ajila Zari
 */
import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int edad;

        System.out.print("Ingrese la edad de la persona: ");
        edad = sc.nextInt();

        // Condicional simple
        if (edad >= 18) {
            System.out.println("Es mayor de edad.");
        }
    }
}
