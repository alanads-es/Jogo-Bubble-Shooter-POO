package fases;

import bubbleShooter.Bolha;
import bubbleShooter.Tabuleiro;
import javafx.scene.paint.Color;
import java.util.Random;

public class Fase1 implements Fase {

    private static final Color[] CORES = {
            Color.RED, Color.YELLOW, Color.BLUE, Color.GREEN, Color.MAGENTA
    };
    private final Random random = new Random();

    private Color sortearCor() {
        return CORES[random.nextInt(CORES.length)];
    }

    @Override
    public String getNome() {
        return "Fase 1 - O Início";
    }

    @Override
    public void montarTabuleiro(Tabuleiro tabuleiro, int larguraTela) {
        int raio = 15;
        int diametro = raio * 2;
        int quantidadeColunas = (int) Math.ceil((double) larguraTela / diametro);

        double espacamento = quantidadeColunas > 1
                ? (larguraTela - diametro) / (double) (quantidadeColunas - 1)
                : diametro;

        for (int linha = 0; linha < 4; linha++) {
            for (int coluna = 0; coluna < quantidadeColunas; coluna++) {
                double x = coluna * espacamento;
                double y = linha * diametro;

                Bolha bolha = new Bolha(x, y, raio, 0, 0);
                bolha.setCor(sortearCor());
                tabuleiro.adicionarBolha(bolha);
            }
        }
    }
}