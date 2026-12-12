package bolhas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

public class BolhaExplosiva extends Bolha {

    public BolhaExplosiva(double x, double y, double raio, double velX, double velY) {
        super(x, y, raio, velX, velY);
    }

    @Override
    protected boolean isEspecial() { return true; }

    @Override
    public char getCodigoTipo() { return 'X'; }

    @Override
    protected void desenharIconeEspecial(GraphicsContext gc, double centroX, double centroY, double raio) {
        int pontas = 8;
        double[] xs = new double[pontas * 2];
        double[] ys = new double[pontas * 2];
        double raioExterno = raio * 0.62;
        double raioInterno = raio * 0.28;

        for (int i = 0; i < pontas * 2; i++) {
            double angulo = i * Math.PI / pontas;
            double r = (i % 2 == 0) ? raioExterno : raioInterno;
            xs[i] = centroX + Math.cos(angulo) * r;
            ys[i] = centroY + Math.sin(angulo) * r;
        }

        gc.setFill(Color.GOLD);
        gc.fillPolygon(xs, ys, pontas * 2);
        gc.setStroke(Color.DARKRED);
        gc.setLineWidth(1.4);
        gc.strokePolygon(xs, ys, pontas * 2);

        double raioNucleo = raio * 0.22;
        gc.setFill(Color.ORANGERED);
        gc.fillOval(centroX - raioNucleo, centroY - raioNucleo, raioNucleo * 2, raioNucleo * 2);
    }

    @Override
    public List<Bolha> aplicarEfeito(List<Bolha> bolhas, List<Bolha> vizinhas) {
        return new ArrayList<>(vizinhas);
    }
}