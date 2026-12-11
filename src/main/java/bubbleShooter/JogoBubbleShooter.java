package bubbleShooter;

import base.Jogo;
import fases.Fase;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class JogoBubbleShooter extends Jogo {

    private static final double VELOCIDADE_PROJETIL = 4.0;
    private static final double RAIO_BOLHA = 15.0;
    private static final int TIROS_PARA_DESCER = 6;

    private final Fase faseAtual;
    private Projetil projetil;
    private Tabuleiro tabuleiro;
    private Mira mira;
    private SeletorBolhas seletorBolhas;
    private CenarioJogo cenario;

    private Estado estado;
    private double linhaDerrota;
    private boolean disparado;
    private boolean mostrarTrajetoria = true;
    private int contadorTiros = 0;

    public JogoBubbleShooter(Fase fase) {
        this.faseAtual = fase;
    }

    public void alternarTrajetoria() { mostrarTrajetoria = !mostrarTrajetoria; }
    public boolean isMostrarTrajetoria() { return mostrarTrajetoria; }

    @Override
    public void inicializar(int largura, int altura) {
        super.inicializar(largura, altura);

        estado = Estado.JOGANDO;
        contadorTiros = 0;
        linhaDerrota = altura - 130;
        cenario = new CenarioJogo(faseAtual, linhaDerrota);

        mira = new Mira(largura / 2.0, altura - 45.0);
        seletorBolhas = new SeletorBolhas(PaletaCores.sortearCor(), PaletaCores.sortearCor());
        tabuleiro = new Tabuleiro();
        faseAtual.montarTabuleiro(tabuleiro, largura);

        prepararNovoProjetil();
    }

    @Override
    public void atualizar() {
        if (estado != Estado.JOGANDO) return;

        seletorBolhas.atualizar();
        if (disparado) atualizarProjetil();
        tabuleiro.atualizar();

        if (tabuleiro.getBolhas().isEmpty()) {
            estado = Estado.VITORIA;
            return;
        }
        verificarDerrota();
    }

    private void atualizarProjetil() {
        for (int i = 0; i < 4; i++) {
            projetil.mover();
            if (projetil.tratarBordas(getLargura(), getAltura()) || tabuleiro.encaixarProjetil(projetil)) {
                seletorBolhas.avancarBolhas(PaletaCores.sortearCor());
                prepararNovoProjetil();

                if (temBolhasAtivas()) {
                    contadorTiros++;
                    if (contadorTiros >= TIROS_PARA_DESCER) {
                        contadorTiros = 0;
                        if (tabuleiro.descerNovaLinha(linhaDerrota)) {
                            estado = Estado.DERROTA;
                        }
                    }
                }
                break;
            }
        }
    }

    private boolean temBolhasAtivas() {
        for (Bolha bolha : tabuleiro.getBolhas()) {
            if (!bolha.isEstourando()) {
                return true;
            }
        }
        return false;
    }

    private void prepararNovoProjetil() {
        double centroX = getLargura() / 2.0;
        double centroY = getAltura() - 45.0;

        projetil = new Projetil(centroX - RAIO_BOLHA, centroY - RAIO_BOLHA, RAIO_BOLHA, 0, 0);
        projetil.setCor(seletorBolhas.getCorAtual());
        disparado = false;
    }

    private void disparar() {
        if (disparado || estado != Estado.JOGANDO || seletorBolhas.isTrocando()) return;

        double angulo = mira.getAngulo();
        projetil.setCor(seletorBolhas.getCorAtual());
        projetil.setVelX(VELOCIDADE_PROJETIL * Math.cos(angulo));
        projetil.setVelY(VELOCIDADE_PROJETIL * Math.sin(angulo));
        disparado = true;
    }

    private void verificarDerrota() {
        for (Bolha bolha : tabuleiro.getBolhas()) {
            if (!bolha.isEstourando() && bolha.getY() + 2 * bolha.getRaio() >= linhaDerrota) {
                estado = Estado.DERROTA;
                break;
            }
        }
    }

    @Override
    public void desenhar(GraphicsContext gc) {
        cenario.desenharFundo(gc, getLargura(), getAltura());
        tabuleiro.desenhar(gc);

        if (mostrarTrajetoria && !disparado && estado == Estado.JOGANDO) {
            mira.desenharTrajetoria(gc, projetil.getRaio(), tabuleiro.getBolhas(), getLargura(), getAltura());
        }

        cenario.desenharHud(gc, getLargura());
        mira.desenhar(gc);

        seletorBolhas.desenhar(gc, getLargura() / 2.0, getAltura() - 45.0, !disparado);

        if (disparado) {
            projetil.desenhar(gc);
        }
    }

    @Override public boolean isGameOver() { return estado == Estado.DERROTA; }
    @Override public boolean isVitoria() { return estado == Estado.VITORIA; }

    public void alternarPausa() {
        if (estado == Estado.JOGANDO) {
            estado = Estado.PAUSADO;
        } else if (estado == Estado.PAUSADO) {
            estado = Estado.JOGANDO;
        }
    }

    public boolean isPausado() {
        return estado == Estado.PAUSADO;
    }

    public void trocarBolhaAtual() {
        if (estado == Estado.JOGANDO && !disparado && !seletorBolhas.isTrocando()) {
            seletorBolhas.trocarBolhas();
        }
    }

    @Override public void mouseMovido(MouseEvent e) { mira.atualizarAngulo(e.getX(), e.getY()); }
    @Override public void mouseArrastado(MouseEvent e) { mira.atualizarAngulo(e.getX(), e.getY()); }

    @Override
    public void mousePressionado(MouseEvent e) {
        if (estado != Estado.JOGANDO) return;

        if (e.getButton() == MouseButton.SECONDARY) {
            trocarBolhaAtual();
            return;
        }

        if (e.getButton() != MouseButton.PRIMARY) return;

        double centroX = getLargura() / 2.0;
        double centroY = getAltura() - 45.0;

        if (!disparado && seletorBolhas.clicouNasBolhas(e.getX(), e.getY(), centroX, centroY)) {
            trocarBolhaAtual();
            return;
        }

        disparar();
    }
}