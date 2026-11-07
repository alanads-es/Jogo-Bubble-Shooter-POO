import base.Janela;
import bubbleShooter.JogoBubbleShooter;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage estagioPrincipal) {
        JogoBubbleShooter jogo = new JogoBubbleShooter();
        Janela janela = new Janela(jogo, 800, 600);

        StackPane raiz = new StackPane(janela.getCanvas());

        Scene cena = new Scene(raiz, 800, 600);

        estagioPrincipal.setTitle("Bubble Shooter");
        estagioPrincipal.setScene(cena);
        estagioPrincipal.show();

        janela.iniciar();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
