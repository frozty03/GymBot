import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Classe base para a validação dos tokens no dicionário (análise léxica).
 * O dicionário é o conjunto de todas as palavras-chave da base de conhecimento.
 * Os tokens encontrados nele são válidos; os não encontrados são separados
 * como palavras desconhecidas, para que possam ser aprendidas depois.
 */
public class Dicionario {
    private Set<String> palavras = new HashSet<>();
    private List<String> desconhecidas = new ArrayList<>();

    /**
     * Acrescenta palavras ao dicionário. Palavras repetidas são ignoradas pelo Set.
     *
     * @param novasPalavras palavras a acrescentar
     */
    public void adicionar(List<String> novasPalavras) {
        palavras.addAll(novasPalavras);
    }

    /**
     * Valida os tokens da frase no dicionário.
     * Os tokens conhecidos formam a lista de tokens válidos (assinatura léxica da frase);
     * os desconhecidos são guardados na lista de palavras desconhecidas.
     *
     * @param tokens tokens da frase
     * @return somente os tokens que existem no dicionário
     */
    public List<String> validar(List<String> tokens) {
        List<String> validos = new ArrayList<>();
        for (String token : tokens) {
            if (palavras.contains(token)) {
                validos.add(token);
            } else if (!desconhecidas.contains(token)) {
                desconhecidas.add(token);
            }
        }
        return validos;
    }

    /**
     * Grava as palavras desconhecidas no final do arquivo, para depois
     * serem analisadas e incluídas na base de conhecimento.
     *
     * @param arquivo caminho do arquivo
     * @throws IOException se não for possível gravar o arquivo
     */
    public void salvarDesconhecidas(String arquivo) throws IOException {
        Files.write(Path.of(arquivo), desconhecidas, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    // Métodos get e set
    public Set<String> getPalavras() { return palavras; }
    public void setPalavras(Set<String> palavras) { this.palavras = palavras; }
    public List<String> getDesconhecidas() { return desconhecidas; }
    public void setDesconhecidas(List<String> desconhecidas) { this.desconhecidas = desconhecidas; }
}
