package bubbleShooter;

import java.awt.*;

public class Bolha {

    private double x, y;
    private double raio;
    private double velX, velY;

    public Bolha(double x, double y, double raio,
                 double velX, double velY) {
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

    public void desenhar(Graphics2D g) {
        g.setColor(Color.BLACK);
        g.drawOval(
                (int) x,
                (int) y,
                (int) (raio * 2),
                (int) (raio * 2)
        );
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getVelX() {
        return velX;
    }

    public void setVelX(double velX) {
        this.velX = velX;
    }

    public double getVelY() {
        return velY;
    }

    public void setVelY(double velY) {
        this.velY = velY;
    }
}
