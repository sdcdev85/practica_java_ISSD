public class condicional_if_else {
    public static void main(String[] args) {
        int valor1 = (int) (Math.random() * 10); // para generar un valor random se utiliza la instrucción (MAth.random())
        int valor2 = (int) (Math.random() * 10);
        System.out.println("valor1 aleatorio generado: " + valor1);
        System.out.println("valor2 aleatorio generado: " + valor2);

        if (valor1 == valor2) {
            System.out.println("Los valores generados son iguales");
        } else {
            if (valor1 > valor2) {
            System.out.println("El valor1 "+ valor1 +" es mayor al valor 2");
            }else{
                System.out.println("El valor2 "+ valor2 +" es mayor al valor 1");
            }

        }
    }
}
