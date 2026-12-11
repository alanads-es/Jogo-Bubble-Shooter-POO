# Bubble Shooter

Jogo desktop estilo Bubble Shooter desenvolvido em Java com JavaFX para a disciplina de Programação Orientada a Objetos (POO). O objetivo é limpar todas as bolhas do tabuleiro formando grupos de 3 ou mais da mesma cor antes que elas ultrapassem a linha vermelha na parte inferior da tela.

## Funcionalidades

- **5 fases com layouts diferentes:** cada fase possui uma disposição própria de bolhas e cenário de fundo exclusivo, sendo desbloqueada conforme o jogador avança.
- **Mira e troca de bolhas:** linha guia pontilhada que calcula o ricochete nas paredes laterais (pode ser ligada ou desligada durante a partida) e sistema de troca entre a bolha atual e a próxima bolha reserva.
- **Agrupamento e queda por gravidade:** ao encaixar uma bolha, o jogo verifica conexões da mesma cor (mínimo de 3) para estourá-las e derruba qualquer bolha que tenha ficado isolada sem ligação com o topo.
- **Descida automática de linhas:** a cada 6 disparos realizados, uma nova linha de bolhas é inserida no topo, empurrando o restante para baixo.
- **Pontuação e salvamento em JSON:** cada bolha estourada vale 10 pontos e cada bolha derrubada vale 20 pontos. O progresso das fases desbloqueadas, os recordes individuais e a pontuação total ficam salvos no arquivo `progresso.json`.
- **Interface e navegação:** menu inicial, tela de seleção de fases (com opção de resetar o progresso), tela de ajuda, menu de pausa (`ESC`), reinício rápido e suporte a tela cheia (`F11`) com ajuste proporcional da janela.

## Controles

| Ação | Comando |
| :--- | :--- |
| Mirar | Mover o mouse |
| Atirar bolha | Clique esquerdo do mouse |
| Trocar bolha atual pela reserva | `Espaço`, clique direito ou clicar sobre as bolhas do lançador |
| Pausar / Retomar | `ESC` |
| Tela cheia | `F11` |

## Como executar

### Requisitos
- **Java JDK 21** (ou superior) instalado.
- **Maven** (apenas caso queira recompilar o código-fonte).

### 1. Executando pelo JAR (recomendado)
O repositório já possui o arquivo `bubble-shooter.jar` empacotado com as dependências do JavaFX. Certifique-se de rodar o comando na mesma pasta onde está o arquivo `progresso.json`:

```bash
java -jar bubble-shooter.jar
```

### 2. Compilando pelo código-fonte
Se quiser gerar o executável novamente a partir do código:

```bash
mvn clean package
java -jar target/bubble-shooter.jar
```

## Estrutura do Projeto

O código foi dividido em pacotes para separar o loop genérico de jogo, as regras do Bubble Shooter, a configuração das fases e as telas da interface:

```text
Jogo-Bubble-Shooter-POO/
├── src/main/java/
│   ├── Launcher.java          # Classe inicial para execução do Fat JAR
│   ├── Main.java              # Inicialização da janela JavaFX
│   ├── base/                  # Loop de animação (Janela), classe abstrata Jogo e AlertaErro
│   ├── bubbleShooter/         # Lógica da partida, tabuleiro, física, mira, seletor e pontuação
│   ├── fases/                 # Interface Fase, Fase1..Fase5, MontadorFase e ProgressoFases (JSON)
│   └── telas/                 # GerenciadorTelas e implementação das telas do jogo
├── src/main/resources/
│   ├── estilos/               # Arquivo CSS da interface (estilo.css)
│   ├── fontes/                # Fontes customizadas usadas nos textos e HUD
│   └── imagens/               # Imagens de fundo das telas e das 5 fases
├── screenshots/               # Capturas de tela do jogo em funcionamento
├── bubble-shooter.jar         # Executável pronto para rodar
├── progresso.json             # Dados de fases desbloqueadas e recordes
└── pom.xml                    # Dependências e configuração do Maven Shade Plugin
```

## Diagrama de Classes

```mermaid
classDiagram
    class Main {
        +start(Stage)
        +main(String[])
    }
    class GerenciadorTelas {
        -Stage estagioPrincipal
        -Scene cenaPrincipal
        +exibirTela(Tela)
        +mostrarMenu()
        +mostrarTelaFases()
        +mostrarJogo(Fase, int)
    }
    class Tela {
        <<interface>>
        +criarLayout() Parent
    }
    class Janela {
        -Canvas canvas
        -AnimationTimer timer
        -Jogo jogo
        +iniciar()
        +parar()
    }
    class Jogo {
        <<abstract>>
        +atualizar()*
        +desenhar(GraphicsContext)*
        +isGameOver()* boolean
    }
    class JogoBubbleShooter {
        -Tabuleiro tabuleiro
        -Mira mira
        -SeletorBolhas seletorBolhas
        -CenarioJogo cenario
        -Projetil projetil
        +atualizar()
        +desenhar(GraphicsContext)
    }
    class Bolha {
        -double x, y, raio
        -Color cor
        +mover()
        +desenhar(GraphicsContext)
    }
    class Projetil
    class Tabuleiro {
        -Bolha[][] grade
        -Pontuacao pontuacao
        +encaixarProjetil(Bolha) boolean
        +descerNovaLinha(double) boolean
    }
    class Fase {
        <<interface>>
        +montarTabuleiro(Tabuleiro, int)
        +getNome() String
    }
    class ProgressoFases {
        +isDesbloqueada(int) boolean
        +concluirFase(int, int)
        +registrarPontuacao(int, int)
    }

    Main --> GerenciadorTelas
    GerenciadorTelas --> Tela
    GerenciadorTelas --> Janela
    GerenciadorTelas --> ProgressoFases
    Janela --> Jogo
    Jogo <|-- JogoBubbleShooter
    Bolha <|-- Projetil
    JogoBubbleShooter *-- Tabuleiro
    JogoBubbleShooter *-- Mira
    JogoBubbleShooter *-- SeletorBolhas
    JogoBubbleShooter *-- CenarioJogo
    JogoBubbleShooter --> Projetil
    JogoBubbleShooter --> Fase
    Tabuleiro o-- Bolha
    Tabuleiro *-- Pontuacao
```

## Capturas de Tela

As imagens da interface gráfica em execução estão disponíveis na pasta `screenshots/` deste repositório:

| Menu Principal | Seleção de Fases |
| :---: | :---: |
| ![Menu Principal](./screenshots/menu.png) | ![Seleção de Fases](./screenshots/fases.png) |

| Partida em Andamento | Tela de Derrota |
| :---: | :---: |
| ![Partida em Andamento](./screenshots/jogo.png) | ![Tela de Derrota](./screenshots/derrota.png) |