import java.util.Scanner;

public class problema_04_Clase01 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Ingrese el pago por hora del operario: ");
        int pago_por_horas = teclado.nextInt();
        System.out.println("Ingrese el cantidad de horas trabajadas: ");
        int cantidad_horas = teclado.nextInt();

        int Sueldo_diario = cantidad_horas*pago_por_horas;
        System.out.println("El sueldo mensual del operario es: "+Sueldo_diario * 28);



    }
}

