package Balbe.tp3MusicaStreaming;

import java.time.LocalDate;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import Balbe.tp3MusicaStreaming.models.*;
import Balbe.tp3MusicaStreaming.service.StreamingService;

@SpringBootApplication
public class Tp3MusicaStreamingApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp3MusicaStreamingApplication.class, args);
    }

    @Bean
    CommandLineRunner cargarDatos(StreamingService service) {
        return args -> {

            // ─── ARTISTAS ─────────────────────────────────────────
            Artista artista1 = new Artista("Keke");
            Artista artista2 = new Artista("Keke & The Vibes");
            Artista artista3 = new Artista("DJ Keke");

            // ─── PRODUCTORA 1 ─────────────────────────────────────
            Productora prod1 = new Productora("Keke Records");
            prod1.getArtistas().add(artista1);
            prod1.getArtistas().add(artista2);

            Album album1 = new Album("Keke Forever", artista1, prod1);
            album1.getCanciones().add(new Cancion("1", "Keke Don't Stop", album1, GENERO.POP, 210, LocalDate.of(2019, 3, 15)));
            album1.getCanciones().add(new Cancion("2", "Keke in the Morning", album1, GENERO.POP, 195, LocalDate.of(2019, 5, 20)));
            album1.getCanciones().add(new Cancion("3", "Only Keke Knows", album1, GENERO.POP, 223, LocalDate.of(2019, 7, 11)));

            Album album2 = new Album("Keke Nights", artista2, prod1);
            album2.getCanciones().add(new Cancion("4", "Keke after Dark", album2, GENERO.ELECTRONICA, 312, LocalDate.of(2021, 1, 8)));
            album2.getCanciones().add(new Cancion("5", "Keke on the Floor", album2, GENERO.ELECTRONICA, 287, LocalDate.of(2021, 3, 22)));
            album2.getCanciones().add(new Cancion("6", "Keke Never Sleeps", album2, GENERO.ELECTRONICA, 340, LocalDate.of(2021, 6, 30)));

            prod1.getAlbumes().add(album1);
            prod1.getAlbumes().add(album2);

            // ─── PRODUCTORA 2 ─────────────────────────────────────
            Productora prod2 = new Productora("Keke Jazz House");
            prod2.getArtistas().add(artista3);

            Album album3 = new Album("Keke Blue", artista3, prod2);
            album3.getCanciones().add(new Cancion("7", "Keke So Cool", album3, GENERO.JAZZ, 480, LocalDate.of(2015, 9, 5)));
            album3.getCanciones().add(new Cancion("8", "Keke Freestyle", album3, GENERO.JAZZ, 520, LocalDate.of(2015, 9, 5)));
            album3.getCanciones().add(new Cancion("9", "Keke in Blue", album3, GENERO.JAZZ, 310, LocalDate.of(2015, 9, 5)));

            prod2.getAlbumes().add(album3);

            // ─── RATINGS Y REPRODUCCIONES ─────────────────────────
            album1.getCanciones().get(0).setRating(4.8); album1.getCanciones().get(0).getReproducciones().set(980000);
            album1.getCanciones().get(1).setRating(4.6); album1.getCanciones().get(1).getReproducciones().set(750000);
            album1.getCanciones().get(2).setRating(4.9); album1.getCanciones().get(2).getReproducciones().set(1200000);

            album2.getCanciones().get(0).setRating(4.7); album2.getCanciones().get(0).getReproducciones().set(3500000);
            album2.getCanciones().get(1).setRating(4.3); album2.getCanciones().get(1).getReproducciones().set(800000);
            album2.getCanciones().get(2).setRating(4.1); album2.getCanciones().get(2).getReproducciones().set(600000);

            album3.getCanciones().get(0).setRating(5.0); album3.getCanciones().get(0).getReproducciones().set(2100000);
            album3.getCanciones().get(1).setRating(4.5); album3.getCanciones().get(1).getReproducciones().set(900000);
            album3.getCanciones().get(2).setRating(4.7); album3.getCanciones().get(2).getReproducciones().set(1050000);

            // ─── CARGAR EN EL SERVICE ─────────────────────────────
            service.getProductoras().add(prod1);
            service.getProductoras().add(prod2);

            System.out.println("Datos cargados: " + service.listarCanciones().size() + " canciones.");
        };
    }
}