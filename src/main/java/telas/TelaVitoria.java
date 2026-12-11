package telas;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class TelaVitoria implements Tela {

    private final GerenciadorTelas gerenciador;
    private final int faseConcluida;
    private final int pontuacao;

    public TelaVitoria(GerenciadorTelas gerenciador, int faseConcluida, int pontuacao) {
        this.gerenciador = gerenciador;
        this.faseConcluida = faseConcluida;
        this.pontuacao = pontuacao;
    }

    @Override
    public Parent criarLayout() {
        VBox layout = new VBox(20);
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("fundo-vitoria");

        Label titulo = new Label("VOCÊ VENCEU!");
        titulo.getStyleClass().add("titulo-vitoria");

        Label mensagem = new Label("Parabéns! Você concluiu a Fase " + faseConcluida + "!");
        mensagem.getStyleClass().add("subtitulo");

        Label lblPontuacao = new Label("Pontuação Final: " + pontuacao);
        lblPontuacao.getStyleClass().add("subtitulo");

        Button btnContinuar = new Button(
                faseConcluida == 5 ? "Finalizar Jogo" : "Próxima Fase"
        );
        btnContinuar.setPrefSize(220, 48);
        btnContinuar.getStyleClass().add("botao-principal");
        btnContinuar.setOnAction(e -> {
            if (faseConcluida < 5) {
                gerenciador.iniciarFase(faseConcluida + 1);
            } else {
                gerenciador.mostrarTelaFases();
            }
        });

        Button btnFases = new Button("Selecionar Fases");
        btnFases.setPrefSize(220, 45);
        btnFases.getStyleClass().add("botao-voltar");
        btnFases.setOnAction(e -> gerenciador.mostrarTelaFases());

        layout.getChildren().addAll(titulo, mensagem, lblPontuacao, btnContinuar, btnFases);

        return layout;
    }
}