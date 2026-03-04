import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota;
        do {
            System.out.print("Digite uma nota entre 0 e 10: ");
            nota = sc.nextInt();
        } while (nota < 0 || nota > 10);
        System.out.println("Nota válida: " + nota);
        sc.close();
    }
}