package ec.edu.epn.recetas.controladores;

import ec.edu.epn.recetas.HelloApplication;
import ec.edu.epn.recetas.dao.RecetaDAO;
import ec.edu.epn.recetas.excepciones.PorcionesInvalidasException;
import ec.edu.epn.recetas.modelos.Receta;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.sql.SQLException;


public class RecetasController {

    @FXML private Label lblUsuario, lblMensaje;
    @FXML private TableView<Receta> tabla;
    @FXML private TableColumn<Receta, Integer> colId, colPorciones;
    @FXML private TableColumn<Receta, String> colNombre, colIngrediente, colDificultad;
    @FXML private TextField txtNombre, txtIngrediente, txtPorciones;
    @FXML private ComboBox<String> cmbDificultad;

    private final RecetaDAO dao = new RecetaDAO();

    @FXML
    private void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colIngrediente.setCellValueFactory(new PropertyValueFactory<>("ingrediente"));
        colPorciones.setCellValueFactory(new PropertyValueFactory<>("porciones"));
        colDificultad.setCellValueFactory(
                new PropertyValueFactory<>("dificultad"));
        cmbDificultad.getItems().setAll("Básica", "Media", "Avanzada");
        cmbDificultad.setValue("Básica");
        tabla.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, actual) -> {
                    if (actual != null) llenarFormulario(actual);
                });
        recargar();
    }

    private void llenarFormulario(Receta registro) {
        txtNombre.setText(registro.getNombre());
        txtIngrediente.setText(registro.getIngrediente());
        txtPorciones.setText(String.valueOf(registro.getPorciones()));
        cmbDificultad.setValue(registro.getDificultad());
    }
    private Receta leerFormulario(int id) {
        return new Receta(id, txtNombre.getText().trim(),
                txtIngrediente.getText().trim(),
                Integer.parseInt(txtPorciones.getText().trim()),
                cmbDificultad.getValue());
    }
    private void refrescar(String mensaje) {
        try {
            tabla.getItems().setAll(dao.listar());
            limpiar();
            lblMensaje.setText(mensaje + " Registros: "
                    + tabla.getItems().size());
        } catch (SQLException e) {
            error(mensaje + " No se pudo recargar la tabla.", e);
        }
    }

    public void setUsuario(String usuario) {
        lblUsuario.setText("Sesión: "+usuario);
    }

    @FXML
    private void insertar() {
        try {
            int filas = dao.insertar(leerFormulario(0));
            refrescar("Insertadas: " + filas + ".");
        } catch (NumberFormatException e) {
            error("Porciones debe ser un entero.", null);
        } catch (PorcionesInvalidasException e) {
            error(e.getMessage(), null);
        } catch (IllegalArgumentException e) {
            error(e.getMessage(), null);
        } catch (SQLException e) {
            error("No se pudo insertar.", e);
        }
    }

    @FXML
    private void actualizar() {
        Receta registro = tabla.getSelectionModel().getSelectedItem();
        if(registro == null){
            error("Seleccione un registro para modificar",null);
            return;
        }
        try{
            int filas = dao.actualizar(leerFormulario(registro.getId()));
            refrescar("Actualizadas: "+filas+".");
        } catch (NumberFormatException e) {
            error("Porciones debe ser un entero.", null);
        } catch (PorcionesInvalidasException e) {
            error(e.getMessage(), null);
        } catch (IllegalArgumentException e) {
            error(e.getMessage(), null);
        } catch (SQLException e) {
            error("No se pudo actualizar.", e);
        }

    }

    @FXML
    private void eliminar() {
        Receta registro = tabla.getSelectionModel().getSelectedItem();
        if(registro == null){
            error("Seleccione un registro para eliminar",null);
            return;
        }
        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION,
        "¿Eliminar "+registro.getNombre() +"?");
        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL)
                != ButtonType.OK) return;
        try{
            int filas = dao.eliminar(registro.getId());
            refrescar("Eliminadas: "+filas+".");
        } catch (SQLException e) {
            error("No se pudo eliminar.", e);
        }
    }

    @FXML
    public void limpiar() {
        tabla.getSelectionModel().clearSelection();
        txtNombre.clear();
        txtIngrediente.clear();
        txtPorciones.clear();
        cmbDificultad.setValue("Básica");
    }

    @FXML
    private void recargar() {
        refrescar("");
    }

    @FXML
    private void salir() {
        try{
            HelloApplication.abrirLogin();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void error(String mensaje, Exception e) {
        lblMensaje.setText(mensaje);
        if(e != null){
            e.printStackTrace(System.err);
        }
    }

}
