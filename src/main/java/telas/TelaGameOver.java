package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TelaGameOver implements Tela {

    private final GerenciadorTelas gerenciador;
    private final int pontuacao;

    public TelaGameOver(GerenciadorTelas gerenciador, int pontuacao) {
        this.gerenciador = gerenciador;
        this.pontuacao = pontuacao;
    }

    @Override
    public Scene criarCena(int largura, int altura) {
        VBox layout = new VBox(22);
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("fundo-derrota");

        Label titulo = new Label("GAME OVER");
        titulo.getStyleClass().add("titulo-derrota");

        Label lblPontuacao = new Label("Pontuação: " + pontuacao);
        lblPontuacao.getStyleClass().add("subtitulo");

        Button btnJogar = new Button("Tentar Novamente");
        btnJogar.setPrefSize(220, 48);
        btnJogar.getStyleClass().add("botao-oceano");
        btnJogar.setOnAction(e -> gerenciador.mostrarTelaFases());

        Button btnMenu = new Button("Menu Principal");
        btnMenu.setPrefSize(220, 45);
        btnMenu.getStyleClass().add("botao-voltar");
        btnMenu.setOnAction(e -> gerenciador.mostrarMenu());

        layout.getChildren().addAll(titulo, lblPontuacao, btnJogar, btnMenu);

        return new Scene(layout, largura, altura);
    }
}