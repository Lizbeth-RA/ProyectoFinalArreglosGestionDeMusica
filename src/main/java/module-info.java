module teoria.gestiondemusica 
{
    requires javafx.controls;  // Para botones, labels, sliders, ListView, etc.
    requires javafx.fxml;      // Para usar archivos FXML y controladores.
    requires javafx.media;     // Para usar Media y MediaPlayer.

    opens teoria.gestiondemusica to javafx.fxml;
    exports teoria.gestiondemusica;
}