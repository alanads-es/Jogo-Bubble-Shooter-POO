package bubbleShooter;

import javafx.scene.paint.Color;
import java.util.Random;

public class PaletaCores {

    private static final Color[] CORES = {
            Color.RED,
            Color.YELLOW,
            Color.BLUE,
            Color.LIMEGREEN,
            Color.MAGENTA
    };

    private static final Random RANDOM = new Random();

    public static Color sortearCor() {
        int indice = RANDOM.nextInt(CORES.length);
        return CORES[indice];
    }
}