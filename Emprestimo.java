import java.time.LocalDate;

public class Emprestimo {
    private final int id, idLivro, idUsuario;
    private final LocalDate dataEmprestimo;
    private LocalDate dataDevolucao;

    public Emprestimo(int id, int idLivro, int idUsuario, LocalDate dataEmprestimo, LocalDate dataDevolucao) {
        this.id = id; this.idLivro = idLivro; this.idUsuario = idUsuario;
        this.dataEmprestimo = dataEmprestimo; this.dataDevolucao = dataDevolucao;
    }
    public int getId() { return id; }
    public int getIdLivro() { return idLivro; }
    public int getIdUsuario() { return idUsuario; }
    public boolean isAtivo() { return dataDevolucao == null; }
    public void devolver() { dataDevolucao = LocalDate.now(); }

    public String toLinha() {
        return id + ";" + idLivro + ";" + idUsuario + ";" + dataEmprestimo + ";" + (dataDevolucao == null ? "-" : dataDevolucao);
    }
    public static Emprestimo deLinha(String linha) {
        String[] p = linha.split(";");
        LocalDate dev = p[4].equals("-") ? null : LocalDate.parse(p[4]);
        return new Emprestimo(Integer.parseInt(p[0]), Integer.parseInt(p[1]), Integer.parseInt(p[2]), LocalDate.parse(p[3]), dev);
    }
    @Override
    public String toString() {
        return String.format("[%d] livro %d -> usuário %d, em %s", id, idLivro, idUsuario, dataEmprestimo);
    }
}
