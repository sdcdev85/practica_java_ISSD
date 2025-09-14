public class ejemplo_switch_1 {
    // Problema: ejemplo 1:
    public static void main(String[] args) {
        int valor = (int)(Math.random() * 5);
        System.out.println("el Valor numerico generado es : " + valor);
        switch (valor) {
            case 1:
                System.out.println(" Uno ");
                break;
            case 2:
                System.out.println(" Dos ");
            break;
            case 3:
                System.out.println(" Tres ");
            break;
            case 4:
                System.out.println(" Cuatro ");
            break;
            case 5:
                System.out.println(" Cinco ");
            break;
            default:
                System.out.println(" Otro ");

        }

    }
}

