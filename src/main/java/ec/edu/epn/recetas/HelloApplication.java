package ec.edu.epn.recetas;

import ec.edu.epn.recetas.controladores.RecetasController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    private static Stage ventana;

    @Override
    public void start(Stage stage) throws IOException {
        ventana = stage;
        abrirLogin();
    }

    public static void abrirLogin() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("login-view.fxml"));
        ventana.setScene(new Scene(loader.load(), 252.0, 270.0));
        ventana.setTitle("Recetario - Acceso");
        ventana.show();
    }

    public static void abrirPrincipal(String usuario) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("recetas-view.fxml"));
        Scene escena = new Scene(loader.load(), 840, 600);
        RecetasController controller = loader.getController();
        controller.setUsuario(usuario);
        ventana.setScene(escena);
        ventana.setTitle("Recetario de cocina");
        ventana.show();
    }
}
