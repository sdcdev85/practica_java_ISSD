import java.util.Scanner;

public class EjemploWhile03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int x, suma, valor, promedio;
        x = 1;
        suma = 0;
        while (x <= 5) {
            System.out.print("Ingrese el valor: ");
            valor = teclado.nextInt();
            suma = suma + valor;
            x = x +1;
        }
        promedio = suma / 5;
        System.out.println("El promedio es: " + promedio);
    }
}
