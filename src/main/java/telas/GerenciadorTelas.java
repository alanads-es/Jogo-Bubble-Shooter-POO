package telas;

import base.Janela;
import bubbleShooter.JogoBubbleShooter;
import fases.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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
                Font fonte = Font.loadFont(is, 20);
                if (fonte != null) {
                    System.out.println("Fonte carregada: " + caminho + " -> Use no CSS: \"" + fonte.getFamily() + "\"");
                }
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

    public void mostrarMenu() {
        TelaMenu menu = new TelaMenu(this);
        Scene cena = menu.criarCena(largura, altura);
        aplicarEstilo(cena);
        estagioPrincipal.setScene(cena);
    }

    public void mostrarTelaFases() {
        TelaFases telaFases = new TelaFases(this);
        Scene cena = telaFases.criarCena(largura, altura);
        aplicarEstilo(cena);
        estagioPrincipal.setScene(cena);
    }

    public void iniciarFase(int numeroFase) {
        if (!ProgressoFases.isDesbloqueada(numeroFase)) {
            mostrarTelaFases();
            return;
        }

        switch (numeroFase) {
            case 1:
                mostrarJogo(new Fase1(), 1);
                break;
            case 2:
                mostrarJogo(new Fase2(), 2);
                break;
            case 3:
                mostrarJogo(new Fase3(), 3);
                break;
            case 4:
                mostrarJogo(new Fase4(), 4);
                break;
            case 5:
                mostrarJogo(new Fase5(), 5);
                break;
            default:
                mostrarTelaFases();
                break;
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

        Button btnTrajetoria = new Button("Trajetória: ON");
        btnTrajetoria.setPrefSize(145, 35);
        btnTrajetoria.getStyleClass().add("botao-hud");
        StackPane.setAlignment(btnTrajetoria, Pos.TOP_RIGHT);
        StackPane.setMargin(btnTrajetoria, new Insets(500, 15, 0, 0));

        btnTrajetoria.setOnAction(e -> {
            jogo.alternarTrajetoria();
            btnTrajetoria.setText(jogo.isMostrarTrajetoria() ? "Trajetória: ON" : "Trajetória: OFF");
            janela.getCanvas().requestFocus();
        });

        TelaPausa[] refPausa = new TelaPausa[1];
        Runnable alternar = () -> {
            jogo.alternarPausa();
            refPausa[0].setVisible(jogo.isPausado());
            if (!jogo.isPausado()) janela.getCanvas().requestFocus();
        };

        refPausa[0] = new TelaPausa(
                alternar,
                () -> { janela.parar(); iniciarFase(numeroFase); },
                () -> { janela.parar(); mostrarMenu(); }
        );

        raiz.getChildren().addAll(btnTrajetoria, refPausa[0]);

        Scene cenaJogo = new Scene(raiz, largura, altura);
        cenaJogo.setOnKeyPressed(e -> {
            if (e.getCode() == javafx.scene.input.KeyCode.ESCAPE) {
                alternar.run();
            }
        });

        aplicarEstilo(cenaJogo);
        estagioPrincipal.setScene(cenaJogo);
        janela.iniciar();
    }

    public void mostrarVitoria(int numeroFase) {
        ProgressoFases.concluirFase(numeroFase);
        TelaVitoria tela = new TelaVitoria(this, numeroFase);
        Scene cena = tela.criarCena(largura, altura);
        aplicarEstilo(cena);
        estagioPrincipal.setScene(cena);
    }

    public void mostrarGameOver(int pontuacao) {
        TelaGameOver gameOver = new TelaGameOver(this);
        Scene cena = gameOver.criarCena(largura, altura, pontuacao);
        aplicarEstilo(cena);
        estagioPrincipal.setScene(cena);
    }

    public void mostrarAjuda() {
        TelaAjuda telaAjuda = new TelaAjuda(this);
        Scene cena = telaAjuda.criarCena(largura, altura);
        aplicarEstilo(cena);
        estagioPrincipal.setScene(cena);
    }
}