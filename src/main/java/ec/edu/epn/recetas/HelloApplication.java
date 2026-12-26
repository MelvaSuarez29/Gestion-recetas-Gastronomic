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
        abrirlogin();
    }
    public static void abrirlogin() throws IOException{
        FXMLLoader loader = new FXMLLoader(
                HelloApplication.class.getResource("login-view.fxml"));
        ventana.setScene(new Scene(loader.load(), 252.0, 270.0));
        ventana.setTitle("Recetas Login");
        ventana.show();
    }

    public static void abrirPrincipal(String usuario) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("recetas-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 840.0, 600.0);
        RecetasController controller = fxmlLoader.getController();
        ventana.setTitle("Recetario de Cocina");
        ventana.setScene(scene);
        ventana.show();
    }
    public static void main(String[] args) {
        launch(args);
    }
}
