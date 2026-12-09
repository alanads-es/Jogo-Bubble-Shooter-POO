package bubbleShooter;

import base.Jogo;
import fases.Fase;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;


public class JogoBubbleShooter extends Jogo {

    private Projetil projetil;
    private Tabuleiro tabuleiro;
    private Mira mira;
    private SeletorBolhas seletorBolhas;
    private Fase faseAtual;

    private boolean disparado;
    private static final double VELOCIDADE_PROJETIL = 4.0;

    private Estado estado;
    private double linhaDerrota;

    private boolean mostrarTrajetoria = true;

    private Color sortearCor() {
        return PaletaCores.sortearCor();
    }

    public JogoBubbleShooter(Fase fase) {
        this.faseAtual = fase;
    }

    public void alternarTrajetoria() {
        mostrarTrajetoria = !mostrarTrajetoria;
    }

    public boolean isMostrarTrajetoria() {
        return mostrarTrajetoria;
    }

    @Override
    public void inicializar(int largura, int altura) {
        super.inicializar(largura, altura);

        estado = Estado.JOGANDO;
        linhaDerrota = altura - 130;

        double centroX = largura / 2.0;
        double centroY = altura - 45.0;

        mira = new Mira(centroX, centroY);
        double raioProjetil = 15;

        projetil = new Projetil(
                centroX - raioProjetil,
                centroY - raioProjetil,
                raioProjetil, 0, 0
        );

        seletorBolhas = new SeletorBolhas(
                sortearCor(),
                sortearCor()
        );

        projetil.setCor(seletorBolhas.getCorAtual());

        disparado = false;
        tabuleiro = new Tabuleiro();

        faseAtual.montarTabuleiro(tabuleiro, largura);
    }


    @Override
    public void atualizar() {

        if (estado != Estado.JOGANDO) {
            return;
        }

        seletorBolhas.atualizar();

        if (disparado) {

            for (int i = 0; i < 4; i++) {

                projetil.mover();

                boolean saiuPorBaixo =
                        projetil.tratarBordas(
                                getLargura(),
                                getAltura()
                        );

                if (saiuPorBaixo) {
                    reiniciarProjetil();
                    break;
                }

                if (tabuleiro.encaixarProjetil(projetil)) {
                    reiniciarProjetil();
                    break;
                }
            }
        }

        tabuleiro.atualizar();

        // Verifica se todas as bolhas foram eliminadas.
        if (tabuleiro.getBolhas().isEmpty()) {

            estado = Estado.VITORIA;
            return;
        }

        verificarDerrota();
    }


    private void disparar() {

        if (disparado || estado != Estado.JOGANDO || seletorBolhas.isTrocando()) {
            return;
        }

        projetil.setCor(seletorBolhas.getCorAtual());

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

        seletorBolhas.avancarBolhas(sortearCor());

        projetil = new Projetil(
                centroX - raio,
                centroY - raio,
                raio, 0, 0
        );

        projetil.setCor(seletorBolhas.getCorAtual());

        disparado = false;
    }

    private void verificarDerrota() {

        for (Bolha bolha : tabuleiro.getBolhas()) {

            if (bolha.isEstourando()) {
                continue;
            }

            double parteInferior = bolha.getY() + 2 * bolha.getRaio();

            if (parteInferior >= linhaDerrota) {
                estado = Estado.DERROTA;
                break;
            }
        }
    }


    @Override
    public boolean isGameOver() {
        return estado == Estado.DERROTA;
    }

    @Override
    public boolean isVitoria() {
        return estado == Estado.VITORIA;
    }


    @Override
    public void desenhar(GraphicsContext gc) {
        tabuleiro.desenhar(gc);

        if (mostrarTrajetoria && !disparado
                && estado == Estado.JOGANDO) {

            mira.desenharTrajetoria(
                    gc,
                    projetil.getRaio(),
                    tabuleiro.getBolhas(),
                    getLargura(),
                    getAltura()
            );
        }

        gc.setStroke(Color.RED);
        gc.setLineWidth(3);
        gc.strokeLine(0, linhaDerrota, getLargura(), linhaDerrota);

        if (!disparado) {
            seletorBolhas.desenhar(
                    gc,
                    getLargura() / 2.0,
                    getAltura() - 45.0
            );
        } else {
            projetil.desenhar(gc);
        }

        mira.desenhar(gc);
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

        if (e.getButton() != MouseButton.PRIMARY) {
            return;
        }

        double centroX = getLargura() / 2.0;
        double centroY = getAltura() - 45.0;

        if (!disparado && seletorBolhas.clicouNasBolhas(
                e.getX(),
                e.getY(),
                centroX,
                centroY
        )) {

            if (!seletorBolhas.isTrocando()) {
                seletorBolhas.trocarBolhas();
            }

            return;
        }

        disparar();
    }
}