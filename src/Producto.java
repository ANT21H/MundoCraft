public class Producto {
    private int idProducto;
    private String nombre;
    private double precio;
    private int stock;

    // Construimos una clase para el id del producto

    public Producto(int idProducto, String nombre, double precio, int stock) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Getters y Setters leer y cambiar atributos
    public int getIdProducto() {
        return idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // Método para mostrar información 
    
    public void mostrarInfo() {
        System.out.println("ID: " + idProducto + " | " + nombre + " | $" + precio + " | Stock: " + stock);
    }
}
