package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TelaVitoria {

    private final GerenciadorTelas gerenciador;

    private final int faseConcluida;

    public TelaVitoria(
            GerenciadorTelas gerenciador,
            int faseConcluida) {

        this.gerenciador = gerenciador;
        this.faseConcluida = faseConcluida;
    }

    public Scene criarCena(int largura, int altura) {

        VBox layout = new VBox(25);

        layout.setAlignment(Pos.CENTER);

        layout.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #102B35, #176B65);"
        );

        Label titulo = new Label("VOCÊ VENCEU!");

        titulo.setFont(
                Font.font("Arial", FontWeight.BOLD, 42)
        );

        titulo.setTextFill(Color.GOLD);

        Label mensagem = new Label(
                "Parabéns! Você concluiu a Fase "
                        + faseConcluida + "!"
        );

        mensagem.setFont(Font.font("Arial", 21));
        mensagem.setTextFill(Color.WHITE);

        Button btnContinuar = new Button(
                faseConcluida == 5
                        ? "Finalizar Jogo"
                        : "Próxima Fase"
        );

        btnContinuar.setPrefSize(220, 50);

        btnContinuar.setStyle(
                "-fx-background-color: #36C98F;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 18px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 12;"
        );

        btnContinuar.setOnAction(e -> {

            if (faseConcluida < 5) {

                gerenciador.iniciarFase(
                        faseConcluida + 1
                );

            } else {

                gerenciador.mostrarTelaFases();
            }
        });

        Button btnFases = new Button("Selecionar Fases");

        btnFases.setPrefSize(220, 45);

        btnFases.setOnAction(
                e -> gerenciador.mostrarTelaFases()
        );

        layout.getChildren().addAll(
                titulo,
                mensagem,
                btnContinuar,
                btnFases
        );

        return new Scene(layout, largura, altura);
    }
}
