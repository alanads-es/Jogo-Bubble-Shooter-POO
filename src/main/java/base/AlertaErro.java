package base;

import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

public class AlertaErro {

    public static void exibir(String titulo, String mensagem) {
        Platform.runLater(() -> {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle(titulo);
            alerta.setHeaderText(null);
            alerta.setContentText(mensagem);
            alerta.show();
        });
    }
}