import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner in = new Scanner(System.in);

    private static String texto(String msg) { System.out.print(msg); return in.nextLine(); }

    private static int numero(String msg) {
        try { return Integer.parseInt(texto(msg).trim()); }
        catch (NumberFormatException e) { return -1; }
    }

    private static <T> void listar(List<T> itens) {
        if (itens.isEmpty()) System.out.println("Nenhum registro encontrado.");
        for (T t : itens) System.out.println(t);
    }

    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        int op;
        do {
            System.out.println("\n=== BIBLIOTECA ===");
            System.out.println("1. Cadastrar livro\n2. Cadastrar usuário\n3. Listar livros\n4. Listar usuários");
            System.out.println("5. Buscar livro\n6. Realizar empréstimo\n7. Registrar devolução");
            System.out.println("8. Listar empréstimos ativos\n0. Sair");
            op = numero("Opção: ");
            switch (op) {
                case 1 -> System.out.println("Cadastrado: " + b.cadastrarLivro(texto("Título: "), texto("Autor: ")));
                case 2 -> System.out.println("Cadastrado: " + b.cadastrarUsuario(texto("Nome: "), texto("E-mail: ")));
                case 3 -> listar(b.getLivros());
                case 4 -> listar(b.getUsuarios());
                case 5 -> listar(b.buscarLivrosPorTitulo(texto("Termo de busca: ")));
                case 6 -> System.out.println(b.emprestar(numero("ID do livro: "), numero("ID do usuário: ")));
                case 7 -> System.out.println(b.devolver(numero("ID do empréstimo: ")));
                case 8 -> listar(b.getEmprestimosAtivos());
                case 0 -> System.out.println("Dados salvos. Até logo!");
                default -> System.out.println("Opção inválida.");
            }
        } while (op != 0);
    }
}
