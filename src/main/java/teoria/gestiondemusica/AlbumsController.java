package teoria.gestiondemusica;

// Importaciones necesarias para manejar recursos y números aleatorios.
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Random;

// Importaciones de JavaFX para conectar el controlador con el archivo FXML.
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;

// Importaciones para manejar escenas, etiquetas, imágenes y contenedores.
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

// Importaciones para manejar ventanas y ventanas modales.
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Controlador de la ventana principal de álbumes.
 *
 * Esta clase se encarga de: - Obtener los álbumes registrados desde la clase
 * DatosMusica. - Seleccionar 6 álbumes aleatorios sin repetir. - Mostrar la
 * información de cada álbum en las tarjetas. - Abrir una ventana modal con las
 * canciones del álbum seleccionado. - Cerrar sesión y regresar a la pantalla de
 * login.
 *
 * Este controlador trabaja únicamente con arreglos.
 */
public class AlbumsController implements Initializable {

    /*
     * Tarjetas de álbumes.
     * Cada VBox representa una tarjeta completa en la interfaz.
     */
    @FXML
    private VBox card1, card2, card3, card4, card5, card6;

    /*
     * ImageView donde se coloca la portada de cada álbum.
     */
    @FXML
    private ImageView imgAlbum1, imgAlbum2, imgAlbum3, imgAlbum4, imgAlbum5, imgAlbum6;

    /*
     * Labels donde se coloca el nombre de cada álbum.
     */
    @FXML
    private Label lblNombre1, lblNombre2, lblNombre3, lblNombre4, lblNombre5, lblNombre6;

    /*
     * Labels donde se coloca el artista de cada álbum.
     */
    @FXML
    private Label lblArtista1, lblArtista2, lblArtista3, lblArtista4, lblArtista5, lblArtista6;

    /*
     * Labels donde se coloca el año de cada álbum.
     */
    @FXML
    private Label lblAnio1, lblAnio2, lblAnio3, lblAnio4, lblAnio5, lblAnio6;

    /*
     * Labels donde se coloca el número de canciones de cada álbum.
     */
    @FXML
    private Label lblCanciones1, lblCanciones2, lblCanciones3, lblCanciones4, lblCanciones5, lblCanciones6;

    /*
     * Arreglo donde se guardan solamente los 6 álbumes que se mostrarán
     * en la ventana principal.
     */
    private Album[] albumsMostrados = new Album[6];

    /*
     * Objeto Random para generar números aleatorios.
     * Se declara una sola vez para no crear un nuevo objeto cada vez.
     */
    private Random random = new Random();

    /**
     * Método initialize.
     *
     * Se ejecuta automáticamente cuando se carga albums.fxml. Aquí se cargan
     * los álbumes aleatorios en las tarjetas.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cargarAlbumsAleatorios();
    }

    /**
     * Carga 6 álbumes aleatorios sin repetirse.
     *
     * Este método: - Obtiene todos los álbumes registrados. - Verifica cuántos
     * álbumes válidos existen. - Selecciona 6 álbumes aleatorios sin repetir. -
     * Muestra los datos en las tarjetas. - Asigna eventos de clic a cada
     * tarjeta.
     */
    private void cargarAlbumsAleatorios() {

        /*
         * Se obtiene el arreglo completo de álbumes desde DatosMusica.
         */
        Album[] todosLosAlbums = DatosMusica.obtenerAlbums();

        /*
         * Validación para evitar errores si el arreglo viene vacío o nulo.
         */
        if (todosLosAlbums == null || todosLosAlbums.length == 0) {
            System.out.println("No hay álbumes registrados.");
            return;
        }

        /*
         * Se cuenta cuántos álbumes válidos hay.
         * Esto evita ciclos infinitos si existen posiciones null.
         */
        int totalValidos = contarAlbumsValidos(todosLosAlbums);

        /*
         * Si hay menos de 6 álbumes válidos, no se puede cumplir con las 6 tarjetas.
         */
        if (totalValidos < 6) {
            System.out.println("No hay suficientes álbumes válidos para mostrar 6 tarjetas.");
            return;
        }

        /*
         * Se seleccionan 6 álbumes aleatorios sin repetirse.
         */
        for (int i = 0; i < albumsMostrados.length; i++) {

            int posicionAleatoria;

            /*
             * Se genera una posición aleatoria hasta encontrar un álbum válido
             * que no se haya seleccionado antes.
             */
            do {
                posicionAleatoria = generarNumeroAleatorio(todosLosAlbums.length);
            } while (albumsMostradosContiene(todosLosAlbums[posicionAleatoria]));

            /*
             * Se guarda el álbum elegido dentro del arreglo de álbumes mostrados.
             */
            albumsMostrados[i] = todosLosAlbums[posicionAleatoria];
        }

        /*
         * Se muestran los álbumes seleccionados en las 6 tarjetas.
         */
        mostrarAlbum(albumsMostrados[0], imgAlbum1, lblNombre1, lblArtista1, lblAnio1, lblCanciones1);
        mostrarAlbum(albumsMostrados[1], imgAlbum2, lblNombre2, lblArtista2, lblAnio2, lblCanciones2);
        mostrarAlbum(albumsMostrados[2], imgAlbum3, lblNombre3, lblArtista3, lblAnio3, lblCanciones3);
        mostrarAlbum(albumsMostrados[3], imgAlbum4, lblNombre4, lblArtista4, lblAnio4, lblCanciones4);
        mostrarAlbum(albumsMostrados[4], imgAlbum5, lblNombre5, lblArtista5, lblAnio5, lblCanciones5);
        mostrarAlbum(albumsMostrados[5], imgAlbum6, lblNombre6, lblArtista6, lblAnio6, lblCanciones6);

        /*
         * Se redondean las portadas de los álbumes.
         */
        redondearPortada(imgAlbum1);
        redondearPortada(imgAlbum2);
        redondearPortada(imgAlbum3);
        redondearPortada(imgAlbum4);
        redondearPortada(imgAlbum5);
        redondearPortada(imgAlbum6);

        /*
         * Se asignan los eventos de clic a las tarjetas.
         */
        asignarEventos();
    }

