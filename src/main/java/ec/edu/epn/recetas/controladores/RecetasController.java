package ec.edu.epn.recetas.controladores;

import ec.edu.epn.recetas.dao.RecetaDAO;
import ec.edu.epn.recetas.excepciones.PorcionesInvalidasException;
import ec.edu.epn.recetas.modelos.Receta;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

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
    public void initialize(){
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colIngrediente.setCellValueFactory(new PropertyValueFactory<>("ingrediente"));
        colPorciones.setCellValueFactory(new PropertyValueFactory<>("porciones"));
        colDificultad.setCellValueFactory(new PropertyValueFactory<>("dificultad"));
        cmbDificultad.getItems().setAll("Básico","Media","Avanzada");
        cmbDificultad.setValue("Básico");
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, Anterior, actual) -> {
            if(actual!=null){
                llenarFormulario(actual);
            }
        });
        recargar();
    }

    private void llenarFormulario(Receta registro) {
        txtNombre.setText(registro.getNombre());
        txtIngrediente.setText(registro.getIngredientes());
        txtPorciones.setText(String.valueOf(registro.getPorciones()));
        cmbDificultad.setValue(registro.getDificultad());
    }
    private Receta leerFormulario(int id){
        return new Receta(
                id, txtNombre.getText().trim(),
                txtIngrediente.getText().trim(),
                Integer.parseInt(txtPorciones.getText().trim()),
                cmbDificultad.getValue());
    }
    private void refrescar(String mensaje){
        try{
            tabla.getItems().setAll(dao.listar());
            limpiar();
            lblMensaje.setText(mensaje +" Registros: "+tabla.getItems().size());
        } catch (SQLException e) {
            error(mensaje + "No se pudo recargar la tabla ",e);
        }
    }

    public void setUsuario(String usuario) {
        lblUsuario.setText("Sesión: "+usuario);
    }

    public void insertar() {
        try{
            int filas = dao.insertar(leerFormulario(0));
            refrescar("Insertadas: "+filas+".");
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

    public void actualizar() {
    }

    public void eliminar() {
    }

    public void limpiar() {
    }

    public void recargar() {
    }

    public void salir() {
    }
    public void error(String mensaje, Exception e) {
        lblMensaje.setText(mensaje);
        if(e != null){
            e.printStackTrace(System.err);
        }
    }

}
