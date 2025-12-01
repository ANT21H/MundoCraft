import java.util.ArrayList;

public class Pedido {
    private int idPedido;
    private ArrayList<Producto> productos;
    private double total;

    // aqui se crea la clase 
    public Pedido(int idPedido) {
        this.idPedido = idPedido;
        this.productos = new ArrayList<>();
        this.total = 0;
    }

    // Agregamos el producto al pedido
    public void agregarProducto(Producto p) {
        productos.add(p);
        total += p.getPrecio();
    }

    // Mostramos en pantalla el  pedido
    public void mostrarPedido() {
        System.out.println("Pedido N°: " + idPedido);
        for (Producto p : productos) {
            p.mostrarInfo();
        }
        System.out.println("Total a pagar: $" + total);
    }
}