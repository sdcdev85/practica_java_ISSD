import java.util.Scanner;

public class problema_02_Clase01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Ingrese el Primer valor: "); // solicitar por medio de mensaje el numero correspondiente.
        int valor1 = teclado.nextInt(); // ingresa el valor
        System.out.print("Ingrese el Segundo valor: ");
        int valor2 = teclado.nextInt();
        System.out.print("Ingrese el tercer valor: ");
        int valor3 = teclado.nextInt();

        int promedio = (valor1 + valor2 + valor3) /3; // se realiza el promedio de los valores ingresados

        System.out.println("El promedio es: " + promedio);

        // realiza la comparacion entre valores pára dar la salida correspondiente.

        if  (promedio == 5) {
            System.out.println("El promedio es igual a 5");
        }else if (promedio > 5) {
            System.out.println("El promedio es Mayor a 5");
        }else {
            System.out.println("El promedio es Menor a 5");
        }

    }
}
