package telas;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TelaPausa extends StackPane  {

    public TelaPausa(Runnable aoContinuar, Runnable aoReiniciar, Runnable aoMenu) {
        setStyle("-fx-background-color: rgba(0, 8, 20, 0.65);");
        setVisible(false);

        VBox cartao = new VBox(20);
        cartao.setAlignment(Pos.CENTER);
        cartao.setMaxSize(540, 410);
        cartao.getStyleClass().add("painel-vidro");

        Label titulo = new Label("JOGO PAUSADO");
        titulo.getStyleClass().add("titulo-principal");

        Label subtitulo = new Label("Pressione ESC para voltar ao jogo");
        subtitulo.getStyleClass().add("subtitulo");

        Button btnContinuar = new Button("Continuar");
        btnContinuar.setPrefSize(230, 50);
        btnContinuar.getStyleClass().add("botao-sucesso");
        btnContinuar.setOnAction(e -> aoContinuar.run());

        Button btnReiniciar = new Button("Reiniciar Fase");
        btnReiniciar.setPrefSize(230, 48);
        btnReiniciar.getStyleClass().add("botao-oceano");
        btnReiniciar.setOnAction(e -> aoReiniciar.run());

        Button btnMenu = new Button("Menu Principal");
        btnMenu.setPrefSize(230, 46);
        btnMenu.getStyleClass().add("botao-secundario");
        btnMenu.setOnAction(e -> aoMenu.run());

        cartao.getChildren().addAll(titulo, subtitulo, btnContinuar, btnReiniciar, btnMenu);
        getChildren().add(cartao);
    }
}