package model;

/**
 * Representa una categoría de ropa (camisetas, jeans, chaquetas, accesorios).
 */
public class Categoria {

    private int idCategoria;
    private String nombreCategoria;
    private String descripcion;
    private boolean estaActiva;

    public Categoria() {
    }

    public Categoria(String nombreCategoria, String descripcion) {
        this.nombreCategoria = nombreCategoria;
        this.descripcion = descripcion;
        this.estaActiva = true;
    }

    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    public String getNombreCategoria() { return nombreCategoria; }
    public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public boolean isEstaActiva() { return estaActiva; }
    public void setEstaActiva(boolean estaActiva) { this.estaActiva = estaActiva; }

    @Override
    public String toString() {
        return idCategoria + " | " + nombreCategoria + " | " + descripcion
                + " | " + (estaActiva ? "Activa" : "Inactiva");
    }
}
