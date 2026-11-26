package util;

/**
 * Funciones para validar y convertir los datos que llegan de los formularios.
 */
public class Validador {

    public static boolean estaVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    /** Devuelve el número entero, o null si el texto no es un entero válido. */
    public static Integer convertirEntero(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (Exception error) {
            return null;
        }
    }

    /** Devuelve el número decimal, o null si el texto no es un número válido. */
    public static Double convertirDecimal(String texto) {
        try {
            return Double.parseDouble(texto.trim());
        } catch (Exception error) {
            return null;
        }
    }
}
