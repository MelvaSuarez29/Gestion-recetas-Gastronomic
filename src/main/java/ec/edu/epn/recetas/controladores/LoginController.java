package ec.edu.epn.recetas.controladores;

import ec.edu.epn.recetas.HelloApplication;
import ec.edu.epn.recetas.dao.UsuarioDAO;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.sql.SQLException;

public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtClave;
    @FXML private Label lblMensaje;

    private final UsuarioDAO dao = new UsuarioDAO();

    @FXML
    public void ingresar() {
        String usuario = txtUsuario.getText();
        String clave = txtClave.getText();

        if (usuario.isBlank() || clave.isBlank()) {
            lblMensaje.setText("Ingrese Usuario y Contraseña");
            return;
        }
        try{
            if(dao.autenticar(usuario, clave)){
                HelloApplication.abrirPrincipal(usuario);
            }else{
                lblMensaje.setText("Las credenciales ingresadas son Incorrectas. Intente Nuevamente");
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexion o consulta");
            e.printStackTrace();
        } catch (IOException e) {
            lblMensaje.setText("No se pudo abrir la ventana de Login");
            e.printStackTrace();
        } finally {
            txtUsuario.clear();
            txtClave.clear();
        }
    }
}