    /**
     * Cuenta cuántos álbumes válidos existen en el arreglo.
     *
     * @param albums arreglo de álbumes
     * @return cantidad de álbumes que no son null
     */
    private int contarAlbumsValidos(Album[] albums) {

        int contador = 0;

        for (int i = 0; i < albums.length; i++) {
            if (albums[i] != null) {
                contador++;
            }
        }

        return contador;
    }

    /**
     * Genera un número aleatorio entre 0 y limite - 1.
     *
     * @param limite tamaño máximo del arreglo
     * @return número aleatorio generado
     */
    private int generarNumeroAleatorio(int limite) {
        return random.nextInt(limite);
    }

    /**
     * Verifica si un álbum ya fue seleccionado.
     *
     * Este método también considera inválido un álbum null.
     *
     * @param album álbum que se desea revisar
     * @return true si el álbum ya existe o es null, false si no está repetido
     */
    private boolean albumsMostradosContiene(Album album) {

        /*
         * Si el álbum es null, se considera inválido.
         */
        if (album == null) {
            return true;
        }

        /*
         * Se revisa si el álbum ya fue guardado en albumsMostrados.
         */
        for (int i = 0; i < albumsMostrados.length; i++) {
            if (albumsMostrados[i] == album) {
                return true;
            }
        }

        return false;
    }

    /**
     * Muestra los datos de un álbum en una tarjeta.
     *
     * @param album álbum que se mostrará
     * @param imagen ImageView donde se mostrará la portada
     * @param nombre Label donde se mostrará el nombre del álbum
     * @param artista Label donde se mostrará el artista
     * @param anio Label donde se mostrará el año
     * @param canciones Label donde se mostrará el número de canciones
     */
    private void mostrarAlbum(Album album, ImageView imagen, Label nombre, Label artista, Label anio, Label canciones) {

        /*
         * Validación para evitar errores si el álbum está vacío.
         */
        if (album == null) {
            return;
        }

        /*
         * Se intenta cargar la portada del álbum.
         */
        try {
            URL recursoImagen = getClass().getResource(album.getPortada());

            if (recursoImagen != null) {
                Image img = new Image(recursoImagen.toExternalForm());
                imagen.setImage(img);
            } else {
                System.out.println("No se encontró la portada: " + album.getPortada());
            }

        } catch (Exception e) {
            System.out.println("Error al cargar la portada: " + album.getPortada());
            System.out.println("Detalle: " + e.getMessage());
        }

        /*
         * Se colocan los datos del álbum en los labels correspondientes.
         */
        nombre.setText(album.getNombreAlbum());
        artista.setText(album.getArtista());
        anio.setText(String.valueOf(album.getAnio()));
        canciones.setText(album.getNumCanciones() + " canciones");
    }

    /**
     * Asigna los eventos de clic a cada tarjeta.
     *
     * Cuando el usuario da clic sobre una tarjeta, se abre la ventana modal de
     * canciones con el álbum correspondiente.
     */
    private void asignarEventos() {
        card1.setOnMouseClicked(event -> abrirCanciones(albumsMostrados[0]));
        card2.setOnMouseClicked(event -> abrirCanciones(albumsMostrados[1]));
        card3.setOnMouseClicked(event -> abrirCanciones(albumsMostrados[2]));
        card4.setOnMouseClicked(event -> abrirCanciones(albumsMostrados[3]));
        card5.setOnMouseClicked(event -> abrirCanciones(albumsMostrados[4]));
        card6.setOnMouseClicked(event -> abrirCanciones(albumsMostrados[5]));
    }

