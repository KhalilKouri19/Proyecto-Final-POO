package persistencia;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Estudiante;
import modelo.Curso;

public class InscripcionDAO {

    public void inscribir(int estudianteId, int cursoId) throws SQLException {
        String sql = "INSERT INTO inscripciones(estudiante_id, curso_id) VALUES (?, ?)";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, estudianteId);
            ps.setInt(2, cursoId);
            ps.executeUpdate();
        }
    }

    public void desinscribir(int estudianteId, int cursoId) throws SQLException {
        String sql = "DELETE FROM inscripciones WHERE estudiante_id = ? AND curso_id = ?";
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, estudianteId);
            ps.setInt(2, cursoId);
            ps.executeUpdate();
        }
    }

    public List<Curso> cursosPorEstudiante(int estudianteId) throws SQLException {
        String sql = "SELECT c.id, c.nombre, c.codigo FROM cursos c JOIN inscripciones i ON c.id = i.curso_id WHERE i.estudiante_id = ?";
        List<Curso> lista = new ArrayList<>();
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, estudianteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Curso(rs.getInt("id"), rs.getString("nombre"), rs.getString("codigo")));
                }
            }
        }
        return lista;
    }

    public List<Estudiante> estudiantesPorCurso(int cursoId) throws SQLException {
        String sql = "SELECT e.id, e.nombre, e.dni, e.email FROM estudiantes e JOIN inscripciones i ON e.id = i.estudiante_id WHERE i.curso_id = ?";
        List<Estudiante> lista = new ArrayList<>();
        try (PreparedStatement ps = Database.getConnection().prepareStatement(sql)) {
            ps.setInt(1, cursoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Estudiante(rs.getInt("id"), rs.getString("nombre"), rs.getString("dni"), rs.getString("email")));
                }
            }
        }
        return lista;
    }
}
