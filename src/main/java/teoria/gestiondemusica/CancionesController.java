package teoria.gestiondemusica;

// Importaciones necesarias para trabajar con recursos y la inicialización del controlador.
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;

// Importaciones de JavaFX para conectar elementos del FXML.
import javafx.fxml.FXML;
import javafx.fxml.Initializable;

// Importaciones de controles gráficos.
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Slider;

// Importaciones para manejar imágenes.
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

// Importaciones para reproducir archivos de audio.
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

// Importación para manejar ventanas.
import javafx.stage.Stage;

// Importación para manejar la duración y el tiempo de reproducción.
import javafx.util.Duration;

// Importación para manejar el boton de pausa
import javafx.geometry.Pos;
import javafx.scene.control.ContentDisplay;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;

// Importacion para manejar el ListView
import javafx.scene.control.ListCell;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

//importacion para poder inicializar los sliders con progreso blanco
import javafx.application.Platform;

//importacion para modificar las acciones del taclado
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

/**
 * Controlador de la ventana de canciones.
 *
 * Esta clase se encarga de: - Recibir el álbum seleccionado desde la ventana
 * principal. - Mostrar la información del álbum. - Mostrar la portada del
 * álbum. - Cargar las canciones correspondientes en un ListView. - Reproducir
 * canciones. - Pausar y reanudar canciones. - Cambiar a la canción anterior o
 * siguiente. - Controlar el volumen. - Controlar el progreso de reproducción. -
 * Detener la música al cerrar la ventana.
 *
 * Este controlador no usa ArrayList. Las canciones vienen desde un arreglo
 * guardado dentro de cada objeto Album.
 */
public class CancionesController implements Initializable {

    // Botón para cerrar la ventana de canciones.
    @FXML
    private Button btnVolver;

    // Botón para reproducir o pausar la canción.
    @FXML
    private Button btnPlay, btnPlayAlbum;

    // Boton para poner modo aleatorio
    @FXML
    private Button btnAleatorio;

    // --------ListView------
    // ListView donde se muestran las canciones del álbum.
    @FXML
    private ListView<Cancion> listCanciones;

    //--------ImageView--------
    // ImageView pequeño usado en la parte inferior del reproductor.
    @FXML
    private ImageView imgPortadaActual;

    // ImageView principal donde se muestra la portada grande del álbum.
    @FXML
    private ImageView imgPortada;

    //--------Sliders--------
    // Slider que muestra y controla el progreso de la canción.
    @FXML
    private Slider sliderProgreso;

    // Slider que controla el volumen.
    @FXML
    private Slider sliderVolumen;

    //--------Labels---------
    // Label donde se muestra el artista de la canción actual.
    @FXML
    private Label lblArtistaActual;

    // Label que muestra el tiempo actual de reproducción.
    @FXML
    private Label lblTiempoActual;

    // Label que muestra la duración total de la canción.
    @FXML
    private Label lblTiempoTotal;

    // Label donde se muestra el nombre de la canción actual.
    @FXML
    private Label lblCancionActual;

    // Label donde se muestra el nombre del álbum seleccionado.
    @FXML
    private Label lblAlbum;

    // Label donde se muestra el nombre del artista.
    @FXML
    private Label lblArtista;

    // Label donde se muestra el año y el número de canciones del álbum.
    @FXML
    private Label lblInfoAlbum;
    
    // Label para controlar el diseño del icono de volumen
    @FXML
    private Label lblIconoVolumen;

    //-----Variables-------
    // Variable que guarda el álbum recibido desde AlbumsController.
    private Album albumSeleccionado;

    // Reproductor de audio de JavaFX.
    private MediaPlayer mediaPlayer;

    // Guarda la posición de la canción actual dentro del arreglo. Inicia en -1 porque al abrir la ventana todavía no hay canción seleccionada.
    private int indiceCancionActual = -1;

    // Indica si el usuario está moviendo manualmente el slider de progreso.
    private boolean usuarioMoviendoSlider = false;

    /*
    * Indica si la reproducción aleatoria está activada.
     */
    private boolean modoAleatorio = false;

    /*
    * Objeto Random para seleccionar canciones aleatorias.
     */
    private Random random = new Random();
    
