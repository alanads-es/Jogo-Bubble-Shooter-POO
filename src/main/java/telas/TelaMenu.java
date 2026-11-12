package telas;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class TelaMenu {

    private final GerenciadorTelas gerenciador;

    public TelaMenu(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    public Scene criarCena(int largura, int altura) {
        VBox layoutMenu = new VBox(20);
        layoutMenu.setAlignment(Pos.CENTER);

        Label titulo = new Label("BUBBLE SHOOTER");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 40));

        Button btnJogar = new Button("Jogar");
        btnJogar.setPrefSize(200, 50);
        btnJogar.setFont(Font.font("Arial", 20));

        btnJogar.setOnAction(e -> gerenciador.mostrarTelaFases());

        Button btnSair = new Button("Sair");
        btnSair.setPrefSize(200, 50);
        btnSair.setFont(Font.font("Arial", 20));

        btnSair.setOnAction(e -> System.exit(0));

        layoutMenu.getChildren().addAll(titulo, btnJogar, btnSair);

        return new Scene(layoutMenu, largura, altura);
    }
}