package base;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;

public abstract class Jogo {

    private int largura;
    private int altura;

    public void inicializar(int largura, int altura) {
        this.largura = largura;
        this.altura = altura;
    }

    protected int getLargura() {
        return largura;
    }

    protected int getAltura() {
        return altura;
    }

    public abstract void atualizar();

    public abstract void desenhar(GraphicsContext gc);

    public abstract boolean isGameOver();

    public boolean isVitoria() {
        return false;
    }

    public void teclaPressionada(KeyEvent e) {}
    public void teclaLiberada(KeyEvent e) {}
    public void mousePressionado(MouseEvent e) {}
    public void mouseLiberado(MouseEvent e) {}
    public void mouseMovido(MouseEvent e) {}
    public void mouseArrastado(MouseEvent e) {}
    public void rodaMouseGirada(ScrollEvent e) {}
}