package Balbe.tp3MusicaStreaming.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Artista {

    public Artista(String string) {
        this.nombreArtista = string;
    }
    private String id;
    private String nombreArtista;

}
