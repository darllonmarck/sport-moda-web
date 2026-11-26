package dao;

import config.ConexionBD;
import model.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Operaciones CRUD de la tabla categoria.
 */
public class CategoriaDao {

    // CREATE: insertar una categoría nueva
    public boolean insertar(Categoria categoria) {
        String sql = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, categoria.getNombreCategoria());
            sentencia.setString(2, categoria.getDescripcion());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException error) {
            System.out.println("Error al insertar la categoría: " + error.getMessage());
            return false;
        }
    }

    // READ: listar todas las categorías
    public List<Categoria> listar() {
        List<Categoria> listaCategorias = new ArrayList<>();
        String sql = "SELECT id_categoria, nombre, descripcion, estado FROM categoria ORDER BY id_categoria";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                listaCategorias.add(convertirFila(resultado));
            }
        } catch (SQLException error) {
            System.out.println("Error al consultar las categorías: " + error.getMessage());
        }
        return listaCategorias;
    }

    // READ: buscar una categoría por su identificador
    public Categoria buscarPorId(int idCategoria) {
        String sql = "SELECT id_categoria, nombre, descripcion, estado FROM categoria WHERE id_categoria = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idCategoria);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return convertirFila(resultado);
                }
            }
        } catch (SQLException error) {
            System.out.println("Error al buscar la categoría: " + error.getMessage());
        }
        return null;
    }

    // UPDATE: actualizar una categoría
    public boolean actualizar(Categoria categoria) {
        String sql = "UPDATE categoria SET nombre = ?, descripcion = ?, estado = ? WHERE id_categoria = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, categoria.getNombreCategoria());
            sentencia.setString(2, categoria.getDescripcion());
            sentencia.setBoolean(3, categoria.isEstaActiva());
            sentencia.setInt(4, categoria.getIdCategoria());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException error) {
            System.out.println("Error al actualizar la categoría: " + error.getMessage());
            return false;
        }
    }

    // DELETE: eliminar una categoría (falla si tiene productos asociados)
    public boolean eliminar(int idCategoria) {
        String sql = "DELETE FROM categoria WHERE id_categoria = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, idCategoria);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException error) {
            System.out.println("No se pudo eliminar la categoría (puede tener productos asociados): "
                    + error.getMessage());
            return false;
        }
    }

    private Categoria convertirFila(ResultSet resultado) throws SQLException {
        Categoria categoria = new Categoria();
        categoria.setIdCategoria(resultado.getInt("id_categoria"));
        categoria.setNombreCategoria(resultado.getString("nombre"));
        categoria.setDescripcion(resultado.getString("descripcion"));
        categoria.setEstaActiva(resultado.getBoolean("estado"));
        return categoria;
    }
}
