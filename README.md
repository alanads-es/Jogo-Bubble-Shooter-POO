# Bubble Shooter

Projeto da disciplina de **Programação Orientada a Objetos (POO)**: uma versão desktop do clássico Bubble Shooter feita em **Java 21** com **JavaFX**.

## Funcionalidades

* **5 fases com dificuldades diferentes:** Cada fase tem um desenho próprio de bolhas, cenário de fundo e um limite específico de tiros antes que uma nova linha desça no topo.
* **Bolhas especiais (Power-ups):** Além das bolhas comuns, podem aparecer três bolhas especiais no tabuleiro. Elas ativam seus efeitos quando são estouradas em grupos de 3 ou mais da mesma cor:
  * **Bolha Dourada (estrela):** dá +50 pontos extras quando estoura ou cai.
  * **Bolha Explosiva (explosão):** estoura todas as bolhas vizinhas ao redor dela.
  * **Bolha Eliminadora (mira):** elimina todas as bolhas da mesma cor que estiverem no tabuleiro.
* **Mira, troca de bolhas e quedas em cadeia:** Linha guia mostrando a trajetória do disparo (inclusive tabelando nas paredes), opção de trocar a bolha atual pela reserva e verificação automática para derrubar bolhas que ficarem soltas sem ligação com o topo.
* **Salvamento automático (`progresso.json`):** O jogo salva as fases desbloqueadas e o recorde de pontos de cada fase. Se você pausar (`ESC`) e voltar ao menu ou fechar a janela no meio de uma partida, o estado atual do tabuleiro também fica salvo. Basta clicar em **Continuar Fase** na tela de seleção para retomar exatamente de onde parou.
* **Tratamento de erros na interface:** Se o arquivo `progresso.json` estiver corrompido ou alguma fonte/imagem falhar ao carregar, o jogo exibe uma janela de aviso amigável em vez de fechar com erro no terminal.

## Como Configurar e Executar

### Pré-requisitos

* **Java JDK 21** ou superior instalado.
* **Apache Maven 3.8+** (necessário apenas se você quiser compilar o código ou gerar o `.jar` novamente).

### 1. Executando direto pelo `.jar` (mais rápido)

O repositório já traz o `bubble-shooter.jar` pronto para rodar com as dependências do JavaFX incluídas. Abra o terminal na pasta raiz do projeto e execute:

```bash
java -jar bubble-shooter.jar
```

> Execute o comando a partir da pasta raiz do projeto para que o jogo leia e salve o arquivo `progresso.json` no lugar certo.

### 2. Compilando e rodando via Maven

Para compilar o código-fonte e abrir o jogo pelo Maven:

```bash
mvn clean javafx:run
```

Para gerar um novo `.jar` executável (`target/bubble-shooter.jar`):

```bash
mvn clean package
```

### 3. Abrindo em uma IDE (IntelliJ IDEA, Eclipse ou VS Code)

1. Importe a pasta do projeto como um projeto **Maven** existente (`pom.xml`).
2. Aguarde o Maven baixar as dependências do JavaFX (`21.0.5`).
3. Execute a classe **`Launcher`** (`src/main/java/Launcher.java`).

## Controles

| Ação | Controle |
| :--- | :--- |
| **Mirar** | Mover o mouse |
| **Disparar bolha** | Clique esquerdo do mouse |
| **Trocar bolha atual pela reserva** | Tecla `Espaço`, clique direito ou clique sobre o lançador |
| **Pausar / Despausar** | Tecla `ESC` |
| **Tela cheia** | Tecla `F11` |

## Estrutura do Projeto

Dividimos o código em cinco pacotes para separar a lógica do tabuleiro, as bolhas, as fases e as telas em JavaFX:

```text
Jogo-Bubble-Shooter-POO/
├── src/main/
│   ├── java/
│   │   ├── Launcher.java                # Classe de entrada para execução via JAR
│   │   ├── Main.java                    # Inicialização da janela JavaFX
│   │   ├── base/                        # Loop do jogo (AnimationTimer), janela e alertas de erro
│   │   ├── bolhas/                      # Hierarquia de bolhas, power-ups, fábrica e paleta de cores
│   │   ├── bubbleShooter/               # Tabuleiro, mira, busca de conexões, seletor e pontuação
│   │   ├── fases/                       # Interface Fase, fases 1 a 5, montador e persistência JSON
│   │   └── telas/                       # Telas da interface e gerenciador de navegação
│   └── resources/
│       ├── estilos/estilo.css           # Estilos dos botões e telas
│       ├── fontes/                      # Fontes customizadas (.ttf)
│       └── imagens/                     # Planos de fundo das telas e das fases
├── screenshots/                         # Prints do jogo em execução
├── bubble-shooter.jar                   # Executável empacotado
├── progresso.json                       # Arquivo de save (fases, recordes e partida em andamento)
└── pom.xml                              # Dependências e build Maven
```

