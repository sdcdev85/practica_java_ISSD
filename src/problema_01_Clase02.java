import java.util.Scanner;

public class problema_01_Clase02 {
    public static void main(String[] args) {
        int valor = (int) (Math.random() * 1000);
        System.out.println("El valor es: " + valor);

        int contador = 0;

        while (valor > 0){
            valor = valor / 10;
            contador =  contador + 1;
        }
        System.out.println("La cantidad de digitos es: " + contador);
    }
}
