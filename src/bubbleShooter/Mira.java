package bubbleShooter;

import java.awt.*;

public class Mira {

    private double x;
    private double y;
    private double angulo;

    private static final double LIMITE_ANGULO =
            Math.toRadians(5);

    public Mira(double x, double y) {
        this.x = x;
        this.y = y;
        this.angulo = -Math.PI / 2;
    }

    public void atualizarAngulo(int mouseX, int mouseY) {
        double novoAngulo = Math.atan2(
                mouseY - y,
                mouseX - x
        );

        // Mantém a mira apontada para cima.
        if (novoAngulo > 0) {
            if (novoAngulo < Math.PI / 2) {
                novoAngulo = -LIMITE_ANGULO;
            } else {
                novoAngulo = -Math.PI + LIMITE_ANGULO;
            }
        }

        // Evita que a seta fique quase horizontal.
        if (novoAngulo > -LIMITE_ANGULO) {
            novoAngulo = -LIMITE_ANGULO;
        }

        if (novoAngulo < -Math.PI + LIMITE_ANGULO) {
            novoAngulo = -Math.PI + LIMITE_ANGULO;
        }

        angulo = novoAngulo;
    }

    public void desenhar(Graphics2D g) {
        int tamanho = 60;
        int tamanhoPonta = 12;

        double fimX = x + tamanho * Math.cos(angulo);
        double fimY = y + tamanho * Math.sin(angulo);

        g.setColor(Color.BLUE);
        g.setStroke(new BasicStroke(3));

        // Desenha o corpo da seta.
        g.drawLine(
                (int) x,
                (int) y,
                (int) fimX,
                (int) fimY
        );

        // Calcula os dois lados da ponta.
        double anguloEsquerda =
                angulo + Math.toRadians(150);

        double anguloDireita =
                angulo - Math.toRadians(150);

        g.drawLine(
                (int) fimX,
                (int) fimY,
                (int) (fimX + tamanhoPonta
                        * Math.cos(anguloEsquerda)),
                (int) (fimY + tamanhoPonta
                        * Math.sin(anguloEsquerda))
        );

        g.drawLine(
                (int) fimX,
                (int) fimY,
                (int) (fimX + tamanhoPonta
                        * Math.cos(anguloDireita)),
                (int) (fimY + tamanhoPonta
                        * Math.sin(anguloDireita))
        );
    }

    public double getAngulo() {
        return angulo;
    }
}
