package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class TelaVitoria implements Tela {

    private final GerenciadorTelas gerenciador;
    private final int faseConcluida;

    public TelaVitoria(GerenciadorTelas gerenciador, int faseConcluida) {
        this.gerenciador = gerenciador;
        this.faseConcluida = faseConcluida;
    }

    @Override
    public Scene criarCena(int largura, int altura) {
        StackPane fundo = new StackPane();
        fundo.getStyleClass().add("fundo-vitoria");

        VBox cartao = new VBox(22);
        cartao.setAlignment(Pos.CENTER);
        cartao.setMaxSize(480, 370);
        cartao.getStyleClass().add("painel-vidro");

        Label titulo = new Label("VOCÊ VENCEU!");
        titulo.getStyleClass().add("titulo-vitoria");

        Label mensagem = new Label("Parabéns! Você concluiu a Fase " + faseConcluida + "!");
        mensagem.getStyleClass().add("subtitulo");

        Button btnContinuar = new Button(
                faseConcluida == 5 ? "Finalizar Jogo" : "Próxima Fase"
        );
        btnContinuar.setPrefSize(240, 50);
        btnContinuar.getStyleClass().add("botao-sucesso");
        btnContinuar.setOnAction(e -> {
            if (faseConcluida < 5) {
                gerenciador.iniciarFase(faseConcluida + 1);
            } else {
                gerenciador.mostrarTelaFases();
            }
        });

        Button btnFases = new Button("Selecionar Fases");
        btnFases.setPrefSize(240, 46);
        btnFases.getStyleClass().add("botao-secundario");
        btnFases.setOnAction(e -> gerenciador.mostrarTelaFases());

        cartao.getChildren().addAll(titulo, mensagem, btnContinuar, btnFases);
        fundo.getChildren().add(cartao);

        return new Scene(fundo, largura, altura);
    }
}