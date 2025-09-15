public class EjemploWhile02 {
    public static void main(String[] args) {
        int random = 2 + (int) (Math.random()*99);
        int x = 2;

        System.out.println("Números pares entre 2 y " + random);

        while(x <= random){
            System.out.println(x + "-");
            x = x +2;
        }
    }
}
