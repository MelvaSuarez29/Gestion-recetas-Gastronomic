package ec.edu.epn.recetas.dao;

import ec.edu.epn.recetas.conexiones.Conexion;
import ec.edu.epn.recetas.excepciones.PorcionesInvalidasException;
import ec.edu.epn.recetas.modelos.Receta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RecetaDAO {
    public List<Receta> listar() throws SQLException {
        String sql = "SELECT id, nombre, ingrediente, porciones, "
                + "dificultad FROM recetas ORDER BY id";
        List<Receta> lista = new ArrayList<>();
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Receta(rs.getInt("id"),
                        rs.getString("nombre"), rs.getString("ingrediente"),
                        rs.getInt("porciones"), rs.getString("dificultad")));
            }
        }
        return lista;
    }
    public int insertar(Receta registro)
            throws SQLException, PorcionesInvalidasException {
        validar(registro);
        String sql = "INSERT INTO recetas (nombre, ingrediente, porciones, dificultad) VALUES (?, ?, ?, ?)";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            asignarCampos(ps, registro);
            return ps.executeUpdate();
        }
    }
    public int actualizar(Receta registro)
            throws SQLException, PorcionesInvalidasException {
        validar(registro);
        String sql = "UPDATE recetas SET nombre=?, ingrediente=?, porciones=?, dificultad=? WHERE id=?";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            asignarCampos(ps, registro);
            ps.setInt(5, registro.getId());
            return ps.executeUpdate();
        }
    }
    public int eliminar(int id) throws SQLException {
        String sql = "DELETE FROM recetas WHERE id=?";
        try (Connection cn = Conexion.conectar();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }
    private void validar(Receta registro) throws PorcionesInvalidasException {
        if (registro.getPorciones() < 1 || registro.getPorciones() > 20) {
            throw new PorcionesInvalidasException(
                    "Las porciones deben estar entre 1 y 20.");
        }
        if (registro.getNombre().isBlank() || registro.getIngrediente().isBlank()
                || registro.getNombre().length() > 80
                || registro.getIngrediente().length() > 100) {
            throw new IllegalArgumentException(
                    "Textos vacíos o demasiado largos.");
        }
        if (registro.getDificultad() == null
                || !List.of("Básica", "Media", "Avanzada")
                .contains(registro.getDificultad())) {
            throw new IllegalArgumentException("Seleccione una opción válida.");
        }
    }

    private void asignarCampos(PreparedStatement ps, Receta registro)
            throws SQLException {
        ps.setString(1, registro.getNombre());
        ps.setString(2, registro.getIngrediente());
        ps.setInt(3, registro.getPorciones());
        ps.setString(4, registro.getDificultad());
    }
}
