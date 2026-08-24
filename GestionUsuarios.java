import java.util.ArrayList;

public class GestionUsuarios {
    // Lista dinámica en memoria para guardar a todos los usuarios que registres
    private static ArrayList<Usuario> listaUsuarios = new ArrayList<>(); // CREA UNA LISTA DINAMICA

    public GestionUsuarios() { //COSNTRUCTOR 
        // Al iniciar, dejamos un usuario administrador por defecto para pruebas
        if (listaUsuarios.isEmpty()) { // VERIFICA SI ESTA VACIA
            listaUsuarios.add(new Usuario("admin", "1234")); // Crea un nuevo objeto de tipo Usuario EN CASO SEA TRUE. En este caso, le está asignando dos credenciales básicasUNA
        }
    }

    // Método para registrar un nuevo usuario en la lista
    public void registrarUsuario(Usuario nuevoUsuario) { //  este metodo realiza una accion , es publico y no devuelve ningun valor.
                                                            // (Usuario nuevoUsuario): Esto es clave. El método necesita que le pases un objeto para poder trabajar.
                                                        // USUARIO ES LA CLASE
                                                        // nuevoUsuario NOMBRE QUE SE LE DA MIENTRAS ESTE AHI DENTRO 

        listaUsuarios.add(nuevoUsuario); // linea dnde se realiza el gaurdado
                                        //listaUsuarios , ES EL ARRAYA LIST DONDE SE GUARDAN TODAS LAS PERSOANS
                                        //(nuevoUsuario) OBJKETOA  GUARDAR
        System.out.println("¡Usuario '" + nuevoUsuario.getUsuario() + "' registrado con éxito!");
    }

    // Método para verificar si un nombre de usuario ya existe (evita duplicados)
    public boolean existeUsuario(String nombre) {
        for (Usuario u : listaUsuarios) {
            if (u.getUsuario().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    // Método para validar el Login buscando en toda la lista
    public boolean validarLogin(String userIngresado, String passIngresada) {
        for (Usuario u : listaUsuarios) {
            if (u.iniciarSesion(userIngresado, passIngresada)) {
                return true;
            }
        }
        return false;
    }
}