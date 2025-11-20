package persistencia;

import modelo.Estudiante;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO para Estudiante: demuestra modularidad (capa de persistencia).
 */
public class EstudianteDAO {

    public EstudianteDAO() throws SQLException {
        Database.crearTablasSiNoExiste();
    }

    public void insertar(Estudiante e) throws SQLException {
        String sql = "INSERT INTO estudiantes(nombre,dni,email) VALUES (?, ?, ?)";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDni());
            ps.setString(3, e.getEmail());
            ps.executeUpdate();
        }
    }

    public void actualizar(Estudiante e) throws SQLException {
        String sql = "UPDATE estudiantes SET nombre = ?, dni = ?, email = ? WHERE id = ?";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setString(1, e.getNombre());
            ps.setString(2, e.getDni());
            ps.setString(3, e.getEmail());
            ps.setInt(4, e.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM inscripciones WHERE estudiante_id = ?";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        sql = "DELETE FROM estudiantes WHERE id = ?";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Estudiante> listarConFiltro(String filtro, String ordenarPor) throws SQLException {
        String sql = "SELECT id, nombre, dni, email FROM estudiantes WHERE nombre LIKE ? OR dni LIKE ? ORDER BY " + ordenarPor;
        List<Estudiante> lista = new ArrayList<>();
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            String f = "%" + filtro + "%";
            ps.setString(1, f);
            ps.setString(2, f);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Estudiante(
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getString("dni"),
                            rs.getString("email")
                    ));
                }
            }
        }
        return lista;
    }
}
