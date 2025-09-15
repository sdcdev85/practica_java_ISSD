import java.util.Scanner;
public class problema_08_clase01 {
    public static void main(String[] args){
        Scanner teclado = new Scanner(System.in);
        System.out.println("ingrese un Numero entero positivo o negativo: ");
        int numero = teclado.nextInt();

        if (numero == 0){
            System.out.println("el numero es cero: ");
        }else{
            if (numero < 0){
                System.out.println("el numero es negativo: ");
            }else{
                System.out.println("el numero es positivo: ");
                }
            }
        }
}
