package Balbe.tp3MusicaStreaming.models;

import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Productora {

    public Productora(String string) {
        this.nombreProductora = string;
    }
    private String id;
    private String nombreProductora;
    List<Artista> artistas = new ArrayList<>();
    List<Album> albumes = new ArrayList<>();
}
