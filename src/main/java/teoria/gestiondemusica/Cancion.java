package teoria.gestiondemusica;

/**
 * Clase que representa una canción dentro de un álbum musical.
 *
 * Esta clase forma parte del modelo del sistema y se encarga de almacenar la
 * información básica de cada canción: - Título. - Duración. - Ruta del archivo
 * de audio.
 *
 * Cada objeto Cancion pertenece a un arreglo de canciones dentro de la clase
 * Album.
 */
public class Cancion {

    /*
     * Título o nombre de la canción.
     */
    private String titulo;

    /*
     * Duración de la canción.
     *
     * Ejemplo:
     * 3:45
     */
    private String duracion;

    /*
     * Ruta del archivo de audio dentro de la carpeta resources.
     *
     * Ejemplo:
     * /audio/different_world/faded.mp3
     */
    private String archivoAudio;

    /**
     * Constructor de la clase Cancion.
     *
     * Sirve para crear una canción con su título, duración y archivo de audio
     * correspondiente.
     *
     * @param titulo título de la canción
     * @param duracion duración de la canción
     * @param archivoAudio ruta del archivo de audio
     */
    public Cancion(String titulo, String duracion, String archivoAudio) {
        this.titulo = titulo;
        this.duracion = duracion;
        this.archivoAudio = archivoAudio;
    }

    /**
     * Obtiene el título de la canción.
     *
     * @return título de la canción
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Obtiene la duración de la canción.
     *
     * @return duración de la canción
     */
    public String getDuracion() {
        return duracion;
    }

    /**
     * Obtiene la ruta del archivo de audio.
     *
     * @return ruta del archivo de audio
     */
    public String getArchivoAudio() {
        return archivoAudio;
    }

    /**
     * Modifica el título de la canción.
     *
     * @param titulo nuevo título
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Modifica la duración de la canción.
     *
     * @param duracion nueva duración
     */
    public void setDuracion(String duracion) {
        this.duracion = duracion;
    }

    /**
     * Modifica la ruta del archivo de audio.
     *
     * @param archivoAudio nueva ruta del archivo de audio
     */
    public void setArchivoAudio(String archivoAudio) {
        this.archivoAudio = archivoAudio;
    }

    /**
     * Método toString.
     *
     * Este método define cómo se mostrará una canción dentro del ListView.
     *
     * Si no se sobrescribe este método, el ListView podría mostrar algo como:
     * Cancion@4f23a2
     *
     * Con este método se muestra: Nombre de la canción duración
     *
     * @return texto que se mostrará en el ListView
     */
    @Override
    public String toString() {

        /*
         * Se valida el título para evitar mostrar null.
         */
        String tituloMostrar;

        if (titulo == null || titulo.isEmpty()) {
            tituloMostrar = "Sin título";
        } else {
            tituloMostrar = titulo;
        }

        /*
         * Se valida la duración para evitar mostrar null.
         */
        String duracionMostrar;

        if (duracion == null || duracion.isEmpty()) {
            duracionMostrar = "0:00";
        } else {
            duracionMostrar = duracion;
        }

        /*
         * Se regresa el texto que aparecerá en el ListView.
         */
        return tituloMostrar + "     " + duracionMostrar;
    }
}
