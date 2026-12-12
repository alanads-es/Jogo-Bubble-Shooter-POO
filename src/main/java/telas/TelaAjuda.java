package telas;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class TelaAjuda implements Tela {

    private final GerenciadorTelas gerenciador;

    public TelaAjuda(GerenciadorTelas gerenciador) {
        this.gerenciador = gerenciador;
    }

    @Override
    public Parent criarLayout() {
        VBox layout = new VBox(25);
        layout.setAlignment(Pos.CENTER);
        layout.getStyleClass().add("fundo-oceano");

        Label titulo = new Label("COMO JOGAR");
        titulo.getStyleClass().add("titulo");

        GridPane tabela = new GridPane();
        tabela.setAlignment(Pos.CENTER);
        tabela.setHgap(20);
        tabela.setVgap(14);

        adicionarLinha(tabela, 0, "Mover Mouse:", "Aponta a mira do lançador");
        adicionarLinha(tabela, 1, "Clique Esquerdo:", "Dispara a bolha");
        adicionarLinha(tabela, 2, "Espaço / Clique Direito:", "Troca a bolha atual pela próxima");
        adicionarLinha(tabela, 3, "Tecla ESC:", "Pausa ou continua a partida");
        adicionarLinha(tabela, 4, "Tecla F11:", "Ativa ou desativa a tela cheia");
        adicionarLinha(tabela, 5, "Objetivo:", "Junte 3 ou mais bolhas iguais sem cruzar a linha vermelha");
        adicionarLinha(tabela, 6, "Bolha explosiva (!):", "Ao estourar, elimina as bolhas vizinhas");
        adicionarLinha(tabela, 7, "Bolha eliminadora (X):", "Elimina todas as bolhas da sua cor");
        adicionarLinha(tabela, 8, "Bolha dourada (★):", "Concede 50 pontos extras ao estourar");

        Button btnVoltar = new Button("Voltar ao Menu");
        btnVoltar.setPrefSize(210, 45);
        btnVoltar.getStyleClass().add("botao-voltar");
        btnVoltar.setOnAction(e -> gerenciador.mostrarMenu());

        layout.getChildren().addAll(titulo, tabela, btnVoltar);

        return layout;
    }

    private void adicionarLinha(GridPane tabela, int linha, String comando, String descricao) {
        Label lblComando = new Label(comando);
        lblComando.getStyleClass().add("texto-comando");

        Label lblDescricao = new Label(descricao);
        lblDescricao.getStyleClass().add("texto-ajuda");

        tabela.add(lblComando, 0, linha);
        tabela.add(lblDescricao, 1, linha);
    }
}
