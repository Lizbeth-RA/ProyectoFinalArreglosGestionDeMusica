package teoria.gestiondemusica;

/**
 * Clase que representa al usuario que puede iniciar sesión en la aplicación.
 *
 * Esta clase pertenece al modelo del sistema y se encarga de almacenar los
 * datos de acceso del usuario, además de validar si las credenciales ingresadas
 * en el login son correctas.
 */
public class Usuario {

    /*
     * Nombre de usuario registrado en el sistema.
     */
    private String usuario;

    /*
     * Contraseña registrada para el usuario.
     */
    private String contraseña;

    /**
     * Constructor de la clase Usuario.
     *
     * Sirve para crear un usuario con su nombre de usuario y contraseña.
     *
     * @param usuario nombre de usuario registrado
     * @param contraseña contraseña registrada
     */
    public Usuario(String usuario, String contraseña) {
        this.usuario = usuario;
        this.contraseña = contraseña;
    }

    /**
     * Valida si el usuario y contraseña ingresados coinciden con los datos
     * registrados en el objeto Usuario.
     *
     * Este método se utiliza desde LoginController para permitir o negar el
     * acceso a la aplicación.
     *
     * @param usuarioIngresado usuario escrito en el login
     * @param passwordIngresado contraseña escrita en el login
     * @return true si los datos son correctos, false si son incorrectos
     */
    public boolean validarUsuario(String usuarioIngresado, String passwordIngresado) {

        /*
         * Si alguno de los datos recibidos es null, se regresa false
         * para evitar errores de tipo NullPointerException.
         */
        if (usuarioIngresado == null || passwordIngresado == null) {
            return false;
        }

        /*
         * Se comparan los datos ingresados con los datos registrados.
         */
        return usuario.equals(usuarioIngresado) && contraseña.equals(passwordIngresado);
    }

    /**
     * Obtiene el nombre de usuario registrado.
     *
     * @return nombre de usuario
     */
    public String getUsuario() {
        return usuario;
    }

    /**
     * Obtiene la contraseña registrada.
     *
     * Aunque el atributo se llama contraseña, se deja el método como
     * getPassword porque así lo está usando LoginController.
     *
     * @return contraseña del usuario
     */
    public String getPassword() {
        return contraseña;
    }

    /**
     * Modifica el nombre de usuario.
     *
     * @param usuario nuevo nombre de usuario
     */
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    /**
     * Modifica la contraseña del usuario.
     *
     * Aunque el atributo se llama contraseña, se deja el método como
     * setPassword para mantener compatibilidad con el resto del código.
     *
     * @param password nueva contraseña
     */
    public void setPassword(String password) {
        this.contraseña = password;
    }
}
