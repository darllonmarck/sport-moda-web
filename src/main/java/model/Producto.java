package model;

/**
 * Representa una prenda del inventario. Cada producto pertenece a una categoría.
 */
public class Producto {

    private int idProducto;
    private String codigoProducto;
    private String nombreProducto;
    private String talla;
    private String color;
    private double precioVenta;
    private int stockActual;
    private int stockMinimo;
    private int idCategoria;
    private String nombreCategoria;   // se llena al consultar con JOIN
    private boolean estaActivo;

    public Producto() {
    }

    public Producto(String codigoProducto, String nombreProducto, String talla, String color,
                    double precioVenta, int stockActual, int stockMinimo, int idCategoria) {
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.talla = talla;
        this.color = color;
        this.precioVenta = precioVenta;
        this.stockActual = stockActual;
        this.stockMinimo = stockMinimo;
        this.idCategoria = idCategoria;
        this.estaActivo = true;
    }

    public int getIdProducto() { return idProducto; }
    public void setIdProducto(int idProducto) { this.idProducto = idProducto; }

    public String getCodigoProducto() { return codigoProducto; }
    public void setCodigoProducto(String codigoProducto) { this.codigoProducto = codigoProducto; }

    public String getNombreProducto() { return nombreProducto; }
    public void setNombreProducto(String nombreProducto) { this.nombreProducto = nombreProducto; }

    public String getTalla() { return talla; }
    public void setTalla(String talla) { this.talla = talla; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrecioVenta() { return precioVenta; }
    public void setPrecioVenta(double precioVenta) { this.precioVenta = precioVenta; }

    public int getStockActual() { return stockActual; }
    public void setStockActual(int stockActual) { this.stockActual = stockActual; }

    public int getStockMinimo() { return stockMinimo; }
    public void setStockMinimo(int stockMinimo) { this.stockMinimo = stockMinimo; }

    public int getIdCategoria() { return idCategoria; }
    public void setIdCategoria(int idCategoria) { this.idCategoria = idCategoria; }

    public String getNombreCategoria() { return nombreCategoria; }
    public void setNombreCategoria(String nombreCategoria) { this.nombreCategoria = nombreCategoria; }

    public boolean isEstaActivo() { return estaActivo; }
    public void setEstaActivo(boolean estaActivo) { this.estaActivo = estaActivo; }

    public boolean estaBajoMinimo() {
        return stockActual <= stockMinimo;
    }

    @Override
    public String toString() {
        return idProducto + " | " + codigoProducto + " | " + nombreProducto + " | " + talla + " | " + color
                + " | $" + precioVenta + " | stock " + stockActual + " (mín. " + stockMinimo + ")"
                + " | " + nombreCategoria + (estaBajoMinimo() ? " | STOCK BAJO" : "");
    }
}
