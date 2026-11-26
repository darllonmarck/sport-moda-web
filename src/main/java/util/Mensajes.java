package util;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Guarda un aviso en la sesión para mostrarlo después de redirigir (patrón POST-Redirect-GET).
 */
public class Mensajes {

    public static void avisar(HttpServletRequest solicitud, String texto, boolean esError) {
        HttpSession sesion = solicitud.getSession();
        sesion.setAttribute("mensajeTexto", texto);
        sesion.setAttribute("mensajeEsError", esError);
    }

    /** Pasa el aviso de la sesión a la solicitud y lo borra de la sesión. */
    public static void pasarALaSolicitud(HttpServletRequest solicitud) {
        HttpSession sesion = solicitud.getSession();
        Object texto = sesion.getAttribute("mensajeTexto");
        if (texto != null) {
            solicitud.setAttribute("mensajeTexto", texto);
            solicitud.setAttribute("mensajeEsError", sesion.getAttribute("mensajeEsError"));
            sesion.removeAttribute("mensajeTexto");
            sesion.removeAttribute("mensajeEsError");
        }
    }
}
