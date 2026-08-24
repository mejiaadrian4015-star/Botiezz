import java.util.ArrayList;

public class Venta {
    private static int contadorBoleta = 1; // Generador automático de nro de boleta
    private int idBoleta;
    private ArrayList<DetalleVenta> carrito; // Lista de los productos que lleva el cliente
    private double totalGeneral;

    public Venta() {
        this.idBoleta = contadorBoleta++;
        this.carrito = new ArrayList<>();
        this.totalGeneral = 0.0;
    }

    // Método para meter productos al carrito y actualizar el total
    public void agregarProducto(DetalleVenta detalle) {
        carrito.add(detalle);
        this.totalGeneral += detalle.getSubtotal();
    }

    // Método para imprimir la boleta final tipo ticket
    public void imprimirBoleta() {
        System.out.println("\n========================================");
        System.out.println("           BOLETA DE VENTA              ");
        System.out.printf(" Boleta Nro: %04d%n", idBoleta);
        System.out.println("========================================");
        System.out.printf("| %-15s | %-8s | %-10s |%n", "PRODUCTO", "CANT.", "SUBTOTAL");
        System.out.println("----------------------------------------");

        for (DetalleVenta dv : carrito) {
            System.out.println(dv); // Usa el toString de DetalleVenta
        }

        System.out.println("========================================");
        System.out.printf(" TOTAL A PAGAR:         S/. %-7.2f%n", totalGeneral);
        System.out.println("========================================");

    }

    // Getters por si los necesitas después
    public int getIdBoleta() { return idBoleta; }
    public ArrayList<DetalleVenta> getCarrito() { return carrito; }
    public double getTotalGeneral() { return totalGeneral; }
}
