import java.util.List;

/**
 * Intenção de conversa: saudação, agradecimento, despedida e o alerta de dor.
 * A resposta é apenas uma das frases cadastradas, sorteada.
 */
public class Conversa extends Intencao {

    /**
     * Cria uma intenção de conversa.
     *
     * @param nome nome da intenção
     * @param palavrasChave palavras que ativam a intenção
     * @param respostas frases de resposta
     */
    public Conversa(String nome, List<String> palavrasChave, List<String> respostas) {
        super(nome, palavrasChave, respostas);
    }

    /** Responde com uma das frases cadastradas, sorteada. */
    @Override
    public String responder() {
        return sortearResposta();
    }

    /** Identifica a intenção como conversa. */
    @Override
    public String toString() {
        return "Conversa: " + super.toString();
    }
}
