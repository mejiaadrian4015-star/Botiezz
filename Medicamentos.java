public class Medicamentos {

    //definimos nuestras variables para inventariar

    private static int contarID = 1; // contar el ID
    private int ID;
    private String Nombre_Med;
    private String Compuesto_Act;
    private double Precio_Med;
    private int Stock_Med;
    private String Fecha_Venc;

    //almacenar datos rápido
    public Medicamentos(String Nombre_Med, String Compuesto_Act, double Precio_Med, int Stock_Med) {
        this.ID = contarID++;
        this.Nombre_Med = Nombre_Med;
        this.Compuesto_Act = Compuesto_Act;
        this.Precio_Med = Precio_Med;
        this.Stock_Med = Stock_Med;
    }
    // agregamos los getters
    public int getID() { return ID; }
    public String getNombre_Med() { return Nombre_Med; }
    public String getCompuesto_Act() { return Compuesto_Act; }
    public double getPrecio_Med() { return Precio_Med; }
    public int getStock_Med() { return Stock_Med; }
    // agregamos los setters
    public void setStock_Med(int Stock_Med) { this.Stock_Med = Stock_Med; }

    @Override

    //formatear lista medicamentos
    public String toString() {
        return "Código: " + ID + " | Nombre: " + Nombre_Med + " | Compuesto: " + Compuesto_Act + " | Precio: s/." + Precio_Med + " | Stock: " + Stock_Med;


    }

}
