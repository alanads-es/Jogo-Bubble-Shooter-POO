package bolhas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class BolhaDourada extends Bolha {

    private static final int BONUS_PONTOS = 100;

    public BolhaDourada(double x, double y, double raio, double velX, double velY) {
        super(x, y, raio, velX, velY);
    }

    @Override
    protected boolean isEspecial() { return true; }

    @Override
    public char getCodigoTipo() { return 'D'; }

    @Override
    protected void desenharIconeEspecial(GraphicsContext gc, double centroX, double centroY, double raio) {
        int pontas = 5;
        double[] xs = new double[pontas * 2];
        double[] ys = new double[pontas * 2];
        double raioExterno = raio * 0.58;
        double raioInterno = raio * 0.26;

        for (int i = 0; i < pontas * 2; i++) {
            double angulo = -Math.PI / 2 + i * Math.PI / pontas;
            double r = (i % 2 == 0) ? raioExterno : raioInterno;
            xs[i] = centroX + Math.cos(angulo) * r;
            ys[i] = centroY + Math.sin(angulo) * r;
        }

        gc.setFill(Color.GOLD);
        gc.fillPolygon(xs, ys, pontas * 2);
        gc.setStroke(Color.rgb(40, 25, 0, 0.85));
        gc.setLineWidth(1.3);
        gc.strokePolygon(xs, ys, pontas * 2);
    }

    @Override
    public int getBonusPontos() { return BONUS_PONTOS; }
}