public class Livro {
    private final int id;
    private final String titulo;
    private final String autor;
    private boolean disponivel;

    public Livro(int id, String titulo, String autor, boolean disponivel) {
        this.id = id; this.titulo = titulo; this.autor = autor; this.disponivel = disponivel;
    }
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public boolean isDisponivel() { return disponivel; }
    public void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public String toLinha() { return id + ";" + titulo + ";" + autor + ";" + disponivel; }
    public static Livro deLinha(String linha) {
        String[] p = linha.split(";");
        return new Livro(Integer.parseInt(p[0]), p[1], p[2], Boolean.parseBoolean(p[3]));
    }
    @Override
    public String toString() {
        return String.format("[%d] %s - %s (%s)", id, titulo, autor, disponivel ? "disponível" : "emprestado");
    }
}
