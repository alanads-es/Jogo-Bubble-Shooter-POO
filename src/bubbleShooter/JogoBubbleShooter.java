package bubbleShooter;

import base.Jogo;

import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.ArrayList;


public class JogoBubbleShooter extends Jogo {

    private Projetil projetil;
    private ArrayList<Bolha> bolhas;
    private Mira mira;

    private boolean disparado;

    private static final double VELOCIDADE_PROJETIL = 7.0;

    @Override
    public void inicializar(int largura, int altura) {
        super.inicializar(largura, altura);

        double centroX = largura / 2.0;
        double centroY = altura - 45.0;

        // Cria a mira na parte inferior da tela.
        mira = new Mira(centroX, centroY);

        // Cria o projétil parado no centro.
        double raioProjetil = 15;

        projetil = new Projetil(
                centroX - raioProjetil,
                centroY - raioProjetil,
                raioProjetil,
                0,
                0
        );

        disparado = false;

        // Cria as bolhas do cenário.
        bolhas = new ArrayList<>();

        int raio = 15;
        int quantidade = 4;
        int espacamento = raio * 2;

        int inicioX = (largura - quantidade * espacamento) / 2;
        int y = altura / 2;

        for (int i = 0; i < quantidade; i++) {
            bolhas.add(new Bolha(
                    inicioX + i * espacamento,
                    y,
                    raio,
                    0,
                    0
            ));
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
            }
        }
    }

    @Override
    public void desenhar(Graphics2D g) {
        // Desenha as bolhas do cenário.
        for (Bolha bolha : bolhas) {
            bolha.desenhar(g);
        }

        // Desenha o projétil e a mira.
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
        // Impede disparar outra bolha enquanto a atual está em movimento.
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
        double raio = projetil.getRaio();

        projetil.setX(centroX - raio);
        projetil.setY(centroY - raio);

        projetil.setVelX(0);
        projetil.setVelY(0);

        disparado = false;
    }
}
