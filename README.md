# ⚓ Batalha Naval

Um jogo de Batalha Naval desenvolvido em Java, utilizando interface gráfica com Swing.

O projeto oferece dois modos de jogo:
- **Jogador vs Bot:** enfrente o computador.
- **Dois jogadores:** jogue com outra pessoa no mesmo computador.

## 🚢 Frota de embarcações

O jogo utiliza quatro tipos de embarcações:

| Embarcação | Tamanho |
|---|---:|
| Porta-avião | 5 espaços |
| Navio-tanque | 4 espaços |
| Contratorpedeiro | 3 espaços |
| Submarino | 2 espaços |

Os navios são posicionados aleatoriamente no tabuleiro.

## 💻 Requisitos

Para executar o jogo, você precisa de:

- Computador com Windows, Linux ou macOS.
- Java JDK 8 ou superior instalado.
- Terminal ou prompt de comando.
- Ambiente gráfico para abrir a interface Swing.

## 📥 Como baixar o jogo

1. Acesse o repositório deste projeto no GitHub.
2. Clique no botão **Code**.
3. Selecione **Download ZIP**.
4. Extraia o arquivo ZIP em uma pasta do computador.
5. Abra a pasta extraída.

## ☕ Como instalar o Java

Caso ainda não tenha Java instalado:

1. Acesse https://www.oracle.com/java/technologies/downloads/
2. Baixe e instale o JDK compatível com seu sistema operacional.
3. Abra o terminal e execute:

```bash
java -version
```

Depois, verifique o compilador:

```bash
javac -version
```

Se os dois comandos apresentarem suas respectivas versões, o Java está pronto para uso.

## ▶️ Como executar o jogo

Após baixar e extrair o projeto:

**1. Abra o terminal dentro da pasta principal do projeto.**

**2. Entre na pasta Jogo:**

```bash
cd Jogo
```

**3. Compile os arquivos Java:**

```bash
javac *.java
```

**4. Execute o jogo:**

```bash
java Main
```

Pronto! A tela inicial será aberta e você poderá escolher o modo de jogo.

## 🎮 Como jogar

### Jogador contra Bot

- Escolha a opção Jogar contra Bot.
- Clique nas casas do tabuleiro para realizar disparos.
- Vermelho representa um acerto.
- Azul representa água.
- O Bot realiza seus próprios disparos automaticamente.
- Vence quem acertar todas as partes dos navios adversários.

### Dois jogadores

- Escolha a opção Dois jogadores.
- Os participantes utilizam o mesmo computador.
- Os jogadores alternam os turnos.
- Cada jogador tenta localizar e acertar as embarcações adversárias.

## 🛠️ Tecnologias utilizadas

- Java
- Java Swing
- Programação Orientada a Objetos (POO)
- Matrizes e estruturas de dados
- Herança e encapsulamento

## 📂 Estrutura do projeto

```text
Batalha-Naval-JAVA/
│
├── .vscode/
│
├── Jogo/
│   ├── Bot.java
│   ├── Compartimento.java
│   ├── Contratorpedeiro.java
│   ├── InterfaceGrafica.java
│   ├── Jogador.java
│   ├── Jogo.java
│   ├── Main.java
│   ├── Navio.java
│   ├── NavioTanque.java
│   ├── PortaAviao.java
│   ├── Submarino.java
│   └── Tabuleiro.java
│
├── .gitignore
└── README.md
```

## 👨‍💻 Desenvolvedor

**Luiz Eduardo**

Projeto desenvolvido para fins acadêmicos e de aprendizagem em programação Java.

---

**Divirta-se e boa batalha! ⚓**