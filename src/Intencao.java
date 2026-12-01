import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Classe abstrata que representa uma intenção da base de conhecimento:
 * um assunto que o chatbot sabe responder, com suas palavras-chave e respostas.
 * As subclasses definem como a mensagem de resposta é montada (polimorfismo).
 */
public abstract class Intencao {
    private String nome;
    private List<String> palavrasChave;
    private List<String> respostas;

    /**
     * Cria a intenção. As palavras-chave são normalizadas (minúsculas e sem acento)
     * para poderem ser comparadas com os tokens da frase.
     *
     * @param nome nome da intenção
     * @param palavrasChave palavras que ativam a intenção
     * @param respostas respostas possíveis
     */
    public Intencao(String nome, List<String> palavrasChave, List<String> respostas) {
        this.nome = nome;
        this.palavrasChave = new ArrayList<>();
        for (String p : palavrasChave) {
            this.palavrasChave.add(Tokenizador.normalizar(p));
        }
        this.respostas = respostas;
    }

    /**
     * Calcula o percentual de significância da intenção para a frase:
     * a porcentagem dos tokens válidos que aparecem nas palavras-chave da intenção.
     *
     * @param tokens tokens válidos da frase
     * @return pontuação de 0 a 100
     */
    public double calcularPontuacao(List<String> tokens) {
        if (tokens.isEmpty()) {
            return 0;
        }
        int encontrados = 0;
        for (String token : tokens) {
            if (palavrasChave.contains(token)) {
                encontrados++;
            }
        }
        return encontrados * 100.0 / tokens.size();
    }

    /**
     * Sorteia uma das respostas cadastradas para a intenção.
     *
     * @return resposta sorteada
     */
    protected String sortearResposta() {
        return respostas.get(new Random().nextInt(respostas.size()));
    }

    /**
     * Monta a mensagem de resposta ao usuário. Cada subclasse implementa do seu jeito.
     *
     * @return mensagem de resposta
     */
    public abstract String responder();

    // Métodos get e set
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public List<String> getPalavrasChave() { return palavrasChave; }
    public void setPalavrasChave(List<String> palavrasChave) { this.palavrasChave = palavrasChave; }
    public List<String> getRespostas() { return respostas; }
    public void setRespostas(List<String> respostas) { this.respostas = respostas; }

    /** Mostra o nome e as palavras-chave da intenção. */
    @Override
    public String toString() {
        return nome + " " + palavrasChave;
    }
}
