package servlet;

import dao.CategoriaDao;
import model.Categoria;
import util.Mensajes;
import util.Validador;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Módulo web de Categorías.
 * GET  /categorias            -> consulta y muestra la lista (categorias.jsp)
 * GET  /categorias?accion=editar&id=N -> carga una categoría en el formulario
 * POST /categorias            -> crear, actualizar o eliminar según el campo "accion"
 */
@WebServlet("/categorias")
public class CategoriaServlet extends HttpServlet {

    private final CategoriaDao categoriaDao = new CategoriaDao();

    @Override
    protected void doGet(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        solicitud.setCharacterEncoding("UTF-8");
        Mensajes.pasarALaSolicitud(solicitud);

        if ("editar".equals(solicitud.getParameter("accion"))) {
            Integer idCategoria = Validador.convertirEntero(solicitud.getParameter("id"));
            if (idCategoria != null) {
                solicitud.setAttribute("categoriaEditar", categoriaDao.buscarPorId(idCategoria));
            }
        }
        solicitud.setAttribute("listaCategorias", categoriaDao.listar());
        solicitud.getRequestDispatcher("/categorias.jsp").forward(solicitud, respuesta);
    }

    @Override
    protected void doPost(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        solicitud.setCharacterEncoding("UTF-8");
        String accion = solicitud.getParameter("accion");
        if (accion == null) {
            accion = "";
        }

        switch (accion) {
            case "crear" -> crearCategoria(solicitud);
            case "actualizar" -> actualizarCategoria(solicitud);
            case "eliminar" -> eliminarCategoria(solicitud);
            default -> Mensajes.avisar(solicitud, "Acción no válida.", true);
        }
        // POST-Redirect-GET: evita reenviar el formulario al recargar la página
        respuesta.sendRedirect(solicitud.getContextPath() + "/categorias");
    }

    private void crearCategoria(HttpServletRequest solicitud) {
        String nombreCategoria = solicitud.getParameter("nombre");
        String descripcion = solicitud.getParameter("descripcion");
        if (Validador.estaVacio(nombreCategoria)) {
            Mensajes.avisar(solicitud, "El nombre de la categoría es obligatorio.", true);
            return;
        }
        boolean guardada = categoriaDao.insertar(new Categoria(nombreCategoria.trim(), descripcion));
        if (guardada) {
            Mensajes.avisar(solicitud, "Categoría guardada correctamente.", false);
        } else {
            Mensajes.avisar(solicitud, "No se pudo guardar. ¿Ya existe una categoría con ese nombre?", true);
        }
    }

    private void actualizarCategoria(HttpServletRequest solicitud) {
        Integer idCategoria = Validador.convertirEntero(solicitud.getParameter("id"));
        String nombreCategoria = solicitud.getParameter("nombre");
        if (idCategoria == null || Validador.estaVacio(nombreCategoria)) {
            Mensajes.avisar(solicitud, "Datos incompletos para actualizar la categoría.", true);
            return;
        }
        Categoria categoria = categoriaDao.buscarPorId(idCategoria);
        if (categoria == null) {
            Mensajes.avisar(solicitud, "La categoría ya no existe.", true);
            return;
        }
        categoria.setNombreCategoria(nombreCategoria.trim());
        categoria.setDescripcion(solicitud.getParameter("descripcion"));
        if (categoriaDao.actualizar(categoria)) {
            Mensajes.avisar(solicitud, "Categoría actualizada correctamente.", false);
        } else {
            Mensajes.avisar(solicitud, "No se pudo actualizar la categoría.", true);
        }
    }

    private void eliminarCategoria(HttpServletRequest solicitud) {
        Integer idCategoria = Validador.convertirEntero(solicitud.getParameter("id"));
        if (idCategoria == null) {
            Mensajes.avisar(solicitud, "Identificador no válido.", true);
            return;
        }
        if (categoriaDao.eliminar(idCategoria)) {
            Mensajes.avisar(solicitud, "Categoría eliminada correctamente.", false);
        } else {
            Mensajes.avisar(solicitud, "No se pudo eliminar: la categoría tiene productos asociados.", true);
        }
    }
}
