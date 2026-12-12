package bolhas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.List;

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
            desenharIdentificacaoEspecial(gc);
        }
    }

    private void desenharIdentificacaoEspecial(GraphicsContext gc) {
        if (!isEspecial()) return;

        if (raio > 4) {
            gc.setStroke(Color.rgb(255, 255, 255, 0.75));
            gc.setLineWidth(1.5);
            gc.strokeOval(x + 2.5, y + 2.5, (raio - 2.5) * 2, (raio - 2.5) * 2);
        }

        desenharIconeEspecial(gc, x + raio, y + raio, raio);
    }

    protected boolean isEspecial() { return false; }

    protected void desenharIconeEspecial(GraphicsContext gc, double centroX, double centroY, double raio) {}

    public List<Bolha> aplicarEfeito(List<Bolha> bolhas, List<Bolha> vizinhas) {
        return List.of();
    }

    public int getBonusPontos() { return 0; }
    public char getCodigoTipo() { return 'C'; }

    public static void desenharForma(
            GraphicsContext gc,
            double x,
            double y,
            double raio,
            Color cor) {

        double diametro = raio * 2;

        // 1. Corpo principal da bolha
        gc.setFill(cor);
        gc.fillOval(x, y, diametro, diametro);

        // 2. Reflexo simples no canto superior esquerdo
        gc.setFill(Color.rgb(255, 255, 255, 0.45));
        gc.fillOval(x + raio * 0.45, y + raio * 0.35, raio * 0.55, raio * 0.35);

        // 3. Contorno da bolha
        gc.setStroke(Color.rgb(0, 0, 0, 0.45));
        gc.setLineWidth(1.5);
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