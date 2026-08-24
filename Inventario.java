import java.util.ArrayList;

public class Inventario {
    //crear el array
    private static ArrayList<Medicamentos> Lista_Medicamentos;

    public Inventario() {
        this.Lista_Medicamentos = new ArrayList<>();
    }

    //agregando el objeto
    public void agregar (Medicamentos M) {
        Lista_Medicamentos.add(M);
        System.out.println("¡Medicamento guardado con éxito!");
    }

    //metodo que ve si el inventario está vacío
    public void mostrarTodo() {
        if (Lista_Medicamentos.isEmpty()) {
            System.out.println("La estantería está vacía.");
        } else {
            for (Medicamentos m : Lista_Medicamentos) {
                System.out.println(m);
            }
        }
    }
    //buscar medicamentos
    public static void buscarMed(String criterio) {
        boolean encontrado = false;
        System.out.println("\n--- RESULTADOS DE BÚSQUEDA: ---");

        for (Medicamentos m : Lista_Medicamentos) {
            //convertimos todo a minisculas

            String idTexto = String.valueOf(m.getID());

            if (idTexto.equals(criterio) ||
                    m.getNombre_Med().toLowerCase().contains(criterio.toLowerCase()) ||
                    m.getCompuesto_Act().toLowerCase().contains(criterio.toLowerCase())) {

                System.out.println(m.toString());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontró ningún medicamento que coincida con: " + criterio);
        }
    }
    public Medicamentos obtenerPorId(int id) {
        for (Medicamentos m : Lista_Medicamentos) {
            if (m.getID() == id) {
                return m; // Encontró el medicamento y lo devuelve
            }
        }
        return null; // Si no lo encuentra, devuelve nada
    }

}