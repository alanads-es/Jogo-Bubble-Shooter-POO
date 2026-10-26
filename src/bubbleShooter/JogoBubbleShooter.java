package bubbleShooter;

import base.Jogo;

import java.awt.*;
import java.util.Random;

public class JogoBubbleShooter extends Jogo {

    private Projetil projetil;
    private Bolha bolhas;
    private Estado estado;

    @Override
    public void inicializar(int largura, int altura) {
        super.inicializar(largura, altura);

        Random random = new Random();

        estado = Estado.JOGANDO;

        projetil = new Projetil(largura / 2, 525,
                15, random.nextDouble(2, 4),
                random.nextDouble(2, 4));

        bolhas = new Bolha(largura / 2, altura / 2,
                15, random.nextDouble(2, 4),
                random.nextDouble(2, 4));

    }

    @Override
    public void atualizar() {

    }

    @Override
    public void desenhar(Graphics2D g) {
        projetil.desenhar(g);
        bolhas.desenhar(g);
    }
}
