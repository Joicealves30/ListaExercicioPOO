public class Exercicio9 {
    public static void main(String[] args) {
        String usuario = "admin", senha = "1234";
        String u = "admin", s = "1234";

        if (u.equals(usuario) && s.equals(senha)) {
            System.out.println("Acesso permitido");
        } else if (!u.equals(usuario) && s.equals(senha)) {
            System.out.println("Acesso negado usuário");
        } else if (u.equals(usuario) && !s.equals(senha)) {
            System.out.println("Acesso negado senha");
        } else {
            System.out.println("Acesso negado usuário e senha");
        }
    }
}