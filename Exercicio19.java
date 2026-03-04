public class Exercicio19 {
    public static void main(String[] args) {
        int numero = 17;
        boolean primo = true;

        for (int i = 2; i <= numero / 2; i++) {
            if (numero % i == 0) {
                primo = false;
                break;
            }
        }

        System.out.println(numero + (primo ? " é primo" : " não é primo"));
    }
}