    /**
     * Abre la ventana modal de canciones.
     *
     * @param albumSeleccionado álbum seleccionado por el usuario
     */
    private void abrirCanciones(Album albumSeleccionado) {

        /*
         * Se valida que exista un álbum seleccionado.
         */
        if (albumSeleccionado == null) {
            System.out.println("No hay álbum seleccionado.");
            return;
        }

        try {
            /*
             * Ruta del archivo canciones.fxml.
             */
            String rutaFXML = "/teoria/gestiondemusica/canciones.fxml";

            /*
             * Se busca el recurso FXML.
             */
            URL recursoFXML = getClass().getResource(rutaFXML);

            /*
             * Si no se encuentra el FXML, se muestra el error y no se continúa.
             */
            if (recursoFXML == null) {
                System.out.println("No se encontró el archivo FXML: " + rutaFXML);
                return;
            }

            /*
             * Se carga el FXML.
             */
            FXMLLoader loader = new FXMLLoader(recursoFXML);

            /*
             * Se crea la escena de canciones.
             */
            Scene scene = new Scene(loader.load());

            /*
             * Ruta del CSS de canciones.
             */
            String rutaCSS = "/css/estilosCanciones.css";

            /*
             * Se busca el CSS.
             */
            URL recursoCSS = getClass().getResource(rutaCSS);

            /*
             * Si el CSS existe, se aplica. Si no, la ventana abre sin estilos.
             */
            if (recursoCSS != null) {
                scene.getStylesheets().add(recursoCSS.toExternalForm());
            } else {
                System.out.println("No se encontró el archivo CSS: " + rutaCSS);
            }

            /*
             * Se obtiene el controlador de canciones.fxml.
             */
            CancionesController controller = loader.getController();

            /*
             * Se envía el álbum seleccionado al controlador de canciones.
             */
            controller.recibirAlbum(albumSeleccionado);

            /*
             * Se crea una ventana nueva para mostrar las canciones.
             */
            Stage stage = new Stage();
            stage.setTitle("Canciones - " + albumSeleccionado.getNombreAlbum());
            stage.setScene(scene);

            /*
             * Se configura como ventana modal.
             */
            stage.initModality(Modality.APPLICATION_MODAL);
            
            stage.setResizable(false); // Evita que el tamaño de la ventana sea manipulable

            /*
             * Al cerrar la ventana, se detiene la reproducción.
             */
            stage.setOnCloseRequest(event -> {
                controller.detenerReproduccion();
            });

            /*
             * Se muestra la ventana y se espera a que sea cerrada.
             */
            stage.showAndWait();

        } catch (Exception e) {
            System.out.println("Error al abrir la ventana de canciones: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Método que se ejecuta al presionar el botón Cerrar Sesión.
     *
     * Cierra la ventana de álbumes y vuelve a abrir la ventana de login.
     *
     * Este método debe coincidir con el On Action del botón en albums.fxml:
     * cerrarSesionButtonClick
     */
    @FXML
    private void cerrarSesionButtonClick() {

        try {
            /*
             * Ruta del archivo login.fxml.
             */
            String rutaFXML = "/teoria/gestiondemusica/login.fxml";

            /*
             * Se busca el recurso FXML del login.
             */
            URL recursoFXML = getClass().getResource(rutaFXML);

            /*
             * Si no se encuentra el FXML, no se continúa.
             */
            if (recursoFXML == null) {
                System.out.println("No se encontró el archivo FXML: " + rutaFXML);
                return;
            }

            /*
             * Se carga la ventana de login.
             */
            FXMLLoader loader = new FXMLLoader(recursoFXML);
            Scene scene = new Scene(loader.load());

            /*
             * Ruta del CSS del login.
             */
            String rutaCSS = "/css/estilosLogin.css";

            /*
             * Se busca el CSS.
             */
            URL recursoCSS = getClass().getResource(rutaCSS);

            /*
             * Si el CSS existe, se aplica.
             */
            if (recursoCSS != null) {
                scene.getStylesheets().add(recursoCSS.toExternalForm());
            } else {
                System.out.println("No se encontró el archivo CSS: " + rutaCSS);
            }

            /*
             * Se crea una nueva ventana para el login.
             */
            Stage stage = new Stage();
            stage.setTitle("Music App - Login");
            stage.setScene(scene);
            stage.show();

            /*
             * Se obtiene la ventana actual de álbumes usando card1.
             */
            Stage ventanaActual = (Stage) card1.getScene().getWindow();

            /*
             * Se cierra la ventana de álbumes.
             */
            ventanaActual.close();

        } catch (Exception e) {
            System.out.println("Error al cerrar sesión: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Aplica bordes redondeados a una portada de álbum.
     *
     * Este método usa un Rectangle como clip para recortar el ImageView y hacer
     * que la imagen se vea con esquinas redondeadas.
     *
     * @param imageView ImageView al que se le aplicará el redondeado
     */
    private void redondearPortada(ImageView imageView) {

        Rectangle clip = new Rectangle();

        clip.setWidth(imageView.getFitWidth());
        clip.setHeight(imageView.getFitHeight());

        clip.setArcWidth(20);
        clip.setArcHeight(20);

        imageView.setClip(clip);
    }
}
