package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TelaMenu implements Tela {

    private final GerenciadorTelas gerenciador;

    public TelaMenu(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public Scene criarCena(int largura, int altura) {
        StackPane fundo = new StackPane();
        fundo.getStyleClass().add("fundo-oceano");

        VBox cartao = new VBox(18);
        cartao.setAlignment(Pos.CENTER);
        cartao.setMaxSize(580, 430);
        cartao.getStyleClass().add("painel-vidro");

        Label titulo = new Label("BUBBLE SHOOTER");
        titulo.getStyleClass().add("titulo-principal");
        titulo.setMinWidth(Region.USE_PREF_SIZE);

        Label subtitulo = new Label("Aventura nas Profundezas");
        subtitulo.getStyleClass().add("subtitulo");

        Button btnJogar = new Button("Jogar");
        btnJogar.setPrefSize(230, 50);
        btnJogar.getStyleClass().add("botao-sucesso");
        btnJogar.setOnAction(e -> gerenciador.mostrarTelaFases());

        Button btnAjuda = new Button("Ajuda");
        btnAjuda.setPrefSize(230, 48);
        btnAjuda.getStyleClass().add("botao-oceano");
        btnAjuda.setOnAction(e -> gerenciador.mostrarAjuda());

        Button btnSair = new Button("Sair");
        btnSair.setPrefSize(230, 48);
        btnSair.getStyleClass().add("botao-perigo");
        btnSair.setOnAction(e -> System.exit(0));

        cartao.getChildren().addAll(titulo, subtitulo, btnJogar, btnAjuda, btnSair);
        fundo.getChildren().add(cartao);

        return new Scene(fundo, largura, altura);
    }
}