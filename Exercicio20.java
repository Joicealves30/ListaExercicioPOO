import java.util.Scanner;

public class Exercicio20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 1000;
        int opcao;

        do {
            System.out.println("\n1 - Ver saldo");
            System.out.println("2 - Sacar");
            System.out.println("3 - Depositar");
            System.out.println("4 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Saldo: " + saldo);
            } else if (opcao == 2) {
                System.out.print("Valor do saque: ");
                double saque = sc.nextDouble();
                if (saque <= saldo) saldo -= saque;
                else System.out.println("Saldo insuficiente!");
            } else if (opcao == 3) {
                System.out.print("Valor do depósito: ");
                double deposito = sc.nextDouble();
                saldo += deposito;
            }
        } while (opcao != 4);

        System.out.println("Sistema encerrado.");
        sc.close();
    }
}