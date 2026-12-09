package telas;

import base.Janela;
import fases.*;
import bubbleShooter.JogoBubbleShooter;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;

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

    public void mostrarTelaFases() {

        TelaFases telaFases = new TelaFases(this);

        estagioPrincipal.setScene(
                telaFases.criarCena(largura, altura)
        );
    }

    // Inicia uma fase pelo seu número.
    public void iniciarFase(int numeroFase) {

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

    // Abre o jogo e identifica o número da fase.
    public void mostrarJogo(Fase fase, int numeroFase) {

        JogoBubbleShooter jogo =
                new JogoBubbleShooter(fase);

        Janela janela = new Janela(
                jogo,
                largura,
                altura,

                // Evento de derrota.
                () -> mostrarGameOver(0),

                // Evento de vitória.
                () -> mostrarVitoria(numeroFase)
        );

        StackPane raiz = new StackPane(
                janela.getCanvas()
        );

        Button btnTrajetoria =
                new Button("Trajetória: ON");

        btnTrajetoria.setPrefSize(145, 35);

        StackPane.setAlignment(
                btnTrajetoria,
                Pos.TOP_RIGHT
        );

        StackPane.setMargin(
                btnTrajetoria,
                new Insets(500, 15, 0, 0)
        );

        btnTrajetoria.setOnAction(e -> {

            jogo.alternarTrajetoria();

            if (jogo.isMostrarTrajetoria()) {
                btnTrajetoria.setText("Trajetória: ON");
            } else {
                btnTrajetoria.setText("Trajetória: OFF");
            }
        });

        raiz.getChildren().add(btnTrajetoria);

        Scene cenaJogo = new Scene(
                raiz,
                largura,
                altura
        );

        estagioPrincipal.setScene(cenaJogo);

        janela.iniciar();
    }

    // Libera a próxima fase e mostra a vitória.
    public void mostrarVitoria(int numeroFase) {

        ProgressoFases.concluirFase(numeroFase);

        TelaVitoria tela = new TelaVitoria(
                this,
                numeroFase
        );

        estagioPrincipal.setScene(
                tela.criarCena(largura, altura)
        );
    }

    public void mostrarGameOver(int pontuacao) {

        TelaGameOver gameOver =
                new TelaGameOver(this);

        estagioPrincipal.setScene(
                gameOver.criarCena(
                        largura,
                        altura,
                        pontuacao
                )
        );
    }
}
