package controlador;

import modelo.Estudiante;
import modelo.Curso;
import persistencia.EstudianteDAO;
import persistencia.CursoDAO;
import persistencia.InscripcionDAO;

import java.sql.SQLException;
import java.util.List;

/**
 * Controlador que sirve de puente entre vista y persistencia.
 */
public class ControladorPrincipal {
    private EstudianteDAO estudianteDAO;
    private CursoDAO cursoDAO;
    private InscripcionDAO inscripcionDAO;

    public ControladorPrincipal() throws SQLException {
        estudianteDAO = new EstudianteDAO();
        cursoDAO = new CursoDAO();
        inscripcionDAO = new InscripcionDAO();
    }

    // Estudiantes
    public void agregarEstudiante(Estudiante e) throws SQLException { estudianteDAO.insertar(e); }
    public void actualizarEstudiante(Estudiante e) throws SQLException { estudianteDAO.actualizar(e); }
    public void eliminarEstudiante(int id) throws SQLException { estudianteDAO.eliminar(id); }
    public List<Estudiante> listarEstudiantesFiltro(String filtro, String ordenarPor) throws SQLException { return estudianteDAO.listarConFiltro(filtro, ordenarPor); }

    // Cursos
    public void agregarCurso(Curso c) throws SQLException { cursoDAO.insertar(c); }
    public void actualizarCurso(Curso c) throws SQLException { cursoDAO.actualizar(c); }
    public void eliminarCurso(int id) throws SQLException { cursoDAO.eliminar(id); }
    public List<Curso> listarCursos() throws SQLException { return cursoDAO.listarTodos(); }

    // Inscripciones
    public void inscribir(int estudianteId, int cursoId) throws SQLException { inscripcionDAO.inscribir(estudianteId, cursoId); }
    public void desinscribir(int estudianteId, int cursoId) throws SQLException { inscripcionDAO.desinscribir(estudianteId, cursoId); }
    public List<Curso> cursosPorEstudiante(int estudianteId) throws SQLException { return inscripcionDAO.cursosPorEstudiante(estudianteId); }
    public List<Estudiante> estudiantesPorCurso(int cursoId) throws SQLException { return inscripcionDAO.estudiantesPorCurso(cursoId); }
}
