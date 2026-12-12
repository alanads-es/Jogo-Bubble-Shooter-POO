package bubbleShooter;

import bolhas.Bolha;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class SeletorBolhas {

    private static final double RAIO_ATUAL = 15.0;
    private static final double RAIO_PROXIMA = 10.0;
    private static final double DISTANCIA_PROXIMA = 45.0;
    private static final double VELOCIDADE_ANIMACAO = 0.12;

    private Color corAtual;
    private Color corProxima;
    private Color corNovaProxima;

    private boolean trocando = false;
    private boolean avancando = false;
    private double progresso = 0.0;

    public SeletorBolhas(Color corAtual, Color corProxima) {
        this.corAtual = corAtual;
        this.corProxima = corProxima;
    }

    public void atualizar() {
        if (!trocando && !avancando) return;

        progresso += VELOCIDADE_ANIMACAO;
        if (progresso >= 1.0) {
            if (trocando) {
                Color temp = corAtual;
                corAtual = corProxima;
                corProxima = temp;
                trocando = false;
            } else {
                corAtual = corProxima;
                corProxima = corNovaProxima;
                avancando = false;
            }
            progresso = 0.0;
        }
    }

    public void trocarBolhas() {
        if (!isTrocando()) {
            trocando = true;
            progresso = 0.0;
        }
    }

    public void avancarBolhas(Color novaCorProxima) {
        this.corNovaProxima = novaCorProxima;
        this.avancando = true;
        this.trocando = false;
        this.progresso = 0.0;
    }

    public boolean clicouNasBolhas(double mouseX, double mouseY, double centroX, double centroY) {
        double distAtual = Math.hypot(mouseX - centroX, mouseY - centroY);
        double distProxima = Math.hypot(mouseX - (centroX + DISTANCIA_PROXIMA), mouseY - centroY);
        return distAtual <= RAIO_ATUAL + 4 || distProxima <= RAIO_PROXIMA + 5;
    }

    public void desenhar(GraphicsContext gc, double centroX, double centroY, boolean mostrarAtual) {
        if (trocando) {
            desenharTroca(gc, centroX, centroY);
            return;
        }

        if (avancando) {
            desenharAvanco(gc, centroX, centroY);
            return;
        }

        // Próxima bolha (reserva) sempre visível à direita
        Bolha.desenharForma(
                gc,
                centroX + DISTANCIA_PROXIMA - RAIO_PROXIMA,
                centroY - RAIO_PROXIMA,
                RAIO_PROXIMA,
                corProxima
        );

        // Bolha atual no centro do lançador (oculta apenas enquanto o projétil voa)
        if (mostrarAtual) {
            Bolha.desenharForma(
                    gc,
                    centroX - RAIO_ATUAL,
                    centroY - RAIO_ATUAL,
                    RAIO_ATUAL,
                    corAtual
            );
        }
    }

    private void desenharTroca(GraphicsContext gc, double centroX, double centroY) {
        double xAtual = centroX + DISTANCIA_PROXIMA * progresso;
        double rAtual = RAIO_ATUAL + (RAIO_PROXIMA - RAIO_ATUAL) * progresso;

        double xProx = (centroX + DISTANCIA_PROXIMA) - DISTANCIA_PROXIMA * progresso;
        double rProx = RAIO_PROXIMA + (RAIO_ATUAL - RAIO_PROXIMA) * progresso;

        Bolha.desenharForma(gc, xProx - rProx, centroY - rProx, rProx, corProxima);
        Bolha.desenharForma(gc, xAtual - rAtual, centroY - rAtual, rAtual, corAtual);
    }

    private void desenharAvanco(GraphicsContext gc, double centroX, double centroY) {
        // 1. Nova bolha de reserva surge crescendo no espaço vazio da direita
        double rNova = RAIO_PROXIMA * progresso;
        if (rNova > 0) {
            Bolha.desenharForma(
                    gc,
                    centroX + DISTANCIA_PROXIMA - rNova,
                    centroY - rNova,
                    rNova,
                    corNovaProxima
            );
        }

        // 2. Antiga bolha reserva desliza para o centro e cresce até o tamanho principal
        double xProx = (centroX + DISTANCIA_PROXIMA) - DISTANCIA_PROXIMA * progresso;
        double rProx = RAIO_PROXIMA + (RAIO_ATUAL - RAIO_PROXIMA) * progresso;
        Bolha.desenharForma(gc, xProx - rProx, centroY - rProx, rProx, corProxima);
    }

    public Color getCorAtual() {
        return avancando ? corProxima : corAtual;
    }

    public Color getCorProxima() {
        return corProxima;
    }

    public Color getCorAtualEfetiva() {
        return avancando ? corProxima : corAtual;
    }

    public Color getCorProximaEfetiva() {
        return avancando ? corNovaProxima : corProxima;
    }

    public boolean isTrocando() {
        return trocando || avancando;
    }
}