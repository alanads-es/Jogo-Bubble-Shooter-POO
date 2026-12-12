package bolhas;

import javafx.scene.paint.Color;
import java.util.concurrent.ThreadLocalRandom;

public final class CriarBolhas {

    private static final int CHANCE_EXPLOSIVA = 12;
    private static final int CHANCE_ELIMINADORA = 3;
    private static final int CHANCE_DOURADA = 15;

    private CriarBolhas() {}

    public static Bolha criarAleatoria(double x, double y, double raio, double velX, double velY) {
        int sorteio = ThreadLocalRandom.current().nextInt(1000);
        Bolha bolha;

        if (sorteio < CHANCE_EXPLOSIVA) {
            bolha = new BolhaExplosiva(x, y, raio, velX, velY);
        } else if (sorteio < CHANCE_EXPLOSIVA + CHANCE_ELIMINADORA) {
            bolha = new BolhaEliminadora(x, y, raio, velX, velY);
        } else if (sorteio < CHANCE_EXPLOSIVA + CHANCE_ELIMINADORA + CHANCE_DOURADA) {
            bolha = new BolhaDourada(x, y, raio, velX, velY);
        } else {
            bolha = new Bolha(x, y, raio, velX, velY);
        }

        bolha.setCor(PaletaCores.sortearCor());
        return bolha;
    }

    public static Bolha criarPorCodigo(char tipo, Color cor, double x, double y, double raio) {
        Bolha bolha = switch (tipo) {
            case 'D' -> new BolhaDourada(x, y, raio, 0, 0);
            case 'X' -> new BolhaExplosiva(x, y, raio, 0, 0);
            case 'E' -> new BolhaEliminadora(x, y, raio, 0, 0);
            default -> new Bolha(x, y, raio, 0, 0);
        };
        bolha.setCor(cor);
        return bolha;
    }
}