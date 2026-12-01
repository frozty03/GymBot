import java.io.IOException;
import java.util.Scanner;

/**
 * Programa principal do GymBot.
 * Carrega a base de conhecimento, conversa com o usuário até ele digitar "sair"
 * e, no final, salva as palavras desconhecidas para aprendizagem futura.
 */
public class Main {

    /**
     * Inicia a conversa no console.
     *
     * @param args não utilizado
     * @throws IOException se houver erro ao ler a base ou ao salvar as palavras desconhecidas
     */
    public static void main(String[] args) throws IOException {
        Chatbot bot = new Chatbot("dados/base.txt");
        System.out.println("GymBot: Olá! Pergunte sobre exercícios de academia. Digite 'sair' para encerrar.");

        try (Scanner sc = new Scanner(System.in)) {
            while (true) {
                System.out.print("\nVocê: ");
                if (!sc.hasNextLine()) {
                    break;
                }
                String frase = sc.nextLine();
                if (frase.trim().equalsIgnoreCase("sair")) {
                    break;
                }
                System.out.println("GymBot: " + bot.responder(frase));
            }
        }
        bot.getDicionario().salvarDesconhecidas("dados/desconhecidas.txt");
        System.out.println("GymBot: Até mais! Bom treino!");
    }
}
