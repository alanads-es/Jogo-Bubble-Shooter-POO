package telas;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TelaPausa extends StackPane {

    public TelaPausa(Runnable aoContinuar, Runnable aoReiniciar, Runnable aoMenu) {
        setStyle("-fx-background-color: rgba(1, 25, 54, 0.85);");
        setVisible(false);

        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);

        Label titulo = new Label("JOGO PAUSADO");
        titulo.getStyleClass().add("titulo");

        Label subtitulo = new Label("Pressione ESC para voltar");
        subtitulo.getStyleClass().add("subtitulo");

        Button btnContinuar = new Button("Continuar");
        btnContinuar.setPrefSize(220, 48);
        btnContinuar.getStyleClass().add("botao-principal");
        btnContinuar.setOnAction(e -> aoContinuar.run());

        Button btnReiniciar = new Button("Reiniciar Fase");
        btnReiniciar.setPrefSize(220, 48);
        btnReiniciar.getStyleClass().add("botao-oceano");
        btnReiniciar.setOnAction(e -> aoReiniciar.run());

        Button btnMenu = new Button("Menu Principal");
        btnMenu.setPrefSize(220, 45);
        btnMenu.getStyleClass().add("botao-voltar");
        btnMenu.setOnAction(e -> aoMenu.run());

        layout.getChildren().addAll(titulo, subtitulo, btnContinuar, btnReiniciar, btnMenu);
        getChildren().add(layout);
    }
}