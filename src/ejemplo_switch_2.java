public class ejemplo_switch_2 {

    public static void main2(String[] args) {
        int valor2 = 1 + (int) (Math.random() * 10);
        System.out.println("El valor numerico generado es: " + valor2);

        switch (valor2) {
            case 5:
                System.out.println(" Gano un auto!! ");
                break;
            case 7:
                System.out.println(" Gano una heladera!! ");
                break;
            case 9:
                System.out.println(" Gano un televisor!! ");
                break;
            default:
                System.out.println(" Siga participando! ");
        }
    }
}

