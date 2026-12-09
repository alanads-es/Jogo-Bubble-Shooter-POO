package telas;

import fases.*;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;


public class TelaFases {

    private final GerenciadorTelas gerenciador;

    public TelaFases(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    public Scene criarCena(int largura, int altura) {

        VBox layout = new VBox(30);

        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));
        layout.setStyle("-fx-background-color: linear-gradient(to bottom, #101735, #253B70);");

        Label titulo = new Label("SELECIONE A FASE");

        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 34));
        titulo.setTextFill(Color.WHITE);

        Label subtitulo = new Label(
                "Complete uma fase para desbloquear a próxima!"
        );

        subtitulo.setFont(Font.font("Arial", 15));
        subtitulo.setTextFill(Color.LIGHTGRAY);

        GridPane grade = new GridPane();

        grade.setAlignment(Pos.CENTER);
        grade.setHgap(25);
        grade.setVgap(25);

        Button btnFase1 = criarBotao(
                1, "O Início", new Fase1()
        );

        Button btnFase2 = criarBotao(
                2, "Desafio Geométrico", new Fase2()
        );

        Button btnFase3 = criarBotao(
                3, "Pirâmide Colorida", new Fase3()
        );

        Button btnFase4 = criarBotao(
                4, "Caminho das Bolhas", new Fase4()
        );

        Button btnFase5 = criarBotao(
                5, "Desafio Final", new Fase5()
        );

        grade.add(btnFase1, 0, 0);
        grade.add(btnFase2, 1, 0);
        grade.add(btnFase3, 2, 0);

        grade.add(btnFase4, 0, 1);
        grade.add(btnFase5, 1, 1);

        Button btnVoltar = new Button("Voltar ao Menu");

        btnVoltar.setPrefSize(190, 42);

        btnVoltar.setStyle(
                "-fx-background-color: #455A85;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 15px;" +
                        "-fx-background-radius: 12;"
        );

        btnVoltar.setOnAction(
                e -> gerenciador.mostrarMenu()
        );

        layout.getChildren().addAll(
                titulo,
                subtitulo,
                grade,
                btnVoltar
        );

        return new Scene(layout, largura, altura);
    }

    private Button criarBotao(
            int numero,
            String nome,
            Fase fase) {

        boolean desbloqueada =
                ProgressoFases.isDesbloqueada(numero);

        String texto;

        if (desbloqueada) {
            texto = "FASE " + numero + "\n" + nome;
        } else {
            texto = "🔒 FASE " + numero + "\nBloqueada";
        }

        Button botao = new Button(texto);

        botao.setPrefSize(190, 100);

        botao.setFont(
                Font.font("Arial", FontWeight.BOLD, 15)
        );

        botao.setWrapText(true);

        if (desbloqueada) {

            botao.setStyle(
                    "-fx-background-color: #35A7E8;" +
                            "-fx-text-fill: white;" +
                            "-fx-background-radius: 18;" +
                            "-fx-cursor: hand;"
            );

            botao.setOnAction(e -> gerenciador.mostrarJogo(fase, numero));

        } else {

            botao.setDisable(true);

            botao.setStyle("-fx-background-color: #596273;" + "-fx-text-fill: #D0D0D0;" + "-fx-background-radius: 18;" + "-fx-opacity: 0.75;");
        }

        return botao;
    }
}
