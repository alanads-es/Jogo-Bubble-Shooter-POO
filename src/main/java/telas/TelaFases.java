package telas;

import fases.Fase1;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TelaFases {

    private final GerenciadorTelas gerenciador;

    public TelaFases(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    public Scene criarCena(int largura, int altura) {
        VBox layout = new VBox(30);
        layout.setAlignment(Pos.CENTER);

        Label titulo = new Label("SELECIONE A FASE");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 36));

        // Grade para alinhar os botões de fase lado a lado
        GridPane grade = new GridPane();
        grade.setAlignment(Pos.CENTER);
        grade.setHgap(20);
        grade.setVgap(20);

        // Botão para iniciar a Fase 1
        Button btnFase1 = new Button("Fase 1");
        btnFase1.setPrefSize(120, 60);
        btnFase1.setFont(Font.font("Arial", 18));
        btnFase1.setOnAction(e -> gerenciador.mostrarJogo(new Fase1()));

        // Botão de exemplo para uma Fase 2 (bloqueado por enquanto)
        Button btnFase2 = new Button("Fase 2\n(Em breve)");
        btnFase2.setPrefSize(120, 60);
        btnFase2.setDisable(true);

        grade.add(btnFase1, 0, 0);
        grade.add(btnFase2, 1, 0);

        // Botão para voltar ao menu principal
        Button btnVoltar = new Button("Voltar ao Menu");
        btnVoltar.setPrefSize(200, 40);
        btnVoltar.setOnAction(e -> gerenciador.mostrarMenu());

        layout.getChildren().addAll(titulo, grade, btnVoltar);

        return new Scene(layout, largura, altura);
    }
}