# Batalha Naval

Projeto desenvolvido como trabalho acadêmico da disciplina de **Programação Orientada a Objetos (POO)**, ministrada pelo professor **Leonardo**.

O objetivo do trabalho é desenvolver uma versão do jogo Batalha Naval utilizando a linguagem Java, aplicando na prática os conceitos estudados durante a disciplina, como classes, objetos, atributos, métodos, encapsulamento e herança.

O jogo conta com uma interface gráfica desenvolvida com Java Swing e permite partidas contra o computador ou entre dois jogadores.

## Sobre o jogo

O Batalha Naval é um jogo de estratégia em que os participantes precisam localizar e acertar as embarcações posicionadas no tabuleiro adversário.

As posições dos navios são distribuídas aleatoriamente no início de cada partida. O jogador realiza disparos escolhendo as coordenadas do tabuleiro, tentando acertar todas as partes da frota adversária.

### Embarcações utilizadas

A frota segue o modelo proposto no projeto de referência, com quatro tipos de embarcações:

| Embarcação | Tamanho |
|---|---:|
| Porta-avião | 5 espaços |
| Navio-tanque | 4 espaços |
| Contratorpedeiro | 3 espaços |
| Submarino | 2 espaços |

### Modos de jogo

- **Jogador contra Bot:** o jogador enfrenta o computador, que realiza disparos automaticamente.
- **Dois jogadores:** duas pessoas jogam no mesmo computador, alternando suas jogadas.

## Tecnologias utilizadas

- Java
- Java Swing para a interface gráfica
- Programação Orientada a Objetos

## Como executar

Para jogar, é necessário ter o **Java JDK** instalado no computador.

### 1. Baixar o projeto

1. Acesse o repositório no GitHub.
2. Clique em **Code**.
3. Selecione **Download ZIP**.
4. Extraia os arquivos baixados.

### 2. Verificar a instalação do Java

Abra o terminal e execute:

```bash
java -version
```

Também é necessário verificar se o compilador está instalado:

```bash
javac -version
```

### 3. Executar o jogo

Abra o terminal dentro da pasta do projeto e entre na pasta `Jogo`:

```bash
cd Jogo
```

Compile os arquivos:

```bash
javac *.java
```

Depois, inicie o jogo:

```bash
java Main
```

A interface gráfica será aberta e será possível escolher o modo de jogo.

## Estrutura do projeto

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

## Integrantes

- Luiz Eduardo
- Luis Henrique
- Herik Willian

**Disciplina:** Programação Orientada a Objetos (POO)  
**Professor:** Leonardo

---

Trabalho acadêmico desenvolvido para colocar em prática os conceitos de Programação Orientada a Objetos por meio da construção de um jogo em Java.