import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int positivos = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Digite um número: ");
            int num = sc.nextInt();
            if (num > 0) positivos++;
        }
        System.out.println("Quantidade de positivos: " + positivos);
        sc.close();
    }
}