public class Exercicio3 {
    public static void main(String[] args) {
        double n1 = 7.5, n2 = 6.0, n3 = 8.0;
        double media = (n1 + n2 + n3) / 3;

        if (media >= 7) {
            System.out.println("Aprovado");
        } else if (media >= 5) {
            System.out.println("Recuperação");
        } else {
            System.out.println("Reprovado");
        }
    }
}