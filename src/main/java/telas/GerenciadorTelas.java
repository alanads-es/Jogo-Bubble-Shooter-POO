package telas;

import base.AlertaErro;
import base.Janela;
import bubbleShooter.JogoBubbleShooter;
import fases.*;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.InputStream;
import java.net.URL;

public class GerenciadorTelas {

    private final Stage estagioPrincipal;
    private final Scene cenaPrincipal;
    private final int largura = 800;
    private final int altura = 600;

    private JogoBubbleShooter jogoAtivo;
    private int faseAtiva;

    public GerenciadorTelas(Stage estagioPrincipal) {
        this.estagioPrincipal = estagioPrincipal;
        this.cenaPrincipal = new Scene(new StackPane(), largura, altura);

        estagioPrincipal.setFullScreenExitKeyCombination(KeyCombination.NO_MATCH);
        estagioPrincipal.setFullScreenExitHint("Pressione F11 para sair da tela cheia");
        estagioPrincipal.setOnCloseRequest(e -> salvarPartidaSeAtiva());

        carregarFontes();
        aplicarEstilo(cenaPrincipal);
        estagioPrincipal.setScene(cenaPrincipal);
    }

    private void salvarPartidaSeAtiva() {
        if (jogoAtivo != null && jogoAtivo.isEmAndamento()) {
            ProgressoFases.salvarPartidaEmAndamento(jogoAtivo.exportarEstado(faseAtiva));
        }
    }

    private void carregarFontes() {
        carregarFonte("/fontes/bubblegum-regular.ttf");
        carregarFonte("/fontes/quicksand-regular.ttf");
    }

    private void carregarFonte(String caminho) {
        try (InputStream is = getClass().getResourceAsStream(caminho)) {
            if (is == null || Font.loadFont(is, 20) == null) {
                AlertaErro.exibir(
                        "Aviso de Recurso",
                        "Não foi possível carregar a fonte " + caminho + ". Uma fonte padrão será usada."
                );
            }
        } catch (Exception e) {
            AlertaErro.exibir(
                    "Aviso de Recurso",
                    "Falha ao ler a fonte " + caminho + ". Uma fonte padrão será usada."
            );
        }
    }

    private void aplicarEstilo(Scene cena) {
        URL urlCss = getClass().getResource("/estilos/estilo.css");
        if (urlCss != null) {
            cena.getStylesheets().add(urlCss.toExternalForm());
        } else {
            AlertaErro.exibir(
                    "Aviso de Estilo",
                    "Não foi possível carregar a folha de estilos estilo.css."
            );
        }
    }

    public void alternarTelaCheia() {
        estagioPrincipal.setFullScreen(!estagioPrincipal.isFullScreen());
    }

    private StackPane envolverComEscala(Parent conteudo) {
        StackPane areaFixa = new StackPane(conteudo);
        areaFixa.setPrefSize(largura, altura);
        areaFixa.setMaxSize(largura, altura);

        StackPane raiz = new StackPane(areaFixa);
        raiz.getStyleClass().add("fundo-externo");

        Runnable ajustarEscala = () -> {
            double w = raiz.getWidth();
            double h = raiz.getHeight();
            if (w > 0 && h > 0) {
                double escala = Math.min(w / largura, h / altura);
                areaFixa.setScaleX(escala);
                areaFixa.setScaleY(escala);
            }
        };

        raiz.layoutBoundsProperty().addListener((obs, oldVal, newVal) -> ajustarEscala.run());
        Platform.runLater(ajustarEscala);

        return raiz;
    }

