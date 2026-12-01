import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Repositorio {
    private final Path caminho;

    public Repositorio(String nomeArquivo) { this.caminho = Paths.get("dados", nomeArquivo); }

    public List<String> ler() {
        try {
            if (!Files.exists(caminho)) return new ArrayList<>();
            return Files.readAllLines(caminho);
        } catch (IOException e) {
            System.out.println("Erro ao ler " + caminho + ": " + e.getMessage());
            return new ArrayList<>();
        }
    }
    public void gravar(List<String> linhas) {
        try {
            Files.createDirectories(caminho.getParent());
            Files.write(caminho, linhas);
        } catch (IOException e) {
            System.out.println("Erro ao gravar " + caminho + ": " + e.getMessage());
        }
    }
}
