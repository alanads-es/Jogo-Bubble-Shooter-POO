package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import java.util.List;

public class Mira {

    private double x;
    private double y;
    private double angulo;

    private static final double LIMITE_ANGULO = Math.toRadians(5);

    public Mira(double x, double y) {
        this.x = x;
        this.y = y;
        this.angulo = -Math.PI / 2;
    }

    public void atualizarAngulo(double mouseX, double mouseY) {
        double novoAngulo = Math.atan2(mouseY - y, mouseX - x);

        if (novoAngulo > 0) {
            if (novoAngulo < Math.PI / 2) {
                novoAngulo = -LIMITE_ANGULO;
            } else {
                novoAngulo = -Math.PI + LIMITE_ANGULO;
            }
        }

        if (novoAngulo > -LIMITE_ANGULO) {
            novoAngulo = -LIMITE_ANGULO;
        }

        if (novoAngulo < -Math.PI + LIMITE_ANGULO) {
            novoAngulo = -Math.PI + LIMITE_ANGULO;
        }

        angulo = novoAngulo;
    }

    public void desenhar(GraphicsContext gc) {
        // Base decorativa do lançador ao redor da bolha
        gc.setFill(Color.rgb(2, 62, 138, 0.55));
        gc.fillOval(x - 24, y - 24, 48, 48);

        gc.setStroke(Color.rgb(144, 224, 239, 0.75));
        gc.setLineWidth(2);
        gc.strokeOval(x - 24, y - 24, 48, 48);

        // Seta de mira luminosa
        int tamanho = 62;
        int tamanhoPonta = 12;

        double fimX = x + tamanho * Math.cos(angulo);
        double fimY = y + tamanho * Math.sin(angulo);

        gc.setStroke(Color.rgb(144, 224, 239, 0.95));
        gc.setLineWidth(3.5);
        gc.strokeLine(x, y, fimX, fimY);

        double anguloEsquerda = angulo + Math.toRadians(150);
        double anguloDireita = angulo - Math.toRadians(150);

        gc.strokeLine(fimX, fimY,
                fimX + tamanhoPonta * Math.cos(anguloEsquerda),
                fimY + tamanhoPonta * Math.sin(anguloEsquerda));

        gc.strokeLine(fimX, fimY,
                fimX + tamanhoPonta * Math.cos(anguloDireita),
                fimY + tamanhoPonta * Math.sin(anguloDireita));
    }

    public void desenharTrajetoria(
            GraphicsContext gc,
            double raioProjetil,
            List<Bolha> bolhas,
            int largura,
            int altura) {

        double px = x;
        double py = y;

        double direcaoX = Math.cos(angulo);
        double direcaoY = Math.sin(angulo);

        double passo = 2.0;
        double distanciaPonto = 0;

        double pontaX = px;
        double pontaY = py;

        gc.setFill(Color.rgb(202, 240, 248, 0.75));

        for (int i = 0; i < 3000; i++) {

            double proximoX = px + direcaoX * passo;
            double proximoY = py + direcaoY * passo;

            if (proximoX < raioProjetil) {
                proximoX = raioProjetil;
                direcaoX = Math.abs(direcaoX);
            } else if (proximoX > largura - raioProjetil) {
                proximoX = largura - raioProjetil;
                direcaoX = -Math.abs(direcaoX);
            }

            if (proximoY < raioProjetil) {
                proximoY = raioProjetil;
                direcaoY = Math.abs(direcaoY);
            }

            boolean colidiu = false;

            for (Bolha bolha : bolhas) {

                if (bolha.isEstourando()) {
                    continue;
                }

                double bolhaX = bolha.getX() + bolha.getRaio();
                double bolhaY = bolha.getY() + bolha.getRaio();

                double dx = proximoX - bolhaX;
                double dy = proximoY - bolhaY;

                double distancia = Math.sqrt(dx * dx + dy * dy);
                double distanciaMinima = raioProjetil + bolha.getRaio();

                if (distancia <= distanciaMinima) {
                    colidiu = true;
                    break;
                }
            }

            double deslocamento = Math.sqrt(
                    Math.pow(proximoX - px, 2)
                            + Math.pow(proximoY - py, 2)
            );

            distanciaPonto += deslocamento;

            if (colidiu) {
                break;
            }

            px = proximoX;
            py = proximoY;

            pontaX = px;
            pontaY = py;

            if (distanciaPonto >= 14) {
                gc.fillOval(px - 2.5, py - 2.5, 5, 5);
                distanciaPonto = 0;
            }
        }

        double anguloSeta = Math.atan2(direcaoY, direcaoX);
        double tamanhoPonta = 10;

        gc.setStroke(Color.rgb(202, 240, 248, 0.85));
        gc.setLineWidth(2);

        double esquerda = anguloSeta + Math.toRadians(150);
        double direita = anguloSeta - Math.toRadians(150);

        gc.strokeLine(
                pontaX, pontaY,
                pontaX + tamanhoPonta * Math.cos(esquerda),
                pontaY + tamanhoPonta * Math.sin(esquerda)
        );

        gc.strokeLine(
                pontaX, pontaY,
                pontaX + tamanhoPonta * Math.cos(direita),
                pontaY + tamanhoPonta * Math.sin(direita)
        );
    }

    public double getAngulo() {
        return angulo;
    }
}