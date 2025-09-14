import java.util.Scanner;

public class entrada_por_teclado {
    public static void main (String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el primer valor: ");
        int valor1 = teclado.nextInt();
        System.out.println("Ingrese el segundo valor: ");
        int valor2 = teclado.nextInt();
        int suma = valor1 + valor2;
        System.out.println("La suma de "+ valor1 + " y "+ valor2 + " es: "+suma);
    }
}
