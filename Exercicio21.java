import java.util.Random;
import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int segredo = rand.nextInt(100) + 1;
        int tentativa, cont = 0;

        do {
            System.out.print("Digite um número entre 1 e 100: ");
            tentativa = sc.nextInt();
            cont++;

            if (tentativa > segredo) {
                System.out.println("O número é menor!");
            } else if (tentativa < segredo) {
                System.out.println("O número é maior!");
            }
        } while (tentativa != segredo);

        System.out.println("Parabéns! Você acertou em " + cont + " tentativas.");
        sc.close();
    }
}