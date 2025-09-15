import java.util.Scanner;

public class problema_05_clase01 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingresa la medidia del lado del cuadrado: ");

        int lado = teclado.nextInt();

        int perimetro = lado * lado;

        System.out.println("El perimetro es: "+perimetro);
    }
}
