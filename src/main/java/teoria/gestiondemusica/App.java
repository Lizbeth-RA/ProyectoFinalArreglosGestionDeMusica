package teoria.gestiondemusica;

// Importación principal para crear una aplicación JavaFX.
import javafx.application.Application;

// Importaciones necesarias para cargar archivos FXML.
import javafx.fxml.FXMLLoader;

// Importaciones para manejar la raíz de la interfaz y la escena.
import javafx.scene.Parent;
import javafx.scene.Scene;

// Importación para manejar la ventana principal.
import javafx.stage.Stage;

// Importaciones para manejar errores y rutas de recursos.
import java.io.IOException;
import java.net.URL;

/**
 * Clase principal de la aplicación Music App.
 *
 * Esta clase se encarga de: - Iniciar la aplicación JavaFX. - Cargar la primera
 * ventana, que en este caso es el login. - Crear la escena principal. - Mostrar
 * la ventana inicial.
 *
 * La aplicación inicia cargando el archivo login.fxml.
 */
public class App extends Application {

    /*
     * Escena principal de la aplicación.
     *
     * Se declara como static para poder cambiar la raíz de la escena
     * desde el método setRoot si en algún momento se necesita cambiar
     * de interfaz dentro de la misma ventana.
     */
    private static Scene scene;

    /**
     * Método start.
     *
     * Este método se ejecuta automáticamente cuando inicia la aplicación
     * JavaFX.
     *
     * @param stage ventana principal de la aplicación
     */
    @Override
    public void start(Stage stage) {

        /*
         * Se usa try-catch para evitar que el programa se cierre sin explicación
         * si ocurre un error al cargar el archivo login.fxml.
         */
        try {

            /*
             * Se carga el archivo login.fxml y se crea la escena principal.
             */
            scene = new Scene(loadFXML("login"));

            /*
             * Se asigna el título de la ventana principal.
             */
            stage.setTitle("Music App - Login");

            /*
             * Se asigna la escena al Stage principal.
             */
            stage.setScene(scene);
            
            stage.setResizable(false); // Evita que el tamaño de la ventana sea manipulable

            /*
             * Se muestra la ventana.
             */
            stage.show();

        } catch (IOException e) {

            /*
             * Si ocurre un error al cargar el FXML, se muestra en consola.
             */
            System.out.println("Error al iniciar la aplicación.");
            System.out.println("No se pudo cargar login.fxml.");
            System.out.println("Detalle del error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Cambia la raíz de la escena actual por otro archivo FXML.
     *
     * Este método puede usarse si quieres cambiar de pantalla dentro de la
     * misma ventana.
     *
     * @param fxml nombre del archivo FXML sin la extensión .fxml
     * @throws IOException si no se puede cargar el archivo FXML
     */
    static void setRoot(String fxml) throws IOException {

        /*
         * Se valida que la escena ya haya sido creada.
         */
        if (scene == null) {
            throw new IOException("La escena principal no ha sido inicializada.");
        }

        /*
         * Se cambia la raíz de la escena.
         */
        scene.setRoot(loadFXML(fxml));
    }

    /**
     * Carga un archivo FXML ubicado dentro del paquete:
     *
     * /teoria/gestiondemusica/
     *
     * Por ejemplo: - login.fxml - albums.fxml - canciones.fxml
     *
     * @param fxml nombre del archivo FXML sin la extensión .fxml
     * @return Parent con la interfaz cargada
     * @throws IOException si el archivo no existe o no puede cargarse
     */
    private static Parent loadFXML(String fxml) throws IOException {

        /*
         * Se construye la ruta absoluta del archivo FXML.
         */
        String rutaFXML = "/teoria/gestiondemusica/" + fxml + ".fxml";

        /*
         * Se busca el archivo dentro de resources.
         */
        URL recurso = App.class.getResource(rutaFXML);

        /*
         * Si el recurso no existe, se lanza un error claro.
         */
        if (recurso == null) {
            throw new IOException("No se encontró el archivo FXML: " + rutaFXML);
        }

        /*
         * Se crea el FXMLLoader usando la ruta encontrada.
         */
        FXMLLoader fxmlLoader = new FXMLLoader(recurso);

        /*
         * Se carga y devuelve la interfaz.
         */
        return fxmlLoader.load();
    }

    /**
     * Método main.
     *
     * Es el punto de entrada del programa. Ejecuta la aplicación JavaFX.
     *
     * @param args argumentos de ejecución
     */
    public static void main(String[] args) {
        launch();
    }
}
