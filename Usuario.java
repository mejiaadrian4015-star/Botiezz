public class Usuario {

    private String usuario;
    private String contraseña;

    public Usuario(String usuario, String contraseña) {
        this.usuario = usuario;
        this.contraseña = contraseña;
    }

    // ==========================================
    // MÉTODO GETTER AQUÍ ABAJO
    // ==========================================
    public String getUsuario() {
        return this.usuario;
    }

    public boolean iniciarSesion(String usuarioIngresado, String contraseñaIngresada) {
        return usuario.equals(usuarioIngresado) &&
                contraseña.equals(contraseñaIngresada);
    }
}