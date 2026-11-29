/**
 * @author Richard Fabricio Ajila Zari
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // los decimales se escriben con punto

        double numero;
        double mayor = 0;
        double menor = 0;

        // Repetitiva for: se leen exactamente 10 números
        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            numero = sc.nextDouble();

            if (i == 1) {
                // El primer número es, por ahora, el mayor y el menor
                mayor = numero;
                menor = numero;
            } else {
                if (numero > mayor) {
                    mayor = numero;
                }
                if (numero < menor) {
                    menor = numero;
                }
            }
        }

        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Número mayor: " + mayor);
        System.out.println("Número menor: " + menor);
    }
}
