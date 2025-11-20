package persistencia;

import java.sql.*;

/**
 * Clase encargada de la conexión y creación de tablas.
 * Centraliza la conexión (modularidad).
 */
public class Database {
    private static final String URL = "jdbc:sqlite:estudiantes.db";
    private static Connection conn;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            conn = DriverManager.getConnection(URL);
        }
        return conn;
    }

    public static void crearTablasSiNoExiste() throws SQLException {
        String sqlEst = "CREATE TABLE IF NOT EXISTS estudiantes (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "dni TEXT NOT NULL UNIQUE, " +
                "email TEXT" +
                ");";
        String sqlCur = "CREATE TABLE IF NOT EXISTS cursos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "nombre TEXT NOT NULL, " +
                "codigo TEXT NOT NULL UNIQUE" +
                ");";
        String sqlIns = "CREATE TABLE IF NOT EXISTS inscripciones (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "estudiante_id INTEGER NOT NULL, " +
                "curso_id INTEGER NOT NULL, " +
                "FOREIGN KEY(estudiante_id) REFERENCES estudiantes(id), " +
                "FOREIGN KEY(curso_id) REFERENCES cursos(id)" +
                ");";
        try (Statement st = getConnection().createStatement()) {
            st.execute(sqlEst);
            st.execute(sqlCur);
            st.execute(sqlIns);
        }
    }
}
