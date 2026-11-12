package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TelaGameOver {

    private final GerenciadorTelas gerenciador;

    public TelaGameOver(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    public Scene criarCena(int largura, int altura, int pontuacao) {
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);

        Label titulo = new Label("GAME OVER");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 50));
        titulo.setTextFill(Color.RED);

        Label lblPontuacao = new Label("Pontuação: " + pontuacao);
        lblPontuacao.setFont(Font.font("Arial", 24));

        Button btnJogar = new Button("Selecionar Fase");
        btnJogar.setPrefSize(250, 50);
        btnJogar.setFont(Font.font("Arial", 20));
        btnJogar.setOnAction(e -> gerenciador.mostrarTelaFases());

        Button btnMenu = new Button("Menu Principal");
        btnMenu.setPrefSize(250, 50);
        btnMenu.setFont(Font.font("Arial", 20));
        btnMenu.setOnAction(e -> gerenciador.mostrarMenu());

        layout.getChildren().addAll(titulo, lblPontuacao, btnJogar, btnMenu);

        return new Scene(layout, largura, altura);
    }
}