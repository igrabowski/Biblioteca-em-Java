public class Usuario {
    private final int id;
    private final String nome;
    private final String email;

    public Usuario(int id, String nome, String email) {
        this.id = id; this.nome = nome; this.email = email;
    }
    public int getId() { return id; }
    public String getNome() { return nome; }

    public String toLinha() { return id + ";" + nome + ";" + email; }
    public static Usuario deLinha(String linha) {
        String[] p = linha.split(";");
        return new Usuario(Integer.parseInt(p[0]), p[1], p[2]);
    }
    @Override
    public String toString() { return String.format("[%d] %s <%s>", id, nome, email); }
}
