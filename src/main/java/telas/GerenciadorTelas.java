package telas;

import base.Janela;
import bubbleShooter.JogoBubbleShooter;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class GerenciadorTelas {

    private final Stage estagioPrincipal;
    private final int largura = 800;
    private final int altura = 600;

    public GerenciadorTelas(Stage estagioPrincipal) {
        this.estagioPrincipal = estagioPrincipal;
    }

    public void mostrarMenu() {
        TelaMenu menu = new TelaMenu(this);
        estagioPrincipal.setScene(menu.criarCena(largura, altura));
    }

    public void mostrarJogo() {
        JogoBubbleShooter jogo = new JogoBubbleShooter();
        Janela janela = new Janela(jogo, largura, altura);

        StackPane raiz = new StackPane(janela.getCanvas());
        Scene cenaJogo = new Scene(raiz, largura, altura);

        estagioPrincipal.setScene(cenaJogo);
        janela.iniciar();
    }

    public void mostrarGameOver(int pontuacao) {
        // Implementação futura
    }
}