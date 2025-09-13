public class problema_03_Clase01 {
    public static void main(String[] args) {
        int valor1 = (int)(Math.random()*10);
        int valor2 = (int)(Math.random()*10);
        int valor3 = (int)(Math.random()*10);

        System.out.println("El primer valor es: " +  valor1);
        System.out.println("El segundo valor es: " +  valor2);
        System.out.println("El tercer valor es: " +  valor3);

        if (valor1 == valor2 && valor1 == valor3){
            System.out.println("Los tres valores son iguales");
        }else{
            if (valor1 < valor2 && valor1 < valor3){
                System.out.println("El primer valor es el menor");
            }else {
                if ( valor2 < valor3 &&  valor2 < valor1){
                    System.out.println("El segundo valor es el menor");
                }else  {
                    System.out.println("El tercer valor es el menor");
                }
            }
        }
    }
}