    /*
     * Guarda el volumen que tenía el usuario antes de mutear.
     */
    private double volumenAntesDeMute = 30;

    /*
     * Indica si el sonido está muteado manualmente desde el icono.
     */
    private boolean estaMuteado = false;

    //-----------Metodos----------
    /**
     * Método initialize.
     *
     * Se ejecuta automáticamente al cargar canciones.fxml.
     *
     * @param url
     * @param rb
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {

        configurarListaCanciones();

        /*
         * Doble clic sobre una canción para reproducirla.
         */
        listCanciones.setOnMouseClicked(event
                -> {
            if (event.getClickCount() == 2) {
                reproducirCancionSeleccionada();
            }
        });

        /*
        * Configuración inicial del slider de volumen.
         */
        sliderVolumen.setMin(0);
        sliderVolumen.setMax(100);
        sliderVolumen.setValue(30);

        /*
        * Cada vez que el usuario mueve el volumen:
        * - Se actualiza el volumen real del MediaPlayer.
        * - Se actualiza visualmente el color del slider.
        * - Cambia el incono del volumen
         */
        sliderVolumen.valueProperty().addListener((obs, valorAnterior, valorNuevo) -> {
            if (mediaPlayer != null) {
                mediaPlayer.setVolume(valorNuevo.doubleValue() / 100.0);
            }
            
            /*
             * Si el usuario sube el volumen manualmente después de estar muteado,
             * se considera que ya desmuteó.
             */
            if (valorNuevo.doubleValue() > 0) {
                estaMuteado = false;
                volumenAntesDeMute = valorNuevo.doubleValue();
            }

            actualizarIconoVolumen();
            actualizarColorSliderVolumen();
        });
        
        lblIconoVolumen.setOnMouseClicked(event -> mutearDesmutearVolumen());
        lblIconoVolumen.setStyle("-fx-cursor: hand;");

        /*
         * Valores iniciales del slider de progreso.
         */
        sliderProgreso.setValue(0);
        sliderProgreso.setMin(0);

        /*
         * Cuando el usuario empieza a mover el slider,
         * se activa la bandera para que el MediaPlayer no lo esté moviendo al mismo tiempo.
         */
        sliderProgreso.setOnMousePressed(event
                -> {
            usuarioMoviendoSlider = true;
        });

        /*
         * Mientras el usuario arrastra el slider, se actualiza visualmente
         * la barra y el tiempo actual en tiempo real.
         */
        sliderProgreso.valueProperty().addListener((obs, valorAnterior, valorNuevo)
                -> {
            actualizarColorSliderProgreso();

            if (usuarioMoviendoSlider) {
                lblTiempoActual.setText(formatearTiempo(Duration.seconds(valorNuevo.doubleValue())));
            }
        });

        /*
         * Cuando el usuario suelta el slider, la canción salta al punto seleccionado.
         */
        sliderProgreso.setOnMouseReleased(event
                -> {
            if (mediaPlayer != null) {
                mediaPlayer.seek(Duration.seconds(sliderProgreso.getValue()));
            }

            usuarioMoviendoSlider = false;
            actualizarColorSliderProgreso();
        });

        /*
         * Valores iniciales de los textos del reproductor.
         */
        lblCancionActual.setText("Selecciona una canción");
        lblArtistaActual.setText("");
        lblTiempoActual.setText("0:00");
        lblTiempoTotal.setText("0:00");
        mostrarIconoPlay();

        sliderProgreso.setFocusTraversable(false);
        sliderVolumen.setFocusTraversable(false);

