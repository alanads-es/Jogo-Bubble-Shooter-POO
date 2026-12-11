package telas;

import fases.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class TelaFases implements Tela{

    private final GerenciadorTelas gerenciador;

    public TelaFases(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public Scene criarCena(int largura, int altura) {
        VBox layout = new VBox(25);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));
        layout.getStyleClass().add("fundo-oceano");

        Label titulo = new Label("SELECIONE A FASE");
        titulo.getStyleClass().add("titulo-principal");

        Label subtitulo = new Label("Complete uma fase para desbloquear a próxima!");
        subtitulo.getStyleClass().add("subtitulo");

        GridPane grade = new GridPane();
        grade.setAlignment(Pos.CENTER);
        grade.setHgap(25);
        grade.setVgap(25);

        grade.add(criarBotao(1, "O Início", new Fase1()), 0, 0);
        grade.add(criarBotao(2, "Desafio Geométrico", new Fase2()), 1, 0);
        grade.add(criarBotao(3, "Pirâmide Colorida", new Fase3()), 2, 0);
        grade.add(criarBotao(4, "Caminho das Bolhas", new Fase4()), 0, 1);
        grade.add(criarBotao(5, "Desafio Final", new Fase5()), 1, 1);

        Button btnVoltar = new Button("Voltar ao Menu");
        btnVoltar.setPrefSize(200, 44);
        btnVoltar.getStyleClass().add("botao-secundario");
        btnVoltar.setOnAction(e -> gerenciador.mostrarMenu());

        Button btnResetar = new Button("Resetar Progresso");
        btnResetar.setPrefSize(200, 44);
        btnResetar.getStyleClass().add("botao-perigo");
        btnResetar.setOnAction(e -> {
            ProgressoFases.resetarProgresso();
            gerenciador.mostrarTelaFases();
        });

        javafx.scene.layout.HBox barraBotoes = new javafx.scene.layout.HBox(20, btnVoltar, btnResetar);
        barraBotoes.setAlignment(Pos.CENTER);

        layout.getChildren().addAll(titulo, subtitulo, grade, barraBotoes);

        return new Scene(layout, largura, altura);
    }

    private Button criarBotao(int numero, String nome, Fase fase) {
        boolean desbloqueada = ProgressoFases.isDesbloqueada(numero);

        String texto = desbloqueada
                ? "FASE " + numero + "\n" + nome
                : "🔒 FASE " + numero + "\nBloqueada";

        Button botao = new Button(texto);
        botao.setPrefSize(195, 100);
        botao.setWrapText(true);
        botao.getStyleClass().add("botao-fase");

        if (desbloqueada) {
            botao.setOnAction(e -> gerenciador.mostrarJogo(fase, numero));
        } else {
            botao.setDisable(true);
        }

        return botao;
    }
}