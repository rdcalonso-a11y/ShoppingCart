package carritocompra;

/**
 * Clase que representa un producto del carrito de la compra
 * y almacena su nombre, precio y categoría.
 *
 * @author Raquel De Celis
 * @version 1.0
 */
public class Producto {

    /** Nombre del producto. */
    private String nombre;

    /** Precio del producto. */
    private double precio;

    /** Categoría del producto. */
    private String categoria;

    /**
     * Crea un producto con su nombre, precio y categoría.
     *
     * @param nombre Nombre del producto.
     * @param precio Precio del producto.
     * @param categoria Categoría del producto.
     */
    public Producto(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    /**
     * Obtiene el nombre del producto.
     *
     * @return Nombre del producto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el precio del producto.
     *
     * @return Precio del producto.
     */
    public double getPrecio() {
        return precio;
    }

    /**
     * Obtiene la categoría del producto.
     *
     * @return Categoría del producto.
     */
    public String getCategoria() {
        return categoria;
    }
}