package telas;

import fases.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class TelaFases implements Tela {

    private final GerenciadorTelas gerenciador;

    public TelaFases(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public Parent criarLayout() {
        VBox layout = new VBox(25);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(25));
        layout.getStyleClass().add("fundo-oceano");

        Label titulo = new Label("SELECIONE A FASE");
        titulo.getStyleClass().add("titulo");

        Label subtitulo = new Label("Pontuação Total: " + ProgressoFases.getPontuacaoTotal());
        subtitulo.getStyleClass().add("subtitulo");

        GridPane grade = new GridPane();
        grade.setAlignment(Pos.CENTER);
        grade.setHgap(20);
        grade.setVgap(20);

        grade.add(criarBotao(1, "O Início", new Fase1()), 0, 0);
        grade.add(criarBotao(2, "Desafio Geométrico", new Fase2()), 1, 0);
        grade.add(criarBotao(3, "Pirâmide Colorida", new Fase3()), 2, 0);
        grade.add(criarBotao(4, "Caminho das Bolhas", new Fase4()), 0, 1);
        grade.add(criarBotao(5, "Desafio Final", new Fase5()), 1, 1);

        Button btnVoltar = new Button("Voltar ao Menu");
        btnVoltar.setPrefSize(185, 44);
        btnVoltar.getStyleClass().add("botao-voltar");
        btnVoltar.setOnAction(e -> gerenciador.mostrarMenu());

        Button btnResetar = new Button("Resetar Progresso");
        btnResetar.setPrefSize(185, 44);
        btnResetar.getStyleClass().add("botao-perigo");
        btnResetar.setOnAction(e -> {
            ProgressoFases.resetarProgresso();
            gerenciador.mostrarTelaFases();
        });

        HBox barraBotoes = new HBox(18);
        barraBotoes.setAlignment(Pos.CENTER);

        if (ProgressoFases.temPartidaEmAndamento()) {
            EstadoPartida salvo = ProgressoFases.getPartidaEmAndamento();
            Button btnContinuar = new Button(
                    "Continuar Fase " + salvo.getNumeroFase() + " (" + salvo.getPontuacao() + " pts)"
            );
            btnContinuar.setPrefSize(245, 44);
            btnContinuar.getStyleClass().add("botao-principal");
            btnContinuar.setOnAction(e -> gerenciador.continuarPartidaSalva());
            barraBotoes.getChildren().add(btnContinuar);
        }

        barraBotoes.getChildren().addAll(btnVoltar, btnResetar);

        layout.getChildren().addAll(titulo, subtitulo, grade, barraBotoes);

        return layout;
    }

    private Button criarBotao(int numero, String nome, Fase fase) {
        boolean desbloqueada = ProgressoFases.isDesbloqueada(numero);

        String texto = desbloqueada
                ? "FASE " + numero + "\n" + nome + "\nRecorde: " + ProgressoFases.getRecordeFase(numero)
                : "FASE " + numero + "\n(Bloqueada)";

        Button botao = new Button(texto);
        botao.setPrefSize(190, 105);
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