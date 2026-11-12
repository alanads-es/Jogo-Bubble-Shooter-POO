package bubbleShooter;

import base.Jogo;
import fases.Fase;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import java.util.Random;

public class JogoBubbleShooter extends Jogo {

    private Projetil projetil;
    private Tabuleiro tabuleiro;
    private Mira mira;
    private Fase faseAtual;

    private boolean disparado;
    private static final double VELOCIDADE_PROJETIL = 4.0;

    private Estado estado;
    private double linhaDerrota;

    private static final Color[] CORES = {
            Color.RED, Color.YELLOW, Color.BLUE, Color.GREEN, Color.MAGENTA
    };

    private final Random random = new Random();

    private Color sortearCor() {
        return CORES[random.nextInt(CORES.length)];
    }

    public JogoBubbleShooter(Fase fase) {
        this.faseAtual = fase;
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

        projetil.setCor(sortearCor());
        disparado = false;
        int raio = 15;
        int diametro = raio * 2;

        tabuleiro = new Tabuleiro();

        int quantidadeColunas = (int) Math.ceil((double) largura / diametro);

        double espacamento = quantidadeColunas > 1
                ? (largura - diametro) / (double) (quantidadeColunas - 1)
                : diametro;

        for (int linha = 0; linha < 5; linha++) {
            for (int coluna = 0; coluna < quantidadeColunas; coluna++) {
                double x = coluna * espacamento;
                double y = linha * diametro;

                Bolha bolha = new Bolha(x, y, raio, 0, 0);
                bolha.setCor(sortearCor());
                tabuleiro.adicionarBolha(bolha);
            }
        }

        tabuleiro.testarVizinhos();
    }

    @Override
    public void atualizar() {
        if (estado != Estado.JOGANDO) {
            tabuleiro.atualizar();
            return;
        }
        if (disparado) {
            for (int i = 0; i < 4; i++) {
                projetil.mover();
                boolean saiuPorBaixo = projetil.tratarBordas(getLargura(), getAltura());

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
        verificarDerrota();
    }

    private void disparar() {

        if (disparado || estado != Estado.JOGANDO) {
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
                raio, 0, 0
        );

        projetil.setCor(sortearCor());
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
    public void desenhar(GraphicsContext gc) {
        tabuleiro.desenhar(gc);
        gc.setStroke(Color.RED);
        gc.setLineWidth(3);
        gc.strokeLine(0, linhaDerrota, getLargura(), linhaDerrota);
        projetil.desenhar(gc);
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
        if (e.getButton() == MouseButton.PRIMARY) {
            disparar();
        }
    }
}