public class tipos_de_variables {
    public static void main(String[] args) {
        // JAVA es un lenguaje fuertemente tipado y requiere que definamos el tipo de variable previo a utilizarlo.

        /* En JAVA segun el tamaño de valor entero a almacenar podemos definir variables enteras de tipo:

         byte [-128, 127];

         short [-32.768, 32.767]

         int [-2147483648, 2147483647]

         long [-92233720366854775808, 92233720366854775807]

         float punto_decimal = 2.54 ; // de coma decimal o punto flotante 16 bits de memoria

        double punto_double= 54.800000; // igual que el anterior pero de 32 bits con doble capasidad de memoria de almacenamientyo

        boolean verdadero_falso = true; // puede ser verdadero o falso

        char caracter = 'a'; // podemos almacenar un unico caracter

        */


        // esto es un comentario de linea
        /*
        esto es un comentario de bloque.
         */

        byte edad = 21;
        short largo = 1000;
        int ancho = 20000;
        long distancia =7000000000L;
        float peso1 = 50.75F;
        double peso2 = 67.45;
        System.out.println("variable byte: " + edad);
        System.out.println("variable short: " + largo);
        System.out.println("variable int: " + ancho);
        System.out.println("variable long: " + distancia);
        System.out.println("variable float: " + peso1);
        System.out.println("variable double: " +  peso2);
    }

}

