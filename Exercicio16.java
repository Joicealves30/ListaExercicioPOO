import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Digite um número: ");
            int num = sc.nextInt();
            if (num < 0) break;
        }
        System.out.println("Programa encerrado.");
        sc.close();
    }

    public Exercicio16() {
    }

    @Override
    public String toString() {
        return "Exercicio16 []";
    }
}