        /*
         * Platform.runLater permite ejecutar estas instrucciones después de que
         * JavaFX termine de dibujar la ventana. Así los tracks de los sliders
         * ya existen y pueden recibir el color correctamente desde el inicio.
         */
        Platform.runLater(()
                -> {
            configurarTeclado();
            Platform.runLater(() -> {
                actualizarIconoVolumen();
                actualizarColorSliderVolumen();
                actualizarColorSliderProgreso();
            });
        });
    }

    /**
     * Recibe el álbum seleccionado desde AlbumsController.
     *
     * @param album álbum seleccionado por el usuario
     */
    public void recibirAlbum(Album album) {

        /*
         * Validación para evitar errores si el álbum llega vacío.
         */
        if (album == null) {
            lblAlbum.setText("Álbum no disponible");
            lblArtista.setText("");
            lblInfoAlbum.setText("");
            lblCancionActual.setText("No se recibió ningún álbum");
            return;
        }

        /*
         * Se guarda el álbum recibido.
         */
        this.albumSeleccionado = album;

        /*
         * Se muestran los datos del álbum.
         */
        lblAlbum.setText(album.getNombreAlbum());
        lblArtista.setText(album.getArtista());
        lblInfoAlbum.setText(album.getAnio() + "  •  " + album.getNumCanciones() + " canciones");

        /*
         * Se carga la portada del álbum de forma segura.
         */
        cargarPortada(album);

        /*
         * Se limpia la lista antes de cargar las canciones.
         */
        listCanciones.getItems().clear();

        /*
         * Validación para evitar error si el arreglo de canciones viene vacío.
         */
        if (album.getCanciones() == null || album.getCanciones().length == 0) {
            lblCancionActual.setText("Este álbum no tiene canciones");
            return;
        }

        /*
         * Se recorren las canciones usando arreglo.
         */
        for (Cancion cancione : album.getCanciones()) {
            if (cancione != null) {
                listCanciones.getItems().add(cancione);
            }
        }
    }

    /**
     * Carga la portada del álbum en los ImageView.
     *
     * @param album álbum del que se tomará la portada
     */
    private void cargarPortada(Album album) {

        try {
            URL recursoImagen = getClass().getResource(album.getPortada());

            if (recursoImagen != null) {
                Image imagen = new Image(recursoImagen.toExternalForm());
                imgPortada.setImage(imagen);
                imgPortadaActual.setImage(imagen);
            } else {
                System.out.println("No se encontró la portada: " + album.getPortada());
            }

        } catch (Exception e) {
            System.out.println("Error al cargar la portada: " + album.getPortada());
            System.out.println("Detalle: " + e.getMessage());
        }
    }

    /**
     * Reproduce la canción seleccionada en el ListView.
     */
    private void reproducirCancionSeleccionada() {

        Cancion cancion = listCanciones.getSelectionModel().getSelectedItem();

        if (cancion == null) {
            lblCancionActual.setText("Selecciona una canción");
            return;
        }

        indiceCancionActual = listCanciones.getSelectionModel().getSelectedIndex();

        reproducirCancion(cancion);
    }

    /**
     * Reproduce una canción específica.
     *
     * @param cancion canción que se desea reproducir
     */
    private void reproducirCancion(Cancion cancion) {

        try {
            /*
             * Validación para evitar errores si la canción viene vacía.
             */
            if (cancion == null) {
                lblCancionActual.setText("Canción no disponible");
                return;
            }

            /*
             * Se detiene cualquier canción anterior.
             */
            detenerCancionActual();

            /*
             * Se busca la ruta del archivo de audio.
             */
            URL rutaAudio = getClass().getResource(cancion.getArchivoAudio());

            /*
             * Si no se encuentra el archivo, se muestra el error sin cerrar el programa.
             */
            if (rutaAudio == null) {
                lblCancionActual.setText("Audio no encontrado");
                lblArtistaActual.setText(cancion.getTitulo());
                mostrarIconoPlay();
                lblTiempoActual.setText("0:00");
                lblTiempoTotal.setText("0:00");
                sliderProgreso.setValue(0);

                System.out.println("No se encontró el archivo de audio: " + cancion.getArchivoAudio());
                return;
            }

            /*
             * Se crea el objeto Media.
             */
            Media media = new Media(rutaAudio.toExternalForm());

            /*
             * Se crea el reproductor.
             */
            mediaPlayer = new MediaPlayer(media);

            /*
             * Se aplica el volumen actual.
             */
            mediaPlayer.setVolume(sliderVolumen.getValue() / 100.0);

            /*
             * Se actualiza la información visual.
             */
            lblCancionActual.setText(cancion.getTitulo());

            if (albumSeleccionado != null) {
                lblArtistaActual.setText(albumSeleccionado.getArtista());
            } else {
                lblArtistaActual.setText("");
            }

            mostrarIconoPausa();

            /*
             * Cuando el audio está listo, se obtiene su duración.
             */
            mediaPlayer.setOnReady(()
                    -> {
                Duration duracionTotal = media.getDuration();

                sliderProgreso.setMin(0);
                sliderProgreso.setMax(duracionTotal.toSeconds());
                sliderProgreso.setValue(0);

                lblTiempoActual.setText("0:00");
                lblTiempoTotal.setText(formatearTiempo(duracionTotal));

                actualizarColorSliderProgreso();
            });

            mediaPlayer.currentTimeProperty().addListener((obs, tiempoAnterior, tiempoNuevo)
                    -> {
                if (!usuarioMoviendoSlider) {
                    sliderProgreso.setValue(tiempoNuevo.toSeconds());
                    lblTiempoActual.setText(formatearTiempo(tiempoNuevo));
                }
            });

            /*
             * Al terminar la canción, se reproduce la siguiente.
             */
            mediaPlayer.setOnEndOfMedia(() -> reproducirSiguiente());

            /*
             * Se reproduce el audio.
             */
            mediaPlayer.play();

        } catch (Exception e) {
            lblCancionActual.setText("Error al reproducir");
            lblArtistaActual.setText("");
            mostrarIconoPlay();

            System.out.println("Error al reproducir: " + e.getMessage());
        }
    }

    @FXML
    /**
     * Controla el botón play/pausa.
     */
    protected void playPausa() {

        /*
         * Si no hay canción cargada, intenta reproducir la seleccionada.
         */
        if (mediaPlayer == null) {
            reproducirCancionSeleccionada();
            return;
        }

        MediaPlayer.Status estado = mediaPlayer.getStatus();

        /*
         * Si está reproduciendo, pausa.
         */
        if (estado == MediaPlayer.Status.PLAYING) {
            mediaPlayer.pause();
            mostrarIconoPlay();
        } else {
            /*
             * Si está pausada o detenida, reproduce.
             */
            mediaPlayer.play();
            mostrarIconoPausa();
        }
    }

    /**
     * Reproduce o pausa el álbum desde el botón principal superior.
     *
     * Si no hay una canción cargada: - Si el modo aleatorio está apagado,
     * inicia desde la primera canción. - Si el modo aleatorio está activado,
     * inicia desde una canción aleatoria.
     *
     * Si ya hay una canción cargada: - Si está sonando, la pausa. - Si está
     * pausada, la reanuda.
     */
    @FXML
    protected void playPausaAlbum() {

        /*
         * Validación para evitar errores si no hay álbum o canciones.
         */
        if (albumSeleccionado == null || albumSeleccionado.getCanciones() == null || albumSeleccionado.getCanciones().length == 0) {
            return;
        }

        /*
         * Si no hay ninguna canción cargada todavía,
         * se decide cómo iniciar según el modo aleatorio.
         */
        if (mediaPlayer == null) {

            /*
             * Si el modo aleatorio está activado,
             * inicia con una canción aleatoria del álbum.
             */
            if (modoAleatorio) {
                reproducirCancionAleatoria();
            } else {
                /*
                 * Si el modo aleatorio está apagado,
                 * inicia desde la primera canción del álbum.
                 */
                indiceCancionActual = 0;
                listCanciones.getSelectionModel().select(indiceCancionActual);
                listCanciones.scrollTo(indiceCancionActual);
                reproducirCancion(albumSeleccionado.getCanciones()[indiceCancionActual]);
            }

            /*
             * Cambia el icono del botón inferior a pausa.
             */
            mostrarIconoPausa();
            return;
        }

        /*
         * Si ya existe una canción cargada,
         * el botón funciona como pausa/reanudar.
         */
        MediaPlayer.Status estado = mediaPlayer.getStatus();

        if (estado == MediaPlayer.Status.PLAYING) {
            mediaPlayer.pause();
            mostrarIconoPlay();
        } else {
            mediaPlayer.play();
            mostrarIconoPausa();
        }
    }

    @FXML
    /**
     * Reproduce la canción anterior.
     */
    protected void reproducirAnterior() {
        if (albumSeleccionado == null || albumSeleccionado.getCanciones() == null || albumSeleccionado.getCanciones().length == 0) {
            return;
        }

        // Umbral de tiempo (en segundos) para decidir si reiniciar o ir a la anterior
        final double UMBRAL_SEGUNDOS = 3.0;

        // Obtener el tiempo actual de reproducción
        double tiempoActual = 0;
        if (mediaPlayer != null) {
            tiempoActual = mediaPlayer.getCurrentTime().toSeconds();
        }

        // Si el tiempo actual supera el umbral, reiniciar la canción actual
        if (tiempoActual > UMBRAL_SEGUNDOS) {
            mediaPlayer.seek(javafx.util.Duration.ZERO);
            return;
        }

        // Si es la primera canción, solo reiniciar desde el inicio
        if (indiceCancionActual <= 0) {
            mediaPlayer.seek(javafx.util.Duration.ZERO);
            return;
        }

        // Si está al inicio y no es la primera, ir a la canción anterior
        indiceCancionActual--;
        listCanciones.getSelectionModel().select(indiceCancionActual);
        reproducirCancion(albumSeleccionado.getCanciones()[indiceCancionActual]);
    }

    @FXML
    /**
     * Reproduce la siguiente canción.
     *
     * Si el modo aleatorio está activado, reproduce una canción al azar. Si
     * está desactivado, reproduce la siguiente canción en orden.
     */
    private void reproducirSiguiente() {

        if (albumSeleccionado == null || albumSeleccionado.getCanciones() == null || albumSeleccionado.getCanciones().length == 0) {
            return;
        }

        /*
         * Si el modo aleatorio está activado, se elige una canción al azar.
         */
        if (modoAleatorio) {
            reproducirCancionAleatoria();
            return;
        }

        /*
         * Si no está activado, se reproduce la siguiente canción normal.
         */
        if (indiceCancionActual >= albumSeleccionado.getCanciones().length - 1) {
            indiceCancionActual = 0;
        } else {
            indiceCancionActual++;
        }

        listCanciones.getSelectionModel().select(indiceCancionActual);
        reproducirCancion(albumSeleccionado.getCanciones()[indiceCancionActual]);
    }

    /**
     * Reproduce una canción aleatoria del álbum actual.
     *
     * Intenta evitar repetir la misma canción que ya está sonando, siempre que
     * el álbum tenga más de una canción.
     */
    private void reproducirCancionAleatoria() {

        if (albumSeleccionado == null || albumSeleccionado.getCanciones() == null || albumSeleccionado.getCanciones().length == 0) {
            return;
        }

        int totalCanciones = albumSeleccionado.getCanciones().length;
        int nuevoIndice;

        /*
         * Si solo hay una canción, reproduce esa misma.
         */
        if (totalCanciones == 1) {
            nuevoIndice = 0;
        } else {

            /*
             * Genera un índice aleatorio distinto al actual.
             */
            do {
                nuevoIndice = random.nextInt(totalCanciones);
            } while (nuevoIndice == indiceCancionActual);
        }

        indiceCancionActual = nuevoIndice;

        listCanciones.getSelectionModel().select(indiceCancionActual);
        listCanciones.scrollTo(indiceCancionActual);

        reproducirCancion(albumSeleccionado.getCanciones()[indiceCancionActual]);
    }

    /**
     * Detiene la canción actual y libera recursos.
     */
    private void detenerCancionActual() {

        if (mediaPlayer != null) {
            mediaPlayer.stop();
            mediaPlayer.dispose();
            mediaPlayer = null;
        }
    }

    /**
     * Método público para detener la reproducción desde otro controlador.
     */
    public void detenerReproduccion() {
        detenerCancionActual();
    }

    @FXML
    /**
     * Cierra la ventana actual.
     */
    protected void cerrarVentana() {

        detenerReproduccion();

        Stage stage = (Stage) btnVolver.getScene().getWindow();
        stage.close();
    }

    /**
     * Da formato de minutos y segundos a una duración.
     *
     * @param duration duración recibida
     * @return texto en formato m:ss
     */
    private String formatearTiempo(Duration duration) {

        if (duration == null || duration.isUnknown()) {
            return "0:00";
        }

        int minutos = (int) duration.toMinutes();
        int segundos = (int) duration.toSeconds() % 60;

        return String.format("%d:%02d", minutos, segundos);
    }

    /**
     * Muestra el icono de reproducir dentro del botón principal.
     *
     * Se usa un Polygon para dibujar el triángulo de play. Esto evita problemas
     * con símbolos de texto.
     */
    private StackPane crearIconoPlay() {
        //Se crea el diseño
        Polygon triangulo = new Polygon();
        triangulo.getPoints().addAll(0.0, 0.0, 0.0, 20.0, 16.0, 10.0);
        triangulo.setStyle("-fx-fill: #2a0d4d;");

        StackPane contenedor = new StackPane(triangulo);
        contenedor.setPrefSize(24, 24);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setMouseTransparent(true);
        return contenedor;
    }

    private void mostrarIconoPlay() {

        /*
         * Se limpia cualquier texto o gráfico anterior del botón.
         */
        btnPlay.setText("");
        btnPlay.setGraphic(null);

        btnPlayAlbum.setText("");
        btnPlayAlbum.setGraphic(null);

        /*
         * El botón solo mostrará el gráfico, no texto.
         */
        btnPlay.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        btnPlay.setGraphic(crearIconoPlay());

        btnPlayAlbum.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        btnPlayAlbum.setGraphic(crearIconoPlay());
    }

    /**
     * Muestra el icono de pausa dentro del botón principal.
     *
     * Se dibujan dos rectángulos para que las barras estén juntas, centradas y
     * sin separación rara.
     */
    private StackPane crearIconoPausa() {
        /*
        * Barras de pausa.
         */
        Rectangle barra1 = new Rectangle(5, 19);
        Rectangle barra2 = new Rectangle(5, 19);

        barra1.setStyle("-fx-fill: #2a0d4d;");
        barra2.setStyle("-fx-fill: #2a0d4d;");

        /*
         * HBox para juntar las dos barras.
         * El número 5 controla la separación entre ellas.
         */
        HBox barras = new HBox(5);
        barras.getChildren().addAll(barra1, barra2);
        barras.setAlignment(Pos.CENTER);
        barras.setPrefSize(24, 24);
        barras.setMouseTransparent(true);

        /*
         * Se centra el HBox dentro de un StackPane.
         */
        StackPane contenedor = new StackPane(barras);
        contenedor.setPrefSize(24, 24);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setMouseTransparent(true);

        return (contenedor);
    }

    private void mostrarIconoPausa() {

        /*
         * Se limpia cualquier texto o gráfico anterior del botón.
         */
        btnPlay.setText("");
        btnPlay.setGraphic(null);

        btnPlayAlbum.setText("");
        btnPlayAlbum.setGraphic(null);

        /*
         * El botón solo mostrará el gráfico, no texto.
         */
        btnPlay.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        btnPlay.setGraphic(crearIconoPausa());

        btnPlayAlbum.setContentDisplay(ContentDisplay.GRAPHIC_ONLY);
        btnPlayAlbum.setGraphic(crearIconoPausa());
    }

    /**
     * Configura la forma en que se muestran las canciones dentro del ListView.
     *
     * En lugar de mostrar solamente el título y la duración como texto simple,
     * se crea una fila personalizada con: - Número de canción. - Título. -
     * Duración.
     *
     * Esto permite que la lista se vea más parecida a Spotify.
     */
    private void configurarListaCanciones() {

        listCanciones.setCellFactory(lista -> new ListCell<Cancion>() {

            @Override
            protected void updateItem(Cancion cancion, boolean empty) {
                super.updateItem(cancion, empty);

                /*
                 * Si la celda está vacía, no se muestra nada.
                 */
                if (empty || cancion == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }

                /*
                 * Número de canción.
                 * getIndex() empieza desde 0, por eso se suma 1.
                 */
                Label lblNumero = new Label(String.valueOf(getIndex() + 1));
                lblNumero.getStyleClass().add("celda-numero");
                lblNumero.setPrefWidth(35);

                /*
                 * Título de la canción.
                 */
                Label lblTitulo = new Label(cancion.getTitulo());
                lblTitulo.getStyleClass().add("celda-titulo");

                /*
                 * Espacio flexible para empujar la duración hacia la derecha.
                 */
                Region espacio = new Region();
                HBox.setHgrow(espacio, Priority.ALWAYS);

                /*
                 * Duración de la canción.
                 */
                Label lblDuracion = new Label(cancion.getDuracion());
                lblDuracion.getStyleClass().add("celda-duracion");
                lblDuracion.setPrefWidth(70);

                /*
                 * Contenedor horizontal de la fila.
                 */
                HBox fila = new HBox();
                fila.getChildren().addAll(lblNumero, lblTitulo, espacio, lblDuracion);
                fila.getStyleClass().add("fila-cancion");

                /*
                 * Se coloca la fila personalizada dentro de la celda.
                 */
                setText(null);
                setGraphic(fila);
            }
        });
    }

    @FXML
    /**
     * Activa o desactiva el modo de reproducción aleatoria.
     *
     * Cuando está activado, el botón siguiente y el final de una canción
     * reproducen una canción aleatoria del álbum.
     */
    protected void activarDesactivarAleatorio() {

        /*
        * Cambia el valor del modo aleatorio.
        * Si estaba false pasa a true, y si estaba true pasa a false.
         */
        modoAleatorio = !modoAleatorio;

        /*
        * Cambia visualmente el botón según el estado.
         */
        if (modoAleatorio) {
            btnAleatorio.getStyleClass().remove("boton-shuffle");
            btnAleatorio.getStyleClass().add("boton-shuffle-activo");
        } else {
            btnAleatorio.getStyleClass().remove("boton-shuffle-activo");
            btnAleatorio.getStyleClass().add("boton-shuffle");
        }
    }

    /**
     * Actualiza el color del slider de progreso.
     *
     * La parte recorrida se muestra en blanco y la parte faltante en gris.
     */
    private void actualizarColorSliderProgreso() {

        /*
         * Si el slider todavía no está listo, se evita el error.
         */
        if (sliderProgreso == null || sliderProgreso.lookup(".track") == null) {
            return;
        }

        double valorActual = sliderProgreso.getValue();
        double valorMaximo = sliderProgreso.getMax();

        /*
         * Si el valor máximo es inválido, no se actualiza.
         */
        if (valorMaximo <= 0) {
            return;
        }

        /*
         * Calcula el porcentaje recorrido.
         */
        double porcentaje = (valorActual / valorMaximo) * 100;

        /*
         * Limita el porcentaje entre 0 y 100 para evitar errores visuales.
         */
        if (porcentaje < 0) {
            porcentaje = 0;
        }

        if (porcentaje > 100) {
            porcentaje = 100;
        }

        /*
         * Aplica un degradado dinámico al track del slider.
         */
        sliderProgreso.lookup(".track").setStyle(
                "-fx-background-color: linear-gradient(to right, "
                + "#ffffff 0%, "
                + "#ffffff " + porcentaje + "%, "
                + "rgba(255,255,255,0.25) " + porcentaje + "%, "
                + "rgba(255,255,255,0.25) 100%);"
                + "-fx-background-radius: 1px;"
                + "-fx-pref-height: 3px;"
        );
    }

    /**
     * Actualiza el color del slider de volumen.
     *
     * La parte recorrida del volumen se muestra en blanco y la parte restante
     * se muestra en gris.
     */
    private void actualizarColorSliderVolumen() {

        /*
         * Si el slider todavía no está listo, se evita el error.
         */
        if (sliderVolumen == null || sliderVolumen.lookup(".track") == null) {
            return;
        }

        double valorActual = sliderVolumen.getValue();
        double valorMaximo = sliderVolumen.getMax();

        /*
         * Si el valor máximo es inválido, no se actualiza.
         */
        if (valorMaximo <= 0) {
            return;
        }

        /*
         * Calcula el porcentaje del volumen.
         */
        double porcentaje = (valorActual / valorMaximo) * 100;

        /*
         * Limita el porcentaje entre 0 y 100 para evitar errores visuales.
         */
        if (porcentaje < 0) {
            porcentaje = 0;
        }

        if (porcentaje > 100) {
            porcentaje = 100;
        }

        /*
         * Aplica un degradado dinámico al track del slider.
         */
        sliderVolumen.lookup(".track").setStyle(
                "-fx-background-color: linear-gradient(to right, "
                + "#ffffff 0%, "
                + "#ffffff " + porcentaje + "%, "
                + "rgba(255,255,255,0.25) " + porcentaje + "%, "
                + "rgba(255,255,255,0.25) 100%);"
                + "-fx-background-radius: 1px;"
                + "-fx-pref-height: 3px;"
        );
    }

    /**
     * Configura los controles del teclado para el reproductor.
     *
     * - La tecla ESPACIO pausa o reanuda la canción actual. - Las flechas
     * izquierda y derecha se bloquean para que no adelanten ni atrasen la
     * canción cuando el slider tenga el foco.
     */
    private void configurarTeclado() {

        /*
         * Se valida que el botón volver ya pertenezca a una escena.
         * Esto evita errores si el FXML todavía no terminó de cargar.
         */
        if (btnVolver == null || btnVolver.getScene() == null) {
            return;
        }

        /*
         * Se agrega un filtro de teclado a toda la escena.
         * Este filtro se ejecuta antes que los controles internos,
         * por eso puede bloquear las flechas aunque el slider tenga el foco.
         */
        btnVolver.getScene().addEventFilter(KeyEvent.KEY_PRESSED, event
                -> {

            /*
             * Si el usuario presiona ESPACIO, se pausa o reanuda la canción.
             */
            if (event.getCode() == KeyCode.SPACE) {

                /*
                 * Si ya hay una canción cargada, se pausa o reanuda.
                 */
                if (mediaPlayer != null) {
                    MediaPlayer.Status estado = mediaPlayer.getStatus();

                    if (estado == MediaPlayer.Status.PLAYING) {
                        mediaPlayer.pause();
                        mostrarIconoPlay();
                    } else {
                        mediaPlayer.play();
                        mostrarIconoPausa();
                    }
                }

                /*
                 * Se consume el evento para evitar que el espacio active
                 * botones u otros controles enfocados.
                 */
                event.consume();
            }

            /*
             * Se bloquean las flechas izquierda y derecha para evitar
             * que muevan el slider de progreso.
             */
            if (event.getCode() == KeyCode.LEFT || event.getCode() == KeyCode.RIGHT) {
                event.consume();
            }
        });
    }
    
    /**
     * Cambia el icono del volumen dependiendo del valor del slider.
     *
     * Si el volumen está en 0, muestra icono de silencio. Si el volumen es
     * mayor a 0, muestra icono de volumen.
     */
    private void actualizarIconoVolumen() {

        if (lblIconoVolumen == null || sliderVolumen == null) {
            return;
        }

        if (sliderVolumen.getValue() <= 0 || estaMuteado) {
            lblIconoVolumen.setText("🔇");
        } else {
            lblIconoVolumen.setText("🔊");
        }
    }
    
    /**
     * Mutea o desmutea el volumen al presionar el icono de volumen.
     *
     * Si el volumen está activo, guarda el valor actual y lo baja a 0. Si ya
     * está muteado, regresa al valor que tenía antes de mutear.
     */
    private void mutearDesmutearVolumen() {

        if (sliderVolumen == null) {
            return;
        }

        /*
         * Si no está muteado y el volumen es mayor que 0,
         * guarda el volumen actual y baja el slider a 0.
         */
        if (!estaMuteado && sliderVolumen.getValue() > 0) {

            volumenAntesDeMute = sliderVolumen.getValue();
            estaMuteado = true;

            sliderVolumen.setValue(0);

            if (mediaPlayer != null) {
                mediaPlayer.setVolume(0);
            }

            actualizarIconoVolumen();
            actualizarColorSliderVolumen();
            return;
        }

        /*
         * Si ya está muteado o el volumen está en 0,
         * regresa al volumen anterior guardado.
         */
        if (volumenAntesDeMute <= 0) {
            volumenAntesDeMute = 30;
        }

        estaMuteado = false;

        sliderVolumen.setValue(volumenAntesDeMute);

        if (mediaPlayer != null) {
            mediaPlayer.setVolume(volumenAntesDeMute / 100.0);
        }

        actualizarIconoVolumen();
        actualizarColorSliderVolumen();
    }
}
