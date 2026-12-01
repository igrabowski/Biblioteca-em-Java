import java.time.LocalDate;
import java.util.*;

public class Biblioteca {
    private final List<Livro> livros = new ArrayList<>();
    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private final Repositorio repoLivros = new Repositorio("livros.txt");
    private final Repositorio repoUsuarios = new Repositorio("usuarios.txt");
    private final Repositorio repoEmprestimos = new Repositorio("emprestimos.txt");

    public Biblioteca() { carregar(); }

    private void carregar() {
        for (String l : repoLivros.ler()) if (!l.isBlank()) livros.add(Livro.deLinha(l));
        for (String l : repoUsuarios.ler()) if (!l.isBlank()) usuarios.add(Usuario.deLinha(l));
        for (String l : repoEmprestimos.ler()) if (!l.isBlank()) emprestimos.add(Emprestimo.deLinha(l));
    }

    private void salvar() {
        List<String> a = new ArrayList<>();
        for (Livro l : livros) a.add(l.toLinha());
        repoLivros.gravar(a);
        List<String> b = new ArrayList<>();
        for (Usuario u : usuarios) b.add(u.toLinha());
        repoUsuarios.gravar(b);
        List<String> c = new ArrayList<>();
        for (Emprestimo e : emprestimos) c.add(e.toLinha());
        repoEmprestimos.gravar(c);
    }

    private String limpar(String s) { return s.replace(";", ",").trim(); }

    public Livro cadastrarLivro(String titulo, String autor) {
        int id = livros.stream().mapToInt(Livro::getId).max().orElse(0) + 1;
        Livro livro = new Livro(id, limpar(titulo), limpar(autor), true);
        livros.add(livro);
        salvar();
        return livro;
    }

    public Usuario cadastrarUsuario(String nome, String email) {
        int id = usuarios.stream().mapToInt(Usuario::getId).max().orElse(0) + 1;
        Usuario usuario = new Usuario(id, limpar(nome), limpar(email));
        usuarios.add(usuario);
        salvar();
        return usuario;
    }

    public List<Livro> getLivros() { return new ArrayList<>(livros); }
    public List<Usuario> getUsuarios() { return new ArrayList<>(usuarios); }

    public List<Livro> buscarLivrosPorTitulo(String termo) {
        List<Livro> r = new ArrayList<>();
        for (Livro l : livros) if (l.toString().toLowerCase().contains(termo.toLowerCase())) r.add(l);
        return r;
    }

    private Livro buscarLivro(int id) {
        for (Livro l : livros) if (l.getId() == id) return l;
        return null;
    }
    private Usuario buscarUsuario(int id) {
        for (Usuario u : usuarios) if (u.getId() == id) return u;
        return null;
    }

    public String emprestar(int idLivro, int idUsuario) {
        Livro livro = buscarLivro(idLivro);
        if (livro == null) return "Livro não encontrado.";
        if (buscarUsuario(idUsuario) == null) return "Usuário não encontrado.";
        if (!livro.isDisponivel()) return "Livro indisponível no momento.";
        int id = emprestimos.stream().mapToInt(Emprestimo::getId).max().orElse(0) + 1;
        livro.setDisponivel(false);
        emprestimos.add(new Emprestimo(id, idLivro, idUsuario, LocalDate.now(), null));
        salvar();
        return "Empréstimo " + id + " registrado com sucesso.";
    }

    public String devolver(int idEmprestimo) {
        for (Emprestimo e : emprestimos) {
            if (e.getId() == idEmprestimo) {
                if (!e.isAtivo()) return "Este empréstimo já foi devolvido.";
                e.devolver();
                Livro livro = buscarLivro(e.getIdLivro());
                if (livro != null) livro.setDisponivel(true);
                salvar();
                return "Devolução registrada com sucesso.";
            }
        }
        return "Empréstimo não encontrado.";
    }

    public List<Emprestimo> getEmprestimosAtivos() {
        List<Emprestimo> r = new ArrayList<>();
        for (Emprestimo e : emprestimos) if (e.isAtivo()) r.add(e);
        return r;
    }
}
