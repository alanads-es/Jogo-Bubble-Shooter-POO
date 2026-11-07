package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;

public class Projetil extends Bolha {

    public Projetil(double x, double y, double raio,
                    double velX, double velY) {
        super(x, y, raio, velX, velY);
    }

    @Override
    public void desenhar(GraphicsContext gc) {
        super.desenhar(gc);
    }
}
