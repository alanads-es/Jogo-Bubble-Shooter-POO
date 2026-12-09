package bubbleShooter;

import base.Jogo;
import fases.Fase;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.io.InputStream;

public class JogoBubbleShooter extends Jogo {

    private Projetil projetil;
    private Tabuleiro tabuleiro;
    private Mira mira;
    private SeletorBolhas seletorBolhas;
    private Fase faseAtual;
    private Image imagemFundo;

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

    private void carregarImagemFundo() {
        imagemFundo = null;
        String caminhoFase = faseAtual.getCaminhoImagemFundo();

        try (InputStream is = getClass().getResourceAsStream(caminhoFase)) {
            if (is != null) {
                imagemFundo = new Image(is);
                return;
            }
        } catch (Exception e) {
            System.err.println("Aviso: Erro ao carregar " + caminhoFase + ": " + e.getMessage());
        }

        // Reserva: tenta carregar o fundo genérico caso o da fase ainda não exista
        try (InputStream isPadrao = getClass().getResourceAsStream("/imagens/bg_jogo.png")) {
            if (isPadrao != null) {
                imagemFundo = new Image(isPadrao);
            }
        } catch (Exception e) {
            System.err.println("Aviso: Usando gradiente oceânico padrão.");
        }
    }

    @Override
    public void inicializar(int largura, int altura) {
        super.inicializar(largura, altura);

        carregarImagemFundo();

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

    private void desenharFundo(GraphicsContext gc) {
        if (imagemFundo != null) {
            gc.drawImage(imagemFundo, 0, 0, getLargura(), getAltura());
        } else {
            LinearGradient oceano = new LinearGradient(
                    0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                    new Stop(0.0, Color.web("#0077b6")),
                    new Stop(0.55, Color.web("#023e8a")),
                    new Stop(1.0, Color.web("#03045e"))
            );
            gc.setFill(oceano);
            gc.fillRect(0, 0, getLargura(), getAltura());
        }

        // Painel translúcido na área inferior do lançador
        gc.setFill(Color.rgb(3, 4, 94, 0.55));
        gc.fillRect(0, linhaDerrota, getLargura(), getAltura() - linhaDerrota);
    }

    private void desenharHud(GraphicsContext gc) {
        // Linha limite tracejada em coral-vermelho
        gc.setStroke(Color.web("#ef476f"));
        gc.setLineWidth(2.5);
        gc.setLineDashes(10, 8);
        gc.strokeLine(0, linhaDerrota, getLargura(), linhaDerrota);
        gc.setLineDashes(null);

        // Nome da fase atual no canto inferior esquerdo
        gc.setFill(Color.web("#90e0ef"));
        gc.setFont(Font.font("Quicksand", FontWeight.BOLD, 12));
        gc.fillText("NÍVEL ATUAL", 20, linhaDerrota + 36);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Bubblegum Sans", 20));
        gc.fillText(faseAtual.getNome(), 20, linhaDerrota + 60);
    }

    @Override
    public void desenhar(GraphicsContext gc) {
        desenharFundo(gc);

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

        desenharHud(gc);

        mira.desenhar(gc);

        if (!disparado) {
            seletorBolhas.desenhar(
                    gc,
                    getLargura() / 2.0,
                    getAltura() - 45.0
            );
        } else {
            projetil.desenhar(gc);
        }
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