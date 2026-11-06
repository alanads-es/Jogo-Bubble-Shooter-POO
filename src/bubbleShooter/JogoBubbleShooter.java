package bubbleShooter;

import base.Jogo;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.util.Random;

public class JogoBubbleShooter extends Jogo {

    private Projetil projetil;
    private Tabuleiro tabuleiro;
    private Mira mira;

    private boolean disparado;

    private static final double VELOCIDADE_PROJETIL = 7.0;

    private static final Color[] CORES = {
            Color.RED,
            Color.YELLOW,
            Color.BLUE,
            Color.GREEN,
            Color.MAGENTA
    };

    private final Random random = new Random();

    private Color sortearCor() {
        return CORES[random.nextInt(CORES.length)];
    }

    @Override
    public void inicializar(int largura, int altura) {
        super.inicializar(largura, altura);

        double centroX = largura / 2.0;
        double centroY = altura - 45.0;

        mira = new Mira(centroX, centroY);

        double raioProjetil = 15;

        projetil = new Projetil(
                centroX - raioProjetil,
                centroY - raioProjetil,
                raioProjetil,
                0,
                0
        );

        projetil.setCor(sortearCor());

        disparado = false;

        int raio = 15;
        int linhas = 10;
        int colunas = 8;

        int larguraTabuleiro = colunas * raio * 2 + raio;
        int inicioX = (largura - larguraTabuleiro) / 2;
        int inicioY = 50;

        tabuleiro = new Tabuleiro(
                linhas,
                colunas,
                raio,
                inicioX,
                inicioY
        );

        // Preenche as cinco primeiras fileiras com bolhas coloridas.
        for (int linha = 0; linha < 5; linha++) {
            for (int coluna = 0; coluna < colunas; coluna++) {

                Bolha bolha = new Bolha(0, 0, raio, 0, 0);

                bolha.setCor(sortearCor());

                tabuleiro.adicionarBolha(linha, coluna, bolha);
            }
        }
    }

    @Override
    public void atualizar() {
        if (disparado) {

            projetil.mover();

            boolean saiuPorBaixo = projetil.tratarBordas(
                    getLargura(),
                    getAltura()
            );

            if (saiuPorBaixo) {
                reiniciarProjetil();

            } else if (tabuleiro.encaixarProjetil(projetil)) {
                reiniciarProjetil();
            }
        }
    }

    @Override
    public void desenhar(Graphics2D g) {
        tabuleiro.desenhar(g);
        projetil.desenhar(g);
        mira.desenhar(g);
    }

    @Override
    public void mouseMovido(MouseEvent e) {
        mira.atualizarAngulo(e.getX(), e.getY());
    }

    @Override
    public void mouseArrastado(MouseEvent e) {
        mira.atualizarAngulo(e.getX(), e.getY());
    }

    @Override
    public void mousePressionado(MouseEvent e) {
        if (e.getButton() == MouseEvent.BUTTON1) {
            disparar();
        }
    }

    private void disparar() {
        if (disparado) {
            return;
        }

        double angulo = mira.getAngulo();

        double velX = VELOCIDADE_PROJETIL * Math.cos(angulo);
        double velY = VELOCIDADE_PROJETIL * Math.sin(angulo);

        projetil.setVelX(velX);
        projetil.setVelY(velY);

        disparado = true;
    }

    private void reiniciarProjetil() {
        double centroX = getLargura() / 2.0;
        double centroY = getAltura() - 45.0;
        double raio = 15;

        projetil = new Projetil(
                centroX - raio,
                centroY - raio,
                raio,
                0,
                0
        );

        projetil.setCor(sortearCor());

        disparado = false;
    }
}