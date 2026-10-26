package bubbleShooter;

import java.awt.*;

public class Projetil extends Bolha {

    public Projetil(double x, double y, double raio,
                    double velX, double velY) {
        super(x, y, raio, velX, velY);
    }

    @Override
    public void desenhar(Graphics2D g) {
        g.setColor(Color.BLACK);

        g.drawOval(
                (int) getX(),
                (int) getY(),
                (int) (getRaio() * 2),
                (int) (getRaio() * 2)
        );
    }
}
