public class Main {
    public static void main(String[] args) {
        // aqui es como se crea los productos en el codigo
        Producto corteLaser = new Producto(1, "Corte láser en acrílico", 25000, 10);
        Producto impresion3D = new Producto(2, "Impresión 3D personalizada", 60000, 5);
        Producto estampado = new Producto(3, "Estampado en camiseta", 35000, 20);

        // se creara un  pedido
        Pedido pedido1 = new Pedido(101);
        pedido1.agregarProducto(corteLaser);
        pedido1.agregarProducto(estampado);

        // Mostrara el pedido realizado
        pedido1.mostrarPedido();
    }
}
