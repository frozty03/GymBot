import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Estrutura de tratamento e seleção das respostas.
 * Carrega a base de conhecimento do arquivo, monta o dicionário e, para cada frase,
 * escolhe a intenção de maior pontuação para formular a mensagem ao usuário.
 */
public class Chatbot {
    private List<Intencao> base = new ArrayList<>();
    private Tokenizador tokenizador = new Tokenizador();
    private Dicionario dicionario = new Dicionario();

    /**
     * Lê a base de conhecimento. Cada linha tem o formato TIPO|nome|palavras-chave|respostas
     * (palavras-chave separadas por vírgula e respostas por ponto e vírgula).
     * Linhas vazias ou que começam com # são ignoradas.
     * As palavras-chave de todas as intenções formam o dicionário.
     *
     * @param arquivo caminho do arquivo da base de conhecimento
     * @throws IOException se o arquivo não puder ser lido
     */
    public Chatbot(String arquivo) throws IOException {
        for (String linha : Files.readAllLines(Path.of(arquivo), StandardCharsets.UTF_8)) {
            if (linha.isBlank() || linha.startsWith("#")) {
                continue;
            }
            String[] campos = linha.split("\\|");
            List<String> palavras = Arrays.asList(campos[2].split(","));
            List<String> respostas = Arrays.asList(campos[3].split(";"));
            Intencao intencao;
            if (campos[0].equals("EXERCICIO")) {
                intencao = new Exercicio(campos[1], palavras, respostas);
            } else {
                intencao = new Conversa(campos[1], palavras, respostas);
            }
            base.add(intencao);
            dicionario.adicionar(intencao.getPalavrasChave());
        }
    }

    /**
     * Trata a frase do usuário e devolve a mensagem de resposta:
     * separa os tokens, valida os tokens no dicionário, calcula a pontuação
     * de cada intenção com os tokens válidos e responde com a de maior pontuação
     * (no empate, vence a que aparece primeiro no arquivo).
     * Se nenhuma intenção pontuar, devolve uma mensagem padrão.
     *
     * @param frase frase digitada pelo usuário
     * @return mensagem para o usuário
     */
    public String responder(String frase) {
        List<String> tokens = tokenizador.separar(frase);
        List<String> validos = dicionario.validar(tokens);
        System.out.println("  [tokens: " + tokens + " | válidos: " + validos + "]");

        Intencao melhor = null;
        double maiorPontuacao = 0;
        for (Intencao intencao : base) {
            double pontuacao = intencao.calcularPontuacao(validos);
            if (pontuacao > 0) {
                System.out.printf("  [%s: %.0f%%]%n", intencao.getNome(), pontuacao);
            }
            if (pontuacao > maiorPontuacao) {
                maiorPontuacao = pontuacao;
                melhor = intencao;
            }
        }

        if (melhor == null) {
            return "Não entendi. Fale um músculo (peito, costas, perna...) ou um objetivo (emagrecer).";
        }
        System.out.println("  [escolhida: " + melhor + "]");
        return melhor.responder();
    }

    // Métodos get e set
    public List<Intencao> getBase() { return base; }
    public void setBase(List<Intencao> base) { this.base = base; }
    public Dicionario getDicionario() { return dicionario; }
    public void setDicionario(Dicionario dicionario) { this.dicionario = dicionario; }
}
