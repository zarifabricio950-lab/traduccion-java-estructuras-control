/**
 * @author Richard Fabricio Ajila Zari
 */
import java.util.Locale;
import java.util.Scanner;

public class Ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // los decimales se escriben con punto

        double calificacion;

        System.out.print("Ingrese una calificación entre 0 y 10: ");
        calificacion = sc.nextDouble();

        // Condicional múltiple (if - else if - else)
        if (calificacion < 0 || calificacion > 10) {
            System.out.println("Calificación inválida. Debe estar entre 0 y 10.");
        } else if (calificacion >= 9) {
            System.out.println("Excelente");
        } else if (calificacion >= 8) {
            System.out.println("Muy Bueno");
        } else if (calificacion >= 7) {
            System.out.println("Bueno");
        } else if (calificacion >= 5) {
            System.out.println("Regular");
        } else {
            System.out.println("Deficiente");
        }
    }
}
