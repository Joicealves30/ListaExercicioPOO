public class Exercicio8 {
    public static void main(String[] args) {
        int num1 = 10, num2 = 2;
        char operador = '*';

        if (operador == '+') {
            System.out.println(num1 + num2);
        } else if (operador == '-') {
            System.out.println(num1 - num2);
        } else if (operador == '*') {
            System.out.println(num1 * num2);
        } else if (operador == '/') {
            System.out.println(num1 / num2);
        } else {
            System.out.println("Operador inválido");
        }
    }
}