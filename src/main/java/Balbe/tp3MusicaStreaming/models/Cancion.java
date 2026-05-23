package Balbe.tp3MusicaStreaming.models;

import java.time.LocalDate;
import java.util.concurrent.atomic.AtomicInteger;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cancion {

    public Cancion(String id, String titulo, Album album, GENERO genero, int duracionSegundos, LocalDate fechalanzamiento) {
        this.id = id;
        this.titulo = titulo;
        this.album = album;
        this.genero = genero;
        this.duracionSegundos = duracionSegundos;
        this.fechalanzamiento = fechalanzamiento;
    }

        private String id;
        private String titulo;

        @JsonIgnore
        private Album album;
        private GENERO genero;
        private int duracionSegundos;
        private AtomicInteger reproducciones = new AtomicInteger(0);
        private double rating;
        private LocalDate fechalanzamiento;
}