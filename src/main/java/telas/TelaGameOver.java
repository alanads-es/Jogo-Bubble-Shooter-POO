package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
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
        StackPane fundo = new StackPane();
        fundo.getStyleClass().add("fundo-derrota");

        VBox cartao = new VBox(22);
        cartao.setAlignment(Pos.CENTER);
        cartao.setMaxSize(460, 360);
        cartao.getStyleClass().add("painel-vidro");

        Label titulo = new Label("GAME OVER");
        titulo.getStyleClass().add("titulo-derrota");

        Label lblPontuacao = new Label("Pontuação: " + pontuacao);
        lblPontuacao.getStyleClass().add("texto-destaque");

        Button btnJogar = new Button("Selecionar Fase");
        btnJogar.setPrefSize(240, 50);
        btnJogar.getStyleClass().add("botao-oceano");
        btnJogar.setOnAction(e -> gerenciador.mostrarTelaFases());

        Button btnMenu = new Button("Menu Principal");
        btnMenu.setPrefSize(240, 48);
        btnMenu.getStyleClass().add("botao-secundario");
        btnMenu.setOnAction(e -> gerenciador.mostrarMenu());

        cartao.getChildren().addAll(titulo, lblPontuacao, btnJogar, btnMenu);
        fundo.getChildren().add(cartao);

        return new Scene(fundo, largura, altura);
    }
}