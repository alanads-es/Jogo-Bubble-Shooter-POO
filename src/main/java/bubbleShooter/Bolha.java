package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Bolha {

    private double x, y;
    private double raio;
    private double velX, velY;
    private Color cor = Color.BLUE;

    public Bolha(double x, double y, double raio, double velX, double velY) {
        this.x = x;
        this.y = y;
        this.raio = raio;
        this.velX = velX;
        this.velY = velY;
    }

    public void mover() {
        x += velX;
        y += velY;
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

        if (y > altura - 2 * raio) {
            return true;
        }

        return false;
    }

    public void desenhar(GraphicsContext gc) {
        double diametro = raio * 2;

        gc.setFill(cor);
        gc.fillOval(x, y, diametro, diametro);

        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1);
        gc.strokeOval(x, y, diametro, diametro);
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