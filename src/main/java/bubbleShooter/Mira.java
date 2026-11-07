package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Mira {

    private double x;
    private double y;
    private double angulo;

    private static final double LIMITE_ANGULO = Math.toRadians(5);

    public Mira(double x, double y) {
        this.x = x;
        this.y = y;
        this.angulo = -Math.PI / 2;
    }

    public void atualizarAngulo(double mouseX, double mouseY) {
        double novoAngulo = Math.atan2(mouseY - y, mouseX - x);

        if (novoAngulo > 0) {
            if (novoAngulo < Math.PI / 2) {
                novoAngulo = -LIMITE_ANGULO;
            } else {
                novoAngulo = -Math.PI + LIMITE_ANGULO;
            }
        }

        if (novoAngulo > -LIMITE_ANGULO) {
            novoAngulo = -LIMITE_ANGULO;
        }

        if (novoAngulo < -Math.PI + LIMITE_ANGULO) {
            novoAngulo = -Math.PI + LIMITE_ANGULO;
        }

        angulo = novoAngulo;
    }

    public void desenhar(GraphicsContext gc) {
        int tamanho = 60;
        int tamanhoPonta = 12;

        double fimX = x + tamanho * Math.cos(angulo);
        double fimY = y + tamanho * Math.sin(angulo);

        gc.setStroke(Color.BLUE);
        gc.setLineWidth(3);

        gc.strokeLine(x, y, fimX, fimY);

        double anguloEsquerda = angulo + Math.toRadians(150);
        double anguloDireita = angulo - Math.toRadians(150);

        gc.strokeLine(fimX, fimY,
                fimX + tamanhoPonta * Math.cos(anguloEsquerda),
                fimY + tamanhoPonta * Math.sin(anguloEsquerda));

        gc.strokeLine(fimX, fimY,
                fimX + tamanhoPonta * Math.cos(anguloDireita),
                fimY + tamanhoPonta * Math.sin(anguloDireita));
    }

    public double getAngulo() {
        return angulo;
    }
}