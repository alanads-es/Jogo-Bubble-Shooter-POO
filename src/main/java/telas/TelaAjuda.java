package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TelaAjuda implements Tela{

    private final GerenciadorTelas gerenciador;

    public TelaAjuda(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public Scene criarCena(int largura, int altura) {
        StackPane fundo = new StackPane();
        fundo.getStyleClass().add("fundo-oceano");

        VBox cartao = new VBox(16);
        cartao.setAlignment(Pos.CENTER);
        cartao.setMaxSize(620, 480);
        cartao.getStyleClass().add("painel-vidro");

        Label titulo = new Label("COMO JOGAR");
        titulo.getStyleClass().add("titulo-principal");

        VBox listaControles = new VBox(12);
        listaControles.setAlignment(Pos.CENTER_LEFT);
        listaControles.getChildren().addAll(
                criarLinhaControle("Mover o Mouse", "Aponta a mira do lançador"),
                criarLinhaControle("Clique Esquerdo", "Dispara a bolha atual"),
                criarLinhaControle("Espaço / Clique Direito", "Troca entre a bolha atual e a próxima"),
                criarLinhaControle("Tecla ESC", "Pausa ou retoma a partida"),
                criarLinhaControle("Objetivo", "Junte 3 ou mais bolhas da mesma cor antes que alcancem a linha tracejada")
        );

        Button btnVoltar = new Button("Voltar ao Menu");
        btnVoltar.setPrefSize(220, 46);
        btnVoltar.getStyleClass().add("botao-secundario");
        btnVoltar.setOnAction(e -> gerenciador.mostrarMenu());

        cartao.getChildren().addAll(titulo, listaControles, btnVoltar);
        fundo.getChildren().add(cartao);

        return new Scene(fundo, largura, altura);
    }

    private HBox criarLinhaControle(String comando, String descricao) {
        Label lblComando = new Label(comando + ":");
        lblComando.setStyle("-fx-font-family: 'Quicksand'; -fx-font-size: 16px; -fx-font-weight: bold; -fx-text-fill: #90e0ef;");
        lblComando.setMinWidth(210);

        Label lblDescricao = new Label(descricao);
        lblDescricao.setStyle("-fx-font-family: 'Quicksand'; -fx-font-size: 15px; -fx-text-fill: #ffffff;");
        lblDescricao.setWrapText(true);

        HBox linha = new HBox(10, lblComando, lblDescricao);
        linha.setAlignment(Pos.CENTER_LEFT);
        return linha;
    }
}