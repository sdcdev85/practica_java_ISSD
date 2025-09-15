import java.util.Scanner;

public class problema_02_Clase02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de alturas");
        int n = teclado.nextInt();
        float cant = 1;

        while (cant <= n){
            System.out.println("Ingrese altura: ");
            float valor =  teclado.nextInt();
            float alturas = valor + valor;
            cant =  cant + 1;

            float promedio = alturas / n;
            System.out.println("El promedio es: " + promedio);
        }

    }

}
