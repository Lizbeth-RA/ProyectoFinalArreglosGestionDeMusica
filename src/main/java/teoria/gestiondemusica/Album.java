package teoria.gestiondemusica;

/**
 * Clase que representa un álbum musical dentro de la aplicación.
 *
 * Esta clase forma parte del modelo del sistema y se encarga de almacenar la
 * información principal de un álbum, como su portada, nombre, artista, año,
 * género y canciones.
 *
 * Cada álbum contiene un arreglo de objetos Cancion, ya que el proyecto se está
 * trabajando con arreglos y no con ArrayList.
 */
public class Album {

    /*
     * Ruta de la imagen de portada del álbum.
     *
     * Ejemplo:
     * /img/album1.jpg
     */
    private String portada;

    /*
     * Nombre del álbum.
     */
    private String nombreAlbum;

    /*
     * Nombre del artista o grupo musical.
     */
    private String artista;

    /*
     * Año de lanzamiento del álbum.
     */
    private int anio;

    /*
     * Arreglo que contiene las canciones pertenecientes al álbum.
     *
     * Se usa un arreglo porque el proyecto debe manejar la información
     * sin utilizar ArrayList.
     */
    private Cancion[] canciones;

    /**
     * Constructor de la clase Album.
     *
     * Sirve para crear un álbum con todos sus datos principales.
     *
     * @param portada ruta de la imagen de portada
     * @param nombreAlbum nombre del álbum
     * @param artista nombre del artista
     * @param anio año de lanzamiento
     * @param canciones arreglo de canciones del álbum
     */
    public Album(String portada, String nombreAlbum, String artista, int anio, Cancion[] canciones) {
        this.portada = portada;
        this.nombreAlbum = nombreAlbum;
        this.artista = artista;
        this.anio = anio;
        this.canciones = canciones;
    }

    /**
     * Obtiene la ruta de la portada del álbum.
     *
     * @return ruta de la portada
     */
    public String getPortada() {
        return portada;
    }

    /**
     * Obtiene el nombre del álbum.
     *
     * @return nombre del álbum
     */
    public String getNombreAlbum() {
        return nombreAlbum;
    }

    /**
     * Obtiene el nombre del artista.
     *
     * @return artista del álbum
     */
    public String getArtista() {
        return artista;
    }

    /**
     * Obtiene el año de lanzamiento.
     *
     * @return año del álbum
     */
    public int getAnio() {
        return anio;
    }

    /**
     * Obtiene el arreglo de canciones del álbum.
     *
     * @return arreglo de canciones
     */
    public Cancion[] getCanciones() {
        return canciones;
    }

    /**
     * Obtiene el número de canciones del álbum.
     *
     * Este método valida primero si el arreglo de canciones existe. Si
     * canciones es null, regresa 0 para evitar errores en ejecución.
     *
     * @return número de canciones del álbum
     */
    public int getNumCanciones() {

        if (canciones == null) {
            return 0;
        }

        return canciones.length;
    }

    /**
     * Modifica la ruta de la portada.
     *
     * @param portada nueva ruta de portada
     */
    public void setPortada(String portada) {
        this.portada = portada;
    }

    /**
     * Modifica el nombre del álbum.
     *
     * @param nombreAlbum nuevo nombre del álbum
     */
    public void setNombreAlbum(String nombreAlbum) {
        this.nombreAlbum = nombreAlbum;
    }

    /**
     * Modifica el artista del álbum.
     *
     * @param artista nuevo artista
     */
    public void setArtista(String artista) {
        this.artista = artista;
    }

    /**
     * Modifica el año del álbum.
     *
     * @param anio nuevo año
     */
    public void setAnio(int anio) {
        this.anio = anio;
    }

    /**
     * Modifica el arreglo de canciones del álbum.
     *
     * @param canciones nuevo arreglo de canciones
     */
    public void setCanciones(Cancion[] canciones) {
        this.canciones = canciones;
    }
}
