package persistencia;

import modelo.Curso;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CursoDAO {
    public CursoDAO() throws SQLException {
        Database.crearTablasSiNoExiste();
    }

    public void insertar(Curso c) throws SQLException {
        String sql = "INSERT INTO cursos(nombre,codigo) VALUES (?, ?)";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCodigo());
            ps.executeUpdate();
        }
    }

    public void actualizar(Curso c) throws SQLException {
        String sql = "UPDATE cursos SET nombre = ?, codigo = ? WHERE id = ?";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getCodigo());
            ps.setInt(3, c.getId());
            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM inscripciones WHERE curso_id = ?";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
        sql = "DELETE FROM cursos WHERE id = ?";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Curso> listarTodos() throws SQLException {
        String sql = "SELECT id, nombre, codigo FROM cursos ORDER BY nombre";
        List<Curso> lista = new ArrayList<>();
        try (Statement st = Database.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Curso(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("codigo")
                ));
            }
        }
        return lista;
    }
}
