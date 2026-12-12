package bolhas;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.ArrayList;
import java.util.List;

public class BolhaEliminadora extends Bolha {

    public BolhaEliminadora(double x, double y, double raio, double velX, double velY) {
        super(x, y, raio, velX, velY);
    }

    @Override
    protected boolean isEspecial() { return true; }

    @Override
    public char getCodigoTipo() { return 'E'; }

    @Override
    protected void desenharIconeEspecial(GraphicsContext gc, double centroX, double centroY, double raio) {
        double raioAnel = raio * 0.42;
        double haste = raio * 0.62;

        gc.setStroke(Color.rgb(15, 23, 42, 0.85));
        gc.setLineWidth(2.6);
        gc.strokeOval(centroX - raioAnel, centroY - raioAnel, raioAnel * 2, raioAnel * 2);
        gc.strokeLine(centroX - haste, centroY, centroX + haste, centroY);
        gc.strokeLine(centroX, centroY - haste, centroX, centroY + haste);

        gc.setStroke(Color.WHITE);
        gc.setLineWidth(1.4);
        gc.strokeOval(centroX - raioAnel, centroY - raioAnel, raioAnel * 2, raioAnel * 2);
        gc.strokeLine(centroX - haste, centroY, centroX + haste, centroY);
        gc.strokeLine(centroX, centroY - haste, centroX, centroY + haste);
    }

    @Override
    public List<Bolha> aplicarEfeito(List<Bolha> bolhas, List<Bolha> vizinhas) {
        List<Bolha> mesmaCor = new ArrayList<>();
        for (Bolha bolha : bolhas) {
            if (getCor().equals(bolha.getCor())) {
                mesmaCor.add(bolha);
            }
        }
        return mesmaCor;
    }
}