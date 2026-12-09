package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;

public class Bolha {

    private double x, y;
    private double raio;
    private double velX, velY;
    private Color cor = Color.BLUE;

    private boolean estourando = false;
    private boolean morta = false;
    private int delayEstouro = 0;

    public Bolha(double x, double y, double raio, double velX, double velY) {
        this.x = x;
        this.y = y;
        this.raio = raio;
        this.velX = velX;
        this.velY = velY;
    }

    public void mover() {
        if (!estourando) {
            x += velX;
            y += velY;
        }
    }

    public boolean tratarBordas(int largura, int altura) {
        if (x < 0) {
            x = 0;
            velX = Math.abs(velX);
        } else if (x > largura - 2 * raio) {
            x = largura - 2 * raio;
            velX = -Math.abs(velX);
        }
        if (y < 0) {
            y = 0;
            velY = Math.abs(velY);
        }
        return y > altura - 2 * raio;
    }

    public void iniciarEstouro(int atrasoFrames) {
        this.estourando = true;
        this.delayEstouro = atrasoFrames;
    }

    public boolean isMorta() {
        return morta;
    }

    public void desenhar(GraphicsContext gc) {
        if (estourando) {
            if (delayEstouro > 0) {
                delayEstouro--;
            } else {
                raio -= 2.0;
                x += 1.0;
                y += 1.0;

                if (raio <= 0) {
                    raio = 0;
                    morta = true;
                }
            }
        }

        if (raio > 0) {
            desenharForma(gc, x, y, raio, cor);
        }
    }

    public static void desenharForma(
            GraphicsContext gc,
            double x,
            double y,
            double raio,
            Color cor) {

        double diametro = raio * 2;

        // Gradiente radial para dar volume e brilho de bolha
        RadialGradient gradiente = new RadialGradient(
                -45, 0.45,
                0.35, 0.35,
                0.65, true,
                CycleMethod.NO_CYCLE,
                new Stop(0.0, cor.interpolate(Color.WHITE, 0.75)),
                new Stop(0.5, cor),
                new Stop(1.0, cor.darker().darker())
        );

        gc.setFill(gradiente);
        gc.fillOval(x, y, diametro, diametro);

        // Reflexo especular no canto superior esquerdo
        gc.setFill(Color.rgb(255, 255, 255, 0.55));
        gc.fillOval(
                x + diametro * 0.22,
                y + diametro * 0.18,
                diametro * 0.26,
                diametro * 0.16
        );

        // Contorno suave harmonizado com a cor da bolha
        gc.setStroke(cor.darker().darker());
        gc.setLineWidth(1.2);
        gc.strokeOval(x, y, diametro, diametro);
    }

    public boolean isEstourando() {
        return estourando;
    }

    public double getX() { return x; }
    public void setX(double x) { this.x = x; }
    public double getY() { return y; }
    public void setY(double y) { this.y = y; }
    public double getRaio() { return raio; }
    public void setRaio(double raio) { this.raio = raio; }
    public double getVelX() { return velX; }
    public void setVelX(double velX) { this.velX = velX; }
    public double getVelY() { return velY; }
    public void setVelY(double velY) { this.velY = velY; }
    public Color getCor() { return cor; }
    public void setCor(Color cor) { this.cor = cor; }
}