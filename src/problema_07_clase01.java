import java.util.Scanner;

public class problema_07_clase01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese la primer nota: ");
        int nota1=teclado.nextInt();
        System.out.println("Ingrese la segunda nota: ");
        int nota2=teclado.nextInt();
        System.out.println("Ingrese la tercer nota : ");
        int nota3=teclado.nextInt();

        int promedio = (nota1+nota2+nota3) / 3;
        System.out.println("El promedio es: "+promedio);

        if (promedio >= 7 ) {
            System.out.println("Promocionado");
        }else{
            if (promedio >= 4) {
                System.out.println("Alumno regular");
            }else{
                System.out.println("Desaprobado");
            }
        }
    }
}
