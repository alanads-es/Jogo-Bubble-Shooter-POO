
package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SeletorBolhas {

    private Color corAtual;
    private Color corSeguinte;

    private boolean trocando = false;
    private double progresso = 0;

    private static final double VELOCIDADE_TROCA = 0.08;

    private static final double RAIO_ATUAL = 15;
    private static final double RAIO_SEGUINTE = 12;

    public SeletorBolhas(Color corAtual, Color corSeguinte) {
        this.corAtual = corAtual;
        this.corSeguinte = corSeguinte;
    }

    public void avancarBolhas(Color novaCor) {

        if (trocando) {
            return;
        }

        corAtual = corSeguinte;
        corSeguinte = novaCor;
    }

    public Color getCorAtual() {
        return corAtual;
    }

    public Color getCorSeguinte() {
        return corSeguinte;
    }

    public boolean trocarBolhas() {

        if (trocando) {
            return false;
        }

        trocando = true;
        progresso = 0;

        return true;
    }

    public void atualizar() {

        if (!trocando) {
            return;
        }

        progresso += VELOCIDADE_TROCA;

        if (progresso >= 1) {

            progresso = 1;

            Color temporaria = corAtual;
            corAtual = corSeguinte;
            corSeguinte = temporaria;

            trocando = false;
        }
    }

    public boolean isTrocando() {
        return trocando;
    }

    public boolean clicouNasBolhas(
            double mouseX,
            double mouseY,
            double centroX,
            double centroY) {

        double distanciaAtual = Math.hypot(
                mouseX - centroX,
                mouseY - centroY
        );

        double distanciaSeguinte = Math.hypot(
                mouseX - (centroX + 55),
                mouseY - centroY
        );

        return distanciaAtual <= 20 || distanciaSeguinte <= 17;
    }

    public void desenhar(
            GraphicsContext gc,
            double centroX,
            double centroY) {

        if (trocando) {

            double angulo = progresso * Math.PI;

            double meioX = centroX + 27.5;

            double atualX = meioX - 27.5 * Math.cos(angulo);
            double atualY = centroY - 20 * Math.sin(angulo);

            double seguinteX = meioX + 27.5 * Math.cos(angulo);
            double seguinteY = centroY + 20 * Math.sin(angulo);

            Bolha.desenharForma(
                    gc,
                    atualX - RAIO_ATUAL,
                    atualY - RAIO_ATUAL,
                    RAIO_ATUAL,
                    corAtual
            );

            Bolha.desenharForma(
                    gc,
                    seguinteX - RAIO_SEGUINTE,
                    seguinteY - RAIO_SEGUINTE,
                    RAIO_SEGUINTE,
                    corSeguinte
            );

        } else {

            Bolha.desenharForma(
                    gc,
                    centroX - RAIO_ATUAL,
                    centroY - RAIO_ATUAL,
                    RAIO_ATUAL,
                    corAtual
            );

            Bolha.desenharForma(
                    gc,
                    centroX + 55 - RAIO_SEGUINTE,
                    centroY - RAIO_SEGUINTE,
                    RAIO_SEGUINTE,
                    corSeguinte
            );
        }
    }
}
