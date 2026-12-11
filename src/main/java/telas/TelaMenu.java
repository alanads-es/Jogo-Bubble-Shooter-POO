package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TelaMenu implements Tela {

    private final GerenciadorTelas gerenciador;

    public TelaMenu(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public Scene criarCena(int largura, int altura) {
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("fundo-oceano");

        Label titulo = new Label("BUBBLE SHOOTER");
        titulo.getStyleClass().add("titulo");

        Label subtitulo = new Label("Aventura no Fundo do Mar");
        subtitulo.getStyleClass().add("subtitulo");

        Button btnJogar = new Button("Jogar");
        btnJogar.setPrefSize(220, 48);
        btnJogar.getStyleClass().add("botao-principal");
        btnJogar.setOnAction(e -> gerenciador.mostrarTelaFases());

        Button btnAjuda = new Button("Ajuda");
        btnAjuda.setPrefSize(220, 48);
        btnAjuda.getStyleClass().add("botao-oceano");
        btnAjuda.setOnAction(e -> gerenciador.mostrarAjuda());

        Button btnSair = new Button("Sair");
        btnSair.setPrefSize(220, 48);
        btnSair.getStyleClass().add("botao-perigo");
        btnSair.setOnAction(e -> System.exit(0));

        layout.getChildren().addAll(titulo, subtitulo, btnJogar, btnAjuda, btnSair);

        return new Scene(layout, largura, altura);
    }
}