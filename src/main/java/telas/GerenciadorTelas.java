package telas;

import base.Janela;
import bubbleShooter.JogoBubbleShooter;
import fases.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.InputStream;
import java.net.URL;

public class GerenciadorTelas {

    private final Stage estagioPrincipal;
    private final int largura = 800;
    private final int altura = 600;

    public GerenciadorTelas(Stage estagioPrincipal) {
        this.estagioPrincipal = estagioPrincipal;
        carregarFontes();
    }

    private void carregarFontes() {
        carregarFonte("/fontes/bubblegum-regular.ttf");
        carregarFonte("/fontes/quicksand-regular.ttf");
    }

    private void carregarFonte(String caminho) {
        try (InputStream is = getClass().getResourceAsStream(caminho)) {
            if (is != null) {
                Font.loadFont(is, 20);
            }
        } catch (Exception e) {
            System.err.println("Erro ao carregar fonte " + caminho + ": " + e.getMessage());
        }
    }

    private void aplicarEstilo(Scene cena) {
        URL urlCss = getClass().getResource("/estilos/estilo.css");
        if (urlCss != null) {
            cena.getStylesheets().add(urlCss.toExternalForm());
        } else {
            System.err.println("Aviso: Arquivo /estilos/estilo.css não encontrado.");
        }
    }

    public void exibirTela(Tela tela) {
        Scene cena = tela.criarCena(largura, altura);
        aplicarEstilo(cena);
        estagioPrincipal.setScene(cena);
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

    public void mostrarVitoria(int numeroFase) {
        ProgressoFases.concluirFase(numeroFase);
        exibirTela(new TelaVitoria(this, numeroFase));
    }

    public void mostrarGameOver(int pontuacao) {
        exibirTela(new TelaGameOver(this, pontuacao));
    }

    public void iniciarFase(int numeroFase) {
        if (!ProgressoFases.isDesbloqueada(numeroFase)) {
            mostrarTelaFases();
            return;
        }

        switch (numeroFase) {
            case 1 -> mostrarJogo(new Fase1(), 1);
            case 2 -> mostrarJogo(new Fase2(), 2);
            case 3 -> mostrarJogo(new Fase3(), 3);
            case 4 -> mostrarJogo(new Fase4(), 4);
            case 5 -> mostrarJogo(new Fase5(), 5);
            default -> mostrarTelaFases();
        }
    }

    public void mostrarJogo(Fase fase, int numeroFase) {
        JogoBubbleShooter jogo = new JogoBubbleShooter(fase);

        Janela janela = new Janela(
                jogo,
                largura,
                altura,
                () -> mostrarGameOver(0),
                () -> mostrarVitoria(numeroFase)
        );

        StackPane raiz = new StackPane(janela.getCanvas());

        // Botão de alternar linha de trajetória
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

        // Botão de trocar a bolha atual
        Button btnTrocar = new Button("Trocar [Espaço]");
        btnTrocar.setPrefSize(155, 34);
        btnTrocar.setFocusTraversable(false);
        btnTrocar.getStyleClass().add("botao-hud");
        StackPane.setAlignment(btnTrocar, Pos.TOP_RIGHT);
        StackPane.setMargin(btnTrocar, new Insets(538, 15, 0, 0));
        btnTrocar.setOnAction(e -> jogo.trocarBolhaAtual());

        // Sobreposição de Pausa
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
                    mostrarMenu();
                }
        );

        raiz.getChildren().addAll(btnTrajetoria, btnTrocar, refPausa[0]);

        Scene cenaJogo = new Scene(raiz, largura, altura);
        cenaJogo.addEventFilter(KeyEvent.KEY_PRESSED, e -> {
            if (e.getCode() == KeyCode.ESCAPE) {
                alternarPausa.run();
                e.consume();
            } else if (e.getCode() == KeyCode.SPACE) {
                jogo.trocarBolhaAtual();
                e.consume();
            }
        });

        aplicarEstilo(cenaJogo);
        estagioPrincipal.setScene(cenaJogo);
        janela.iniciar();
    }
}