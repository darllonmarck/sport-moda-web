package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Conexión a MySQL con JDBC. Los datos de acceso se pueden cambiar con las
 * variables de entorno SPORTMODA_DB_USER y SPORTMODA_DB_PASS.
 */
public class ConexionBD {

    private static final String URL =
            "jdbc:mysql://localhost:3306/sportmoda_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=America/Bogota";
    private static final String USUARIO = obtenerValor("SPORTMODA_DB_USER", "sportmoda");
    private static final String CLAVE = obtenerValor("SPORTMODA_DB_PASS", "SportModa123!");

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");   // necesario dentro de un servidor web
        } catch (ClassNotFoundException error) {
            throw new SQLException("No se encontró el driver de MySQL", error);
        }
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }

    private static String obtenerValor(String variable, String valorPorDefecto) {
        String valor = System.getenv(variable);
        return (valor == null || valor.isBlank()) ? valorPorDefecto : valor;
    }
}
