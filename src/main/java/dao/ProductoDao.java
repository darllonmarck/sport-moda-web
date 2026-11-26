package dao;

import config.ConexionBD;
import model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Operaciones CRUD de la tabla producto. Cada producto pertenece a una categoría existente.
 */
public class ProductoDao {

    private static final String CONSULTA_BASE =
            "SELECT p.id_producto, p.codigo, p.nombre, p.talla, p.color, p.precio_venta, "
            + "p.stock_actual, p.stock_minimo, p.id_categoria, p.estado, c.nombre AS nombre_categoria "
            + "FROM producto p INNER JOIN categoria c ON p.id_categoria = c.id_categoria ";

    // CREATE: insertar un producto nuevo
    public boolean insertar(Producto producto) {
        String sql = "INSERT INTO producto (codigo, nombre, talla, color, precio_venta, "
                + "stock_actual, stock_minimo, id_categoria) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getCodigoProducto());
            sentencia.setString(2, producto.getNombreProducto());
            sentencia.setString(3, producto.getTalla());
            sentencia.setString(4, producto.getColor());
            sentencia.setDouble(5, producto.getPrecioVenta());
            sentencia.setInt(6, producto.getStockActual());
            sentencia.setInt(7, producto.getStockMinimo());
            sentencia.setInt(8, producto.getIdCategoria());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException error) {
            System.out.println("Error al insertar el producto: " + error.getMessage());
            return false;
        }
    }

    // READ: listar todos los productos con el nombre de su categoría
    public List<Producto> listar() {
        List<Producto> listaProductos = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(CONSULTA_BASE + "ORDER BY p.id_producto");
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                listaProductos.add(convertirFila(resultado));
            }
        } catch (SQLException error) {
            System.out.println("Error al consultar los productos: " + error.getMessage());
        }
        return listaProductos;
    }

    // READ: listar solo los productos con stock bajo
    public List<Producto> listarStockBajo() {
        List<Producto> listaProductos = new ArrayList<>();
        String sql = CONSULTA_BASE + "WHERE p.stock_actual <= p.stock_minimo AND p.estado = TRUE ORDER BY p.id_producto";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                listaProductos.add(convertirFila(resultado));
            }
        } catch (SQLException error) {
            System.out.println("Error al consultar el stock bajo: " + error.getMessage());
        }
        return listaProductos;
    }

    // READ: buscar un producto por su identificador
    public Producto buscarPorId(int idProducto) {
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(CONSULTA_BASE + "WHERE p.id_producto = ?")) {
            sentencia.setInt(1, idProducto);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return convertirFila(resultado);
                }
            }
        } catch (SQLException error) {
            System.out.println("Error al buscar el producto: " + error.getMessage());
        }
        return null;
    }

    // UPDATE: actualizar un producto
    public boolean actualizar(Producto producto) {
        String sql = "UPDATE producto SET codigo = ?, nombre = ?, talla = ?, color = ?, precio_venta = ?, "
                + "stock_actual = ?, stock_minimo = ?, id_categoria = ?, estado = ? WHERE id_producto = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, producto.getCodigoProducto());
            sentencia.setString(2, producto.getNombreProducto());
            sentencia.setString(3, producto.getTalla());
            sentencia.setString(4, producto.getColor());
            sentencia.setDouble(5, producto.getPrecioVenta());
            sentencia.setInt(6, producto.getStockActual());
            sentencia.setInt(7, producto.getStockMinimo());
            sentencia.setInt(8, producto.getIdCategoria());
            sentencia.setBoolean(9, producto.isEstaActivo());
            sentencia.setInt(10, producto.getIdProducto());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException error) {
            System.out.println("Error al actualizar el producto: " + error.getMessage());
            return false;
        }
    }

    // DELETE: eliminar un producto
    public boolean eliminar(int idProducto) {
        String sql = "DELETE FROM producto WHERE id_producto = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idProducto);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException error) {
            System.out.println("Error al eliminar el producto: " + error.getMessage());
            return false;
        }
    }

    private Producto convertirFila(ResultSet resultado) throws SQLException {
        Producto producto = new Producto();
        producto.setIdProducto(resultado.getInt("id_producto"));
        producto.setCodigoProducto(resultado.getString("codigo"));
        producto.setNombreProducto(resultado.getString("nombre"));
        producto.setTalla(resultado.getString("talla"));
        producto.setColor(resultado.getString("color"));
        producto.setPrecioVenta(resultado.getDouble("precio_venta"));
        producto.setStockActual(resultado.getInt("stock_actual"));
        producto.setStockMinimo(resultado.getInt("stock_minimo"));
        producto.setIdCategoria(resultado.getInt("id_categoria"));
        producto.setNombreCategoria(resultado.getString("nombre_categoria"));
        producto.setEstaActivo(resultado.getBoolean("estado"));
        return producto;
    }
}
