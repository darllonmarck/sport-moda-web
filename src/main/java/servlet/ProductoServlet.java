package servlet;

import dao.CategoriaDao;
import dao.ProductoDao;
import model.Producto;
import util.Mensajes;
import util.Validador;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * Módulo web de Productos.
 * GET  /productos                      -> consulta y muestra la lista (productos.jsp)
 * GET  /productos?filtro=stockBajo     -> solo los productos con stock bajo
 * GET  /productos?accion=editar&id=N   -> carga un producto en el formulario
 * POST /productos                      -> crear, actualizar o eliminar según el campo "accion"
 */
@WebServlet("/productos")
public class ProductoServlet extends HttpServlet {

    private final ProductoDao productoDao = new ProductoDao();
    private final CategoriaDao categoriaDao = new CategoriaDao();

    @Override
    protected void doGet(HttpServletRequest solicitud, HttpServletResponse respuesta)
            throws ServletException, IOException {
        solicitud.setCharacterEncoding("UTF-8");
        Mensajes.pasarALaSolicitud(solicitud);

        if ("editar".equals(solicitud.getParameter("accion"))) {
            Integer idProducto = Validador.convertirEntero(solicitud.getParameter("id"));
            if (idProducto != null) {
                solicitud.setAttribute("productoEditar", productoDao.buscarPorId(idProducto));
            }
        }

        boolean soloStockBajo = "stockBajo".equals(solicitud.getParameter("filtro"));
        solicitud.setAttribute("soloStockBajo", soloStockBajo);
        solicitud.setAttribute("listaProductos",
                soloStockBajo ? productoDao.listarStockBajo() : productoDao.listar());
        solicitud.setAttribute("listaCategorias", categoriaDao.listar());
        solicitud.getRequestDispatcher("/productos.jsp").forward(solicitud, respuesta);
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
            case "crear" -> crearProducto(solicitud);
            case "actualizar" -> actualizarProducto(solicitud);
            case "eliminar" -> eliminarProducto(solicitud);
            default -> Mensajes.avisar(solicitud, "Acción no válida.", true);
        }
        respuesta.sendRedirect(solicitud.getContextPath() + "/productos");
    }

    private void crearProducto(HttpServletRequest solicitud) {
        Producto producto = leerFormulario(solicitud);
        if (producto == null) {
            return;
        }
        if (productoDao.insertar(producto)) {
            Mensajes.avisar(solicitud, "Producto guardado correctamente.", false);
        } else {
            Mensajes.avisar(solicitud, "No se pudo guardar. ¿Ya existe un producto con ese código?", true);
        }
    }

    private void actualizarProducto(HttpServletRequest solicitud) {
        Integer idProducto = Validador.convertirEntero(solicitud.getParameter("id"));
        Producto producto = leerFormulario(solicitud);
        if (idProducto == null || producto == null) {
            return;
        }
        producto.setIdProducto(idProducto);
        if (productoDao.actualizar(producto)) {
            Mensajes.avisar(solicitud, "Producto actualizado correctamente.", false);
        } else {
            Mensajes.avisar(solicitud, "No se pudo actualizar el producto.", true);
        }
    }

    private void eliminarProducto(HttpServletRequest solicitud) {
        Integer idProducto = Validador.convertirEntero(solicitud.getParameter("id"));
        if (idProducto == null) {
            Mensajes.avisar(solicitud, "Identificador no válido.", true);
            return;
        }
        if (productoDao.eliminar(idProducto)) {
            Mensajes.avisar(solicitud, "Producto eliminado correctamente.", false);
        } else {
            Mensajes.avisar(solicitud, "No se pudo eliminar el producto.", true);
        }
    }

    /**
     * Lee y valida los datos del formulario. Si algo es inválido, guarda el aviso
     * de error y devuelve null.
     */
    private Producto leerFormulario(HttpServletRequest solicitud) {
        String codigoProducto = solicitud.getParameter("codigo");
        String nombreProducto = solicitud.getParameter("nombre");
        Double precioVenta = Validador.convertirDecimal(solicitud.getParameter("precio"));
        Integer stockActual = Validador.convertirEntero(solicitud.getParameter("stockActual"));
        Integer stockMinimo = Validador.convertirEntero(solicitud.getParameter("stockMinimo"));
        Integer idCategoria = Validador.convertirEntero(solicitud.getParameter("idCategoria"));

        if (Validador.estaVacio(codigoProducto) || Validador.estaVacio(nombreProducto)) {
            Mensajes.avisar(solicitud, "El código y el nombre son obligatorios.", true);
            return null;
        }
        if (precioVenta == null || precioVenta < 0) {
            Mensajes.avisar(solicitud, "El precio debe ser un número mayor o igual a cero.", true);
            return null;
        }
        if (stockActual == null || stockActual < 0 || stockMinimo == null || stockMinimo < 0) {
            Mensajes.avisar(solicitud, "El stock actual y el mínimo deben ser enteros mayores o iguales a cero.", true);
            return null;
        }
        if (idCategoria == null || categoriaDao.buscarPorId(idCategoria) == null) {
            Mensajes.avisar(solicitud, "Debes elegir una categoría existente.", true);
            return null;
        }
        return new Producto(codigoProducto.trim(), nombreProducto.trim(),
                solicitud.getParameter("talla"), solicitud.getParameter("color"),
                precioVenta, stockActual, stockMinimo, idCategoria);
    }
}
