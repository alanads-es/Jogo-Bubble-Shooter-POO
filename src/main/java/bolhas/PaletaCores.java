package bolhas;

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

    private static final String[] CODIGOS = {"R", "Y", "B", "G", "M"};

    private static final Random RANDOM = new Random();

    public static Color sortearCor() {
        int indice = RANDOM.nextInt(CORES.length);
        return CORES[indice];
    }

    public static String codificarCor(Color cor) {
        for (int i = 0; i < CORES.length; i++) {
            if (CORES[i].equals(cor)) {
                return CODIGOS[i];
            }
        }
        return "B";
    }

    public static Color decodificarCor(String codigo) {
        for (int i = 0; i < CODIGOS.length; i++) {
            if (CODIGOS[i].equalsIgnoreCase(codigo)) {
                return CORES[i];
            }
        }
        return Color.BLUE;
    }
}