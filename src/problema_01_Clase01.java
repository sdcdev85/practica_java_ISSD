public class problema_01_Clase01 {
    public static void main(String[] args) {

        int num = (int) (Math.random() * 1000);

        System.out.println("Numero aleatorio: " + num);

        if ( num > 0 && num <= 9 ) System.out.println("Els numero es de un digitos");
        else {
            if (num >= 10 && num <= 99) {
                System.out.println("Els numero es de dos digitos");
            } else {
                if (num >= 100 && num <= 999) {
                    System.out.println("Els numero es de tres digitos");
                }else{
                    System.out.println("Els numero es de cuatro digitos");
                }
            }
        }
    }
}
