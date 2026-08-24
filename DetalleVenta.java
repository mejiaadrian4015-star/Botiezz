public class DetalleVenta {
    private Medicamentos medicamento; // Conexión directa con tu clase de medicamentos
    private int cantidad;
    private double subtotal;

    // Constructor: al recibir el medicamento y la cantidad, calcula el subtotal solito
    public DetalleVenta(Medicamentos medicamento, int cantidad) {
        this.medicamento = medicamento;
        this.cantidad = cantidad;
        this.subtotal = medicamento.getPrecio_Med() * cantidad;
    }

    // Getters necesarios para armar la boleta después
    public Medicamentos getMedicamento() { return medicamento; }
    public int getCantidad() { return cantidad; }
    public double getSubtotal() { return subtotal; }

    @Override
    public String toString() {
        return String.format("| %-15s | %-8d | S/. %-7.2f |",
                medicamento.getNombre_Med(), cantidad, subtotal);
    }
}