    public void exibirTela(Tela tela) {
        jogoAtivo = null;
        cenaPrincipal.setRoot(envolverComEscala(tela.criarLayout()));
        cenaPrincipal.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.F11) {
                alternarTelaCheia();
            }
        });
    }

    public void mostrarMenu() {
        exibirTela(new TelaMenu(this));
    }

    public void mostrarTelaFases() {
        exibirTela(new TelaFases(this));
    }

    public void mostrarAjuda() {
        exibirTela(new TelaAjuda(this));
    }

    public void mostrarVitoria(int numeroFase, int pontuacao) {
        ProgressoFases.concluirFase(numeroFase, pontuacao);
        exibirTela(new TelaVitoria(this, numeroFase, pontuacao));
    }

    public void mostrarGameOver(int pontuacao) {
        exibirTela(new TelaGameOver(this, pontuacao));
    }

    private Fase criarFasePorNumero(int numeroFase) {
        return switch (numeroFase) {
            case 1 -> new Fase1();
            case 2 -> new Fase2();
            case 3 -> new Fase3();
            case 4 -> new Fase4();
            case 5 -> new Fase5();
            default -> null;
        };
    }

    public void iniciarFase(int numeroFase) {
        Fase fase = criarFasePorNumero(numeroFase);
        if (fase == null || !ProgressoFases.isDesbloqueada(numeroFase)) {
            mostrarTelaFases();
            return;
        }
        ProgressoFases.limparPartidaEmAndamento();
        mostrarJogo(fase, numeroFase, null);
    }

    public void continuarPartidaSalva() {
        EstadoPartida salvo = ProgressoFases.getPartidaEmAndamento();
        if (salvo == null) {
            mostrarTelaFases();
            return;
        }

        Fase fase = criarFasePorNumero(salvo.getNumeroFase());
        if (fase == null || !ProgressoFases.isDesbloqueada(salvo.getNumeroFase())) {
            ProgressoFases.limparPartidaEmAndamento();
            mostrarTelaFases();
            return;
        }

        mostrarJogo(fase, salvo.getNumeroFase(), salvo);
    }

    public void mostrarJogo(Fase fase, int numeroFase) {
        ProgressoFases.limparPartidaEmAndamento();
        mostrarJogo(fase, numeroFase, null);
    }

    private void mostrarJogo(Fase fase, int numeroFase, EstadoPartida estadoSalvo) {
        JogoBubbleShooter jogo = new JogoBubbleShooter(fase, estadoSalvo);
        this.jogoAtivo = jogo;
        this.faseAtiva = numeroFase;

        Janela janela = new Janela(
                jogo,
                largura,
                altura,
                () -> {
                    int pontos = jogo.getPontuacao();
                    ProgressoFases.registrarPontuacao(numeroFase, pontos);
                    mostrarGameOver(pontos);
                },
                () -> mostrarVitoria(numeroFase, jogo.getPontuacao())
        );

        Button btnTrajetoria = new Button("Trajetória: ON");
        btnTrajetoria.setPrefSize(155, 34);
        btnTrajetoria.setFocusTraversable(false);
        btnTrajetoria.getStyleClass().add("botao-hud");
        StackPane.setAlignment(btnTrajetoria, Pos.TOP_RIGHT);
        StackPane.setMargin(btnTrajetoria, new Insets(495, 15, 0, 0));

        btnTrajetoria.setOnAction(e -> {
            jogo.alternarTrajetoria();
            btnTrajetoria.setText(jogo.isMostrarTrajetoria() ? "Trajetória: ON" : "Trajetória: OFF");
        });

        Button btnTrocar = new Button("Trocar [Espaço]");
        btnTrocar.setPrefSize(155, 34);
        btnTrocar.setFocusTraversable(false);
        btnTrocar.getStyleClass().add("botao-hud");
        StackPane.setAlignment(btnTrocar, Pos.TOP_RIGHT);
        StackPane.setMargin(btnTrocar, new Insets(538, 15, 0, 0));
        btnTrocar.setOnAction(e -> jogo.trocarBolhaAtual());

        StackPane areaJogo = new StackPane(janela.getCanvas(), btnTrajetoria, btnTrocar);

        TelaPausa[] refPausa = new TelaPausa[1];
        Runnable alternarPausa = () -> {
            jogo.alternarPausa();
            refPausa[0].setVisible(jogo.isPausado());
            if (!jogo.isPausado()) {
                janela.getCanvas().requestFocus();
            }
        };

        refPausa[0] = new TelaPausa(
                alternarPausa,
                () -> {
                    janela.parar();
                    iniciarFase(numeroFase);
                },
                () -> {
                    janela.parar();
                    salvarPartidaSeAtiva();
                    mostrarMenu();
                }
        );

        StackPane raiz = envolverComEscala(areaJogo);
        raiz.getChildren().add(refPausa[0]);

        cenaPrincipal.setRoot(raiz);
        cenaPrincipal.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                alternarPausa.run();
            } else if (e.getCode() == KeyCode.SPACE) {
                jogo.trocarBolhaAtual();
            } else if (e.getCode() == KeyCode.F11) {
                alternarTelaCheia();
            }
        });

        janela.iniciar();
    }
}