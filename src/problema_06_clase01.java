import java.util.Scanner;

public class problema_06_clase01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el valor del producto: ");
        float precio = teclado.nextFloat();
        System.out.println("Ingrese la cantidad de productos: ");
        int cantidad = teclado.nextInt();

        float suma_total = precio*cantidad;

        System.out.println("El valor de la compra total es: " + suma_total);
    }
}
