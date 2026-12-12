# Batalha Naval — Java Swing

Trabalho da disciplina **Programação Orientada a Objetos I** (BSI, 4º período), com o professor **Leonardo Silva**.

É o jogo Batalha Naval com interface gráfica em **Java Swing**. Ele foi construído a partir do [projeto inicial do professor](https://github.com/leonardo-silva/java-battleship).

## IDE utilizada

**Visual Studio Code** com a extensão **Extension Pack for Java** (Microsoft) e o **JDK 21** (Eclipse Temurin).
Funciona com qualquer JDK a partir da versão 17.

## Como executar

### Pelo terminal

Na pasta raiz do projeto, compile:

```bash
javac -encoding UTF-8 -d bin src/batalhanaval/*.java src/batalhanaval/ui/*.java
```

Depois execute:

```bash
java -cp bin batalhanaval.Main
```

Para escolher o **número máximo de jogadas**, passe o valor como argumento:

```bash
java -cp bin batalhanaval.Main 15
```

Sem o argumento (ou com um valor inválido), o jogo usa **10 jogadas**.

### Pelo VS Code

1. Abra a pasta do projeto no VS Code.
2. Vá em **Run and Debug** (Ctrl+Shift+D).
3. Escolha uma das opções:
   - **Batalha Naval (10 jogadas)**: roda com o valor padrão.
   - **Batalha Naval (escolher nº de jogadas)**: pergunta o número de jogadas antes de abrir.
4. Aperte **F5**.

## Como jogar

1. Ao abrir, escolha o modo: **contra o Bot** ou **dois jogadores** (no mesmo computador, um de cada vez).
2. A tela mostra os tabuleiros dos dois jogadores. As posições começam **escondidas**.
3. Na sua vez, clique numa posição do **tabuleiro do adversário** (o que diz "clique para atirar").
   - **X vermelho**: acertou um navio.
   - **•** (azul escuro): acertou a água.
   - Uma posição já jogada não pode ser escolhida de novo.
4. O jogo termina quando:
   - alguém afunda **todos os navios** do adversário; ou
   - os dois jogadores chegam ao **número máximo de jogadas**. Nesse caso vence quem **acertou mais** compartimentos, e com o mesmo número de acertos é empate.
5. O botão **Novo jogo** começa outra partida.

### Frota de cada jogador (posições sorteadas)

| Navio | Tamanho |
|---|---:|
| Porta-aviões | 5 |
| Navio-tanque | 4 |
| Contratorpedeiro | 3 |
| Submarino | 2 |

## Organização do código

A parte visual fica num pacote separado das regras do jogo:

```text
src/
└── batalhanaval/                 → modelos e regras de negócio
    ├── Main.java                 → lê o nº de jogadas (args), distribui a frota e abre a tela
    ├── Jogo.java                 → turnos, contagem de jogadas, pontuação e fim de jogo
    ├── Jogador.java
    ├── Tabuleiro.java            → navios + quais posições já foram atingidas
    ├── Compartimento.java
    ├── Navio.java                → classe abstrata, mãe dos navios (cria os próprios compartimentos)
    ├── PortaAviao.java
    ├── NavioTanque.java
    ├── Contratorpedeiro.java
    ├── Submarino.java
    ├── Bot.java                  → adversário computador
    └── ui/                       → telas (Java Swing)
        └── InterfaceGrafica.java
```

O `Tabuleiro` guarda numa matriz `boolean[][] atingida` quais posições já foram jogadas. A tela usa essa matriz para mostrar só o que foi atingido e manter o resto escondido.

### Nomes dos componentes Swing

Os componentes seguem os prefixos da planilha de mnemônicos:

| Prefixo | Componente | Exemplo |
|---|---|---|
| `frm` | JFrame | `frmJogo` |
| `pnl` | JPanel | `pnlTabuleiros` |
| `lbl` | JLabel | `lblStatus` |
| `btn` | JButton | `btnNovoJogo`, `btnCelulas1` |

## Integrantes

- Luiz Eduardo
- Luis Henrique
- Herik Willian
