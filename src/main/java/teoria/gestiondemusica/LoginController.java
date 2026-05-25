package teoria.gestiondemusica;

// Importación necesaria para manejar errores al cargar archivos FXML.
import java.io.IOException;
import java.net.URL;

// Importaciones de JavaFX para conectar elementos del FXML con el controlador.
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

// Importaciones para manejar escenas, botones, etiquetas y campos de texto.
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

// Importación para manejar ventanas.
import javafx.stage.Stage;

/**
 * Controlador de la ventana de inicio de sesión.
 *
 * Esta clase se encarga de: - Obtener el usuario y la contraseña escritos en la
 * interfaz. - Validar que los campos no estén vacíos. - Validar que el usuario
 * y contraseña sean correctos. - Abrir la ventana principal de álbumes si los
 * datos son correctos. - Mostrar mensajes de error si los datos son
 * incorrectos.
 */
public class LoginController {

    /*
     * Campo de texto donde el usuario escribe su nombre de usuario.
     * Debe tener el mismo fx:id en el archivo login.fxml.
     */
    @FXML
    private TextField txtUsuario;

    /*
     * Campo de contraseña donde el usuario escribe su contraseña.
     * Debe tener el mismo fx:id en el archivo login.fxml.
     */
    @FXML
    private PasswordField txtContraseña;

    /*
     * Botón que permite iniciar sesión.
     * Se usa también para obtener la ventana actual y cerrarla.
     */
    @FXML
    private Button btnIniciarSesion;

    /*
     * Label donde se mostrarán los mensajes de error del login.
     */
    @FXML
    private Label lblError;

    /*
     * Usuario registrado de prueba.
     * 
     * En este caso, las credenciales correctas son:
     * Usuario: demo
     * Contraseña: demo
     */
    private Usuario usuarioRegistrado = new Usuario("demo", "demo");

    /**
     * Método que se ejecuta cuando el usuario presiona el botón "Iniciar
     * Sesión".
     *
     * Este método debe estar conectado desde Scene Builder en: Code -> On
     * Action
     *
     * Nombre del método: iniciarSessionButtonClick
     */
    @FXML
    protected void iniciarSessionButtonClick() {

        /*
         * Se obtiene el texto escrito en el campo de usuario.
         */
        String usuario = txtUsuario.getText();

        /*
         * Se obtiene el texto escrito en el campo de contraseña.
         */
        String password = txtContraseña.getText();

        /*
         * Limpia el mensaje de error antes de validar.
         */
        lblError.setText("");

        /*
         * Validación para evitar que el campo usuario esté vacío.
         */
        if (usuario.isEmpty()) {
            lblError.setText("El campo usuario no puede estar vacío.");
            txtUsuario.requestFocus();
            return;
        }

        /*
         * Validación para evitar que el campo contraseña esté vacío.
         */
        if (password.isEmpty()) {
            lblError.setText("El campo contraseña no puede estar vacío.");
            txtContraseña.requestFocus();
            return;
        }

        /*
         * Validación de usuario y contraseña.
         * 
         * Se usa el método validarUsuario de la clase Usuario.
         * Si el método regresa false, significa que los datos son incorrectos.
         */
        if (!usuarioRegistrado.validarUsuario(usuario, password)) {
            lblError.setText("Usuario o contraseña incorrectos.");
            return;
        }

        /*
         * Si todas las validaciones fueron correctas,
         * se abre la ventana principal de álbumes.
         */
        abrirVentanaAlbums();
    }

    /**
     * Método encargado de abrir la ventana principal de álbumes.
     *
     * También cierra la ventana actual de login para que solo quede visible la
     * ventana de álbumes.
     */
    private void abrirVentanaAlbums() {

        try {
            /*
             * Ruta del archivo albums.fxml dentro de resources.
             */
            String rutaFXML = "/teoria/gestiondemusica/albums.fxml";

            /*
             * Se busca el archivo FXML.
             */
            URL recursoFXML = getClass().getResource(rutaFXML);

            /*
             * Si el FXML no existe, se muestra un error claro.
             */
            if (recursoFXML == null) {
                lblError.setText("No se encontró albums.fxml.");
                System.out.println("No se encontró el archivo: " + rutaFXML);
                return;
            }

            /*
             * Se carga el archivo FXML de la ventana de álbumes.
             */
            FXMLLoader loader = new FXMLLoader(recursoFXML);

            /*
             * Se crea una escena con el contenido del FXML.
             */
            Scene scene = new Scene(loader.load());

            /*
             * Ruta del archivo CSS de álbumes.
             */
            String rutaCSS = "/css/estilosAlbums.css";

            /*
             * Se busca el archivo CSS.
             */
            URL recursoCSS = getClass().getResource(rutaCSS);

            /*
             * Si el CSS existe, se aplica.
             * Si no existe, no se detiene el programa.
             */
            if (recursoCSS != null) {
                scene.getStylesheets().add(recursoCSS.toExternalForm());
            } else {
                System.out.println("No se encontró el archivo CSS: " + rutaCSS);
            }

            /*
             * Se crea una nueva ventana para mostrar los álbumes.
             */
            Stage stage = new Stage();

            /*
             * Se coloca el título de la ventana.
             */
            stage.setTitle("Music App - Álbumes");

            /*
             * Se asigna la escena a la ventana.
             */
            stage.setScene(scene);

            stage.setResizable(false); // Evita que el tamaño de la ventana sea manipulable
            
            /*
             * Se muestra la ventana de álbumes.
             */
            stage.show();

            /*
             * Se obtiene la ventana actual del login.
             */
            Stage loginStage = (Stage) btnIniciarSesion.getScene().getWindow();

            /*
             * Se cierra la ventana de login.
             */
            loginStage.close();

        } catch (IOException e) {

            /*
             * Si ocurre un error al cargar el FXML, se muestra en pantalla.
             */
            lblError.setText("Error al abrir la ventana de álbumes.");

            /*
             * Se imprime el error completo en consola para poder corregirlo.
             */
            System.out.println("Error al abrir albums.fxml: " + e.getMessage());
            e.printStackTrace();

        } catch (Exception e) {

            /*
             * Captura cualquier otro error inesperado.
             */
            lblError.setText("Ocurrió un error inesperado.");

            System.out.println("Error inesperado en LoginController: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
