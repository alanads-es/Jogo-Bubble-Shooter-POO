package telas;

import base.Janela;
import fases.Fase;
import bubbleShooter.JogoBubbleShooter;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;

public class GerenciadorTelas {

    private final Stage estagioPrincipal;
    private final int largura = 800;
    private final int altura = 600;

    public GerenciadorTelas(Stage estagioPrincipal) {
        this.estagioPrincipal = estagioPrincipal;
    }

    public void mostrarMenu() {
        TelaMenu menu = new TelaMenu(this);
        estagioPrincipal.setScene(menu.criarCena(largura, altura));
    }

    public void mostrarJogo(Fase fase) {
        JogoBubbleShooter jogo = new JogoBubbleShooter(fase);

        Janela janela = new Janela(jogo, largura, altura, () -> {
            mostrarGameOver(0);
        });


        StackPane raiz = new StackPane(janela.getCanvas());

        Button btnTrajetoria = new Button("Trajetória: ON");

        btnTrajetoria.setPrefSize(145, 35);

        StackPane.setAlignment(btnTrajetoria, Pos.TOP_RIGHT);
        StackPane.setMargin(btnTrajetoria, new Insets(500, 15, 0, 0));

        btnTrajetoria.setOnAction(e -> {

            jogo.alternarTrajetoria();

            if (jogo.isMostrarTrajetoria()) {
                btnTrajetoria.setText("Trajetória: ON");
            } else {
                btnTrajetoria.setText("Trajetória: OFF");
            }
        });

        raiz.getChildren().add(btnTrajetoria);

        Scene cenaJogo = new Scene(raiz, largura, altura);


        estagioPrincipal.setScene(cenaJogo);
        janela.iniciar();
    }

    public void mostrarTelaFases() {
        TelaFases telaFases = new TelaFases(this);
        estagioPrincipal.setScene(telaFases.criarCena(largura, altura));
    }

    public void mostrarGameOver(int pontuacao) {
        TelaGameOver gameOver = new TelaGameOver(this);
        estagioPrincipal.setScene(gameOver.criarCena(largura, altura, pontuacao));
    }

}