package bubbleShooter;

import fases.Fase;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;
import javafx.scene.paint.Stop;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.io.InputStream;

public class CenarioJogo {

    private final Fase fase;
    private final double linhaDerrota;
    private final Image imagemFundo;

    public CenarioJogo(Fase fase, double linhaDerrota) {
        this.fase = fase;
        this.linhaDerrota = linhaDerrota;
        this.imagemFundo = carregarImagemFundo();
    }

    private Image carregarImagemFundo() {
        Image img = tentarCarregar(fase.getCaminhoImagemFundo());
        return (img != null) ? img : tentarCarregar("/imagens/bg_jogo.png");
    }

    private Image tentarCarregar(String caminho) {
        try (InputStream is = getClass().getResourceAsStream(caminho)) {
            return (is != null) ? new Image(is) : null;
        } catch (Exception e) {
            return null;
        }
    }

    public void desenharFundo(GraphicsContext gc, int largura, int altura) {
        if (imagemFundo != null) {
            gc.drawImage(imagemFundo, 0, 0, largura, altura);
        } else {
            LinearGradient oceano = new LinearGradient(
                    0, 0, 0, 1, true, CycleMethod.NO_CYCLE,
                    new Stop(0.0, Color.web("#0077b6")),
                    new Stop(0.55, Color.web("#023e8a")),
                    new Stop(1.0, Color.web("#03045e"))
            );
            gc.setFill(oceano);
            gc.fillRect(0, 0, largura, altura);
        }

        gc.setFill(Color.rgb(3, 4, 94, 0.55));
        gc.fillRect(0, linhaDerrota, largura, altura - linhaDerrota);
    }

    public void desenharHud(GraphicsContext gc, int largura) {
        gc.setStroke(Color.web("#ef476f"));
        gc.setLineWidth(2.5);
        gc.setLineDashes(10, 8);
        gc.strokeLine(0, linhaDerrota, largura, linhaDerrota);
        gc.setLineDashes(null);

        gc.setFill(Color.web("#90e0ef"));
        gc.setFont(Font.font("Quicksand", FontWeight.BOLD, 12));
        gc.fillText("NÍVEL ATUAL", 20, linhaDerrota + 36);

        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("Bubblegum Sans", 20));
        gc.fillText(fase.getNome(), 20, linhaDerrota + 60);
    }
}