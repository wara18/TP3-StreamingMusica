package Balbe.tp3MusicaStreaming.models;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Album {

    public Album(String nombreAlbum, Artista artista, Productora prod) {
        this.nombreAlbum = nombreAlbum;
        this.artista = artista;
        this.productora = prod;
    }

    private String id;
    private String nombreAlbum;

    @JsonIgnore
    private Artista artista;

    @JsonIgnore
    private Productora productora;
    List<Cancion> canciones = new ArrayList<>(); // Un album puede tener varias canciones asociadas

}
