package base;

import javafx.animation.AnimationTimer;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.input.ScrollEvent;

public class Janela {

    private final Canvas canvas;
    private final AnimationTimer timer;
    private final Jogo jogo;

    // Adicionamos um Runnable, que é um bloco de código a ser executado depois
    public Janela(Jogo jogo, int largura, int altura, Runnable eventoGameOver, Runnable eventoVitoria) {
        this.jogo = jogo;

        canvas = new Canvas(largura, altura);
        jogo.inicializar(largura, altura);

        canvas.setFocusTraversable(true);

        canvas.setOnKeyPressed(e -> jogo.teclaPressionada(e));
        canvas.setOnKeyReleased(e -> jogo.teclaLiberada(e));
        canvas.setOnMousePressed(e -> jogo.mousePressionado(e));
        canvas.setOnMouseReleased(e -> jogo.mouseLiberado(e));
        canvas.setOnMouseMoved(e -> jogo.mouseMovido(e));
        canvas.setOnMouseDragged(e -> jogo.mouseArrastado(e));
        canvas.setOnScroll(e -> jogo.rodaMouseGirada(e));

        timer = new AnimationTimer() {

            @Override
            public void handle(long agora) {

                jogo.atualizar();

                if (jogo.isGameOver()) {

                    this.stop();
                    eventoGameOver.run();
                    return;
                }

                if (jogo.isVitoria()) {

                    this.stop();
                    eventoVitoria.run();
                    return;
                }

                GraphicsContext gc =
                        canvas.getGraphicsContext2D();

                gc.clearRect(0, 0, largura, altura);

                jogo.desenhar(gc);
            }
        };
    }

    public Canvas getCanvas() {
        return canvas;
    }

    public void iniciar() {
        timer.start();
        canvas.requestFocus();
    }

    public void parar() {
        timer.stop();
    }
}