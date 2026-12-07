package carritocompra;
	import java.util.ArrayList;

	/**
	 * Clase que permite gestionar un carrito de la compra,
	 * añadir y eliminar productos, calcular precios
	 * y mostrar el ticket de compra.
	 *
	 * @author Raquel De Celis
	 * @version 1.0
	 */
	
	public class ShoppingCart {

		// Lista que almacena los objetos de la clase Producto.
		private ArrayList<Producto> productos = new ArrayList<>();

		/**
		 * Añade un producto al carrito si su nombre y categoría no son nulos.
		 *
		 * @param nombre Nombre del producto.
		 * @param precio Precio del producto.
		 * @param categoria Categoría del producto.
		 */
		
		public void agregarProducto(String nombre, double precio, String categoria) {
		    if (nombre != null && categoria != null) {
		        productos.add(new Producto(nombre, precio, categoria));
		    }
		}
		/**
		 * Elimina todos los productos que coincidan con el nombre indicado,
		 * sin distinguir entre mayúsculas y minúsculas.
		 *
		 * @param nombre Nombre del producto que se desea eliminar.
		 */
		public void eliminarProductoPorNombre(String nombre) {
		    if (nombre == null) {
		        return;
		    }

		    productos.removeIf(producto ->
		        nombre.equalsIgnoreCase(producto.getNombre()));
		}

		/**
		 * Calcula el precio total de los productos utilizando Streams.
		 *
		 * @return Precio total del carrito.
		 */
		public double calcularTotal() {
		    return productos.stream()
		            .mapToDouble(Producto::getPrecio)
		            .sum();
		}

		/**
		 * Filtra los productos por categoría y suma sus precios utilizando Streams.
		 *
		 * @param categoriaBuscada Categoría que se desea consultar.
		 * @return Precio total de los productos de esa categoría.
		 */
		public double calcularTotalPorCategoria(String categoriaBuscada) {
		    if (categoriaBuscada == null) {
		        return 0;
		    }

		    return productos.stream()
		            .filter(producto -> producto.getCategoria()
		                    .equalsIgnoreCase(categoriaBuscada))
		            .mapToDouble(Producto::getPrecio)
		            .sum();
		}

		/**
		 * Busca la posición del producto más caro del carrito.
		 *
		 * @return Índice del producto más caro o -1 si el carrito está vacío.
		 */
		public int buscarIndiceProductoMasCaro() {
		    if (productos.isEmpty()) {
		        return -1;
		    }

		    int indiceMasCaro = 0;

		    for (int i = 1; i < productos.size(); i++) {
		        if (productos.get(i).getPrecio() >
		                productos.get(indiceMasCaro).getPrecio()) {
		            indiceMasCaro = i;
		        }
		    }

		    return indiceMasCaro;
		}

		/**
		 * Muestra por pantalla los productos del carrito y su precio total.
		 */
		public void mostrarTicket() {
		    System.out.println("===== CARRITO DE LA COMPRA =====");

		    for (int i = 0; i < productos.size(); i++) {
		        mostrarProducto(i);
		    }

		    System.out.println("--------------------------------");
		    System.out.println("TOTAL: " + calcularTotal() + " €");
		    System.out.println("================================");
		}
		/**
		 * Muestra el nombre, precio y categoría de un producto.
		 *
		 * @param indice Posición del producto en la lista.
		 */
		private void mostrarProducto(int indice) {
		    Producto producto = productos.get(indice);

		    System.out.println((indice + 1) + ". " 
		            + producto.getNombre()
		            + " - " + producto.getPrecio() + " €"
		            + " (" + producto.getCategoria() + ")");
		}
		/**
		 * Comprueba el funcionamiento del carrito mediante productos de ejemplo.
		 *
		 * @param args Argumentos de la línea de comandos.
		 */
	    public static void main(String[] args) {

	    	ShoppingCart carrito = new ShoppingCart();

	        // Añadimos algunos productos de ejemplo
	        carrito.agregarProducto("Teclado", 25.99, "Informática");
	        carrito.agregarProducto("Monitor", 199.99, "Informática");
	        carrito.agregarProducto("Libro Java", 35.50, "Libros");
	        carrito.agregarProducto("Ratón", 15.00, "Informática");

	        // Mostramos el ticket completo
	        carrito.mostrarTicket();

	        // Mostramos el total solo de una categoría
	        double totalLibros = carrito.calcularTotalPorCategoria("Libros");
	        System.out.println("Total en libros: " + totalLibros + " €");

	        // Buscamos el producto más caro
	        int indiceMasCaro = carrito.buscarIndiceProductoMasCaro();
	        if (indiceMasCaro != -1) {
	            Producto producto = carrito.productos.get(indiceMasCaro);

	            System.out.println("Producto más caro: "
	                    + producto.getNombre()
	                    + " (" + producto.getPrecio() + " €)");
	        }

	        // Ejemplo de eliminación
	        System.out.println();
	        System.out.println("Eliminando 'Ratón' del carrito...");
	        carrito.eliminarProductoPorNombre("Ratón");

	        // Volvemos a mostrar el ticket
	        carrito.mostrarTicket();
	    }
	}