### Diagrama de Classes

```mermaid
classDiagram
  class Jogo {
    <<abstract>>
    +inicializar(largura, altura)
    +atualizar()*
    +desenhar(gc)*
    +isGameOver()* boolean
    +isVitoria()* boolean
  }

  class JogoBubbleShooter {
    -Fase faseAtual
    -Tabuleiro tabuleiro
    -Projetil projetil
    -Mira mira
    -SeletorBolhas seletorBolhas
    +exportarEstado(numeroFase) EstadoPartida
    +alternarPausa()
    +trocarBolhaAtual()
  }

  class Tabuleiro {
    -Bolha[][] grade
    -Pontuacao pontuacao
    +encaixarProjetil(projetil) boolean
    +descerNovaLinha(linhaDerrota) boolean
    +exportarGrade() String[]
    +restaurarEstado(estado, largura, raio, inicioY)
  }

  class Bolha {
    -double x
    -double y
    -double raio
    -Color cor
    +desenhar(gc)
    +aplicarEfeito(bolhas, vizinhas) List~Bolha~
    +getBonusPontos() int
    +getCodigoTipo() char
  }

  class Projetil
  class BolhaDourada {
    +getBonusPontos() int
    +getCodigoTipo() char
  }
  class BolhaExplosiva {
    +aplicarEfeito(bolhas, vizinhas) List~Bolha~
    +getCodigoTipo() char
  }
  class BolhaEliminadora {
    +aplicarEfeito(bolhas, vizinhas) List~Bolha~
    +getCodigoTipo() char
  }

  class CriarBolhas {
    +criarAleatoria(x, y, raio, velX, velY)$ Bolha
    +criarPorCodigo(tipo, cor, x, y, raio)$ Bolha
  }

  class Fase {
    <<interface>>
    +getNome() String
    +getCaminhoImagemFundo() String
    +getTirosParaDescer() int
    +montarTabuleiro(tabuleiro, larguraTela)
  }

  class Fase1
  class Fase2
  class Fase3
  class Fase4
  class Fase5

  class ProgressoFases {
    +concluirFase(numeroFase, pontuacao)$
    +salvarPartidaEmAndamento(estado)$+getPartidaEmAndamento()$ EstadoPartida
  }

  class EstadoPartida {
    -int numeroFase
    -int pontuacao
    -int contadorTiros
    -String[] linhasGrade
  }

  class Tela {
    <<interface>>
    +criarLayout() Parent
  }

  class GerenciadorTelas {
    +mostrarMenu()
    +mostrarTelaFases()
    +continuarPartidaSalva()
    +mostrarJogo(fase, numeroFase)
  }

  Jogo <|-- JogoBubbleShooter
  JogoBubbleShooter *-- Tabuleiro
  JogoBubbleShooter *-- Projetil
  JogoBubbleShooter --> Fase
  JogoBubbleShooter ..> EstadoPartida

  Tabuleiro o-- Bolha
  Tabuleiro *-- Pontuacao
  Tabuleiro ..> CriarBolhas

  Bolha <|-- Projetil
  Bolha <|-- BolhaDourada
  Bolha <|-- BolhaExplosiva
  Bolha <|-- BolhaEliminadora
  CriarBolhas ..> Bolha

  Fase <|.. Fase1
  Fase <|.. Fase2
  Fase <|.. Fase3
  Fase <|.. Fase4
  Fase <|.. Fase5

  ProgressoFases o-- EstadoPartida
  GerenciadorTelas --> Tela
  GerenciadorTelas --> JogoBubbleShooter
  GerenciadorTelas ..> ProgressoFases
```

## Capturas de Tela

| Menu Principal | Seleção de Fases |
| :---: | :---: |
| ![Menu Principal](./screenshots/menu.png) | ![Seleção de Fases](./screenshots/fases.png) |

| Partida em Andamento | Tela de Derrota |
| :---: | :---: |
| ![Partida em Andamento](./screenshots/jogo.png) | ![Tela de Derrota](./screenshots/derrota.png) |