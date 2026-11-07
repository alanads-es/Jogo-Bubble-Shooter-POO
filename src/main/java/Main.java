import javafx.application.Application;
import javafx.stage.Stage;
import telas.GerenciadorTelas;

public class Main extends Application {

    /* Iniciem o jogo pelo Launcher e não pelo Main */

    @Override
    public void start(Stage estagioPrincipal) {
        estagioPrincipal.setTitle("Bubble Shooter");

        GerenciadorTelas gerenciador = new GerenciadorTelas(estagioPrincipal);
        gerenciador.mostrarMenu();

        estagioPrincipal.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
