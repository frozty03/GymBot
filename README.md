# GymBot

GymBot é um chatbot de console, escrito em Java puro (sem dependências externas), que recomenda exercícios de academia a partir de frases em português. O usuário diz o músculo que quer treinar, o objetivo ou o lugar onde vai treinar, e o bot responde com o exercício mais adequado e uma explicação de como executá-lo.

```
GymBot: Olá! Pergunte sobre exercícios de academia. Digite 'sair' para encerrar.

Você: quero treinar peito em casa
  [tokens: [peito, casa] | válidos: [peito, casa]]
  [Supino reto: 50%]
  [Flexão de braço: 100%]
  ...
  [escolhida: Exercicio: Flexão de braço [flexao, flexoes, peito, peitoral, triceps, casa, equipamento]]
GymBot: Recomendo: Flexão de braço
Mãos no chão, corpo reto, desça o peito até perto do chão e suba. Pode fazer em casa, sem equipamento.
```

As linhas entre colchetes são um log de depuração: elas mostram os tokens extraídos, a pontuação de cada intenção e qual foi escolhida.

## Como funciona

Cada frase digitada passa por quatro etapas:

1. **Tokenização** (`Tokenizador`): a frase vai para minúsculas, perde acentos e pontuação, é quebrada em palavras e as *stopwords* ("quero", "treinar", "de", "para"...) são descartadas.
   `"Quero treinar PEITO em casa!"` → `[peito, casa]`
2. **Validação no dicionário** (`Dicionario`): o dicionário reúne todas as palavras-chave da base de conhecimento. Os tokens que estão nele são válidos; os outros são guardados como palavras desconhecidas.
3. **Pontuação** (`Intencao.calcularPontuacao`): cada intenção recebe uma nota de 0 a 100, que é o percentual dos tokens válidos presentes nas palavras-chave dela.
   Para `[peito, casa]`, a *Flexão de braço* tem as duas palavras (100%) e o *Supino reto* tem só `peito` (50%).
4. **Resposta** (`Chatbot.responder`): vence a intenção de maior pontuação. Em caso de empate, vence a que aparece primeiro no arquivo da base. Se nenhuma intenção pontuar, o bot pede para o usuário citar um músculo ou objetivo.

Ao digitar `sair`, as palavras desconhecidas da sessão são acrescentadas ao arquivo `dados/desconhecidas.txt`. Elas servem para revisar depois e, se fizer sentido, virar palavras-chave na base.

### Classes

| Classe | Papel |
|---|---|
| `Main` | Laço de conversa no console. Ao encerrar, grava as palavras desconhecidas. |
| `Chatbot` | Carrega a base de conhecimento, monta o dicionário e escolhe a resposta. |
| `Tokenizador` | Normaliza o texto e separa os tokens. |
| `Dicionario` | Valida os tokens e acumula as palavras desconhecidas. |
| `Intencao` | Classe abstrata: nome, palavras-chave, respostas e cálculo da pontuação. |
| `Exercicio` | Intenção que responde com `Recomendo: <exercício>` e a explicação. |
| `Conversa` | Intenção de conversa (saudação, agradecimento, despedida, alerta de dor). Responde com uma frase sorteada. |

`Exercicio` e `Conversa` estendem `Intencao` e sobrescrevem `responder()`. Assim, o `Chatbot` trata todas as intenções da mesma forma e cada tipo monta a própria mensagem.

## Base de conhecimento

O conhecimento do bot fica em `dados/base.txt`, um arquivo de texto com uma intenção por linha:

```
TIPO|nome|palavras-chave|respostas
```

- `TIPO`: `EXERCICIO` ou `CONVERSA`
- `palavras-chave`: separadas por vírgula. Podem ter acento, pois são normalizadas ao carregar.
- `respostas`: separadas por ponto e vírgula. Quando há mais de uma, o bot sorteia.
- Linhas vazias ou iniciadas com `#` são ignoradas.

Exemplo:

```
EXERCICIO|Agachamento|agachamento,agachar,perna,pernas,coxa,gluteo,casa,academia|Pés na largura dos ombros, desça como se fosse sentar e suba. Trabalha pernas e glúteos.
CONVERSA|Agradecimento|obrigado,obrigada,valeu|De nada! Bom treino!;Disponha!
```

Para ensinar algo novo ao bot, basta acrescentar uma linha nesse arquivo. Não é preciso recompilar.

## Como rodar

**Requisito:** JDK 11 ou superior (`java -version` para conferir).

Os caminhos `dados/base.txt` e `dados/desconhecidas.txt` são relativos, então os comandos devem ser executados **a partir da raiz do projeto**.

```bash
# compilar
javac -d out src/*.java

# executar
java -cp out Main
```

Digite suas frases e use `sair` para encerrar.

Também é possível testar sem interação, enviando as frases pela entrada padrão:

```bash
printf 'oi\nquero emagrecer\nestou com dor no joelho\nsair\n' | java -cp out Main
```

### Pela IDE

Abra a pasta do projeto na IDE (IntelliJ IDEA, VS Code, Eclipse...), marque `src` como pasta de código-fonte e execute a classe `Main`. Confira se o *working directory* da configuração de execução é a raiz do projeto. Se não for, o programa não encontra `dados/base.txt`.

## Estrutura

```
.
├── src/                    código-fonte Java
│   ├── Main.java
│   ├── Chatbot.java
│   ├── Tokenizador.java
│   ├── Dicionario.java
│   ├── Intencao.java
│   ├── Exercicio.java
│   └── Conversa.java
└── dados/
    ├── base.txt            base de conhecimento (intenções)
    └── desconhecidas.txt   palavras não reconhecidas, gravadas ao final de cada sessão
```
