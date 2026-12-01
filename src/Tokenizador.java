import java.util.ArrayList;
import java.util.List;

/**
 * Classe base para a separação dos tokens.
 * Transforma a frase digitada pelo usuário em uma lista de palavras (tokens)
 * em minúsculas, sem acento e sem pontuação, descartando as stopwords.
 */
public class Tokenizador {
    private static final String COM_ACENTO = "áàâãäéèêëíìîïóòôõöúùûüç";
    private static final String SEM_ACENTO = "aaaaaeeeeiiiiooooouuuuc";

    /** Palavras muito comuns que não ajudam a identificar o assunto da frase. */
    private static final List<String> STOPWORDS = List.of(
            "a", "o", "as", "os", "um", "uma", "de", "da", "do", "das", "dos", "em", "no", "na",
            "para", "pra", "com", "e", "que", "eu", "me", "meu", "minha", "quero", "fazer", "treinar",
            "como", "qual", "quais", "exercicio", "exercicios", "estou", "tenho", "sem");

    /**
     * Normaliza um texto: passa para minúsculas, troca cada letra acentuada
     * pela letra sem acento e troca tudo que não for letra ou número por espaço.
     *
     * @param texto texto original
     * @return texto normalizado
     */
    public static String normalizar(String texto) {
        String resultado = "";
        for (char c : texto.toLowerCase().toCharArray()) {
            int posicao = COM_ACENTO.indexOf(c);
            if (posicao >= 0) {
                c = SEM_ACENTO.charAt(posicao);
            }
            if ((c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')) {
                resultado += c;
            } else {
                resultado += ' ';
            }
        }
        return resultado.trim();
    }

    /**
     * Separa a frase em tokens: normaliza o texto, quebra nos espaços
     * e descarta as palavras vazias e as stopwords.
     *
     * @param frase frase digitada pelo usuário
     * @return lista de tokens da frase
     */
    public List<String> separar(String frase) {
        List<String> tokens = new ArrayList<>();
        for (String palavra : normalizar(frase).split(" ")) {
            if (!palavra.isEmpty() && !STOPWORDS.contains(palavra)) {
                tokens.add(palavra);
            }
        }
        return tokens;
    }
}
