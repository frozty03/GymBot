import java.util.List;

/**
 * Intenção que recomenda um exercício de academia.
 * A resposta traz o nome do exercício e a explicação de como executá-lo.
 */
public class Exercicio extends Intencao {

    /**
     * Cria um exercício.
     *
     * @param nome nome do exercício
     * @param palavrasChave palavras que ativam o exercício
     * @param respostas explicações de como fazer o exercício
     */
    public Exercicio(String nome, List<String> palavrasChave, List<String> respostas) {
        super(nome, palavrasChave, respostas);
    }

    /** Responde com "Recomendo: nome do exercício" e uma das explicações, sorteada. */
    @Override
    public String responder() {
        return "Recomendo: " + getNome() + "\n" + sortearResposta();
    }

    /** Identifica a intenção como exercício. */
    @Override
    public String toString() {
        return "Exercicio: " + super.toString();
    }
}
