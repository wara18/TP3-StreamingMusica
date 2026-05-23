package Balbe.tp3MusicaStreaming.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

import Balbe.tp3MusicaStreaming.models.*;

@Service
public class StreamingService {

    List<Productora> productoras = new ArrayList<>(); // Arreglo de productoras xddesh lol

    public List<String> filtrar(GENERO gen, Artista artista, int anioDesde, int anioHasta, double rating){ // Metodo que devuelve los titulos de las canciones que cumplen los requisitos
        return productoras.stream()
                .flatMap(p -> p.getAlbumes().stream())
                .filter(p -> Objects.equals(artista.getNombreArtista(), p.getArtista().getNombreArtista()))
                .flatMap(a -> a.getCanciones().stream())
                .filter(c -> c.getGenero() == gen)
                .filter(c -> c.getRating() > rating)
                .filter(c -> anioDesde <= c.getFechalanzamiento().getYear() && c.getFechalanzamiento().getYear() <= anioHasta)
                .map(Cancion::getTitulo)
                .collect(Collectors.toList());                
    }

    
    public List<Cancion> topReproducciones(){  // Metodo que devuelve las 10 canciones mas escuchadas
        return productoras.stream()
                    .flatMap(p -> p.getAlbumes().stream())
                    .flatMap(a -> a.getCanciones().stream())
                    .sorted(Comparator.comparingInt(a -> ((Cancion) a).getReproducciones().get()).reversed())
                    .limit(10)
                    .collect(Collectors.toList());
    }


    public Map<GENERO, Double> promedioPorGenero(){ // Promedio de reproducciones por genero
        return productoras.stream()
                    .flatMap(p -> p.getAlbumes().stream())
                    .flatMap(a -> a.getCanciones().stream())
                    .collect(Collectors.groupingBy(
                        Cancion::getGenero,
                    Collectors.averagingInt(c -> c.getDuracionSegundos())
                ));
    }

    public Artista artistaMasPopular(){ // Saber artista mas popular del momento
        return productoras.stream()
                    .flatMap(p -> p.getAlbumes().stream())
                    .flatMap(a -> a.getCanciones().stream())
                    .collect(Collectors.maxBy(Comparator.comparingInt(c -> c.getReproducciones().get())))
                    .map(c -> c.getAlbum().getArtista())
                    .orElse(null);

    }

    public Map<Integer, Long> distribucionPorDecadas(){
        return productoras.stream()
                    .flatMap(p -> p.getAlbumes().stream())
                    .flatMap(a -> a.getCanciones().stream())
                    .collect(Collectors.groupingBy(
                        c -> c.getFechalanzamiento().getYear() / 10 * 10,
                    Collectors.counting()));
    }

    private List<Cancion> playlistRecursiva(List<Cancion> canciones, int tiempoRestante, List<Cancion> elegidas) {
    
    if (tiempoRestante == 0) {
        return elegidas;
    }
    
    if (canciones.isEmpty() || tiempoRestante < 0) {
        return new ArrayList<>();
    }
    
    Cancion primera = canciones.get(0);
    List<Cancion> resto = canciones.subList(1, canciones.size());
    
    // Incluyo la primera canción
    List<Cancion> conPrimera = new ArrayList<>(elegidas);
    conPrimera.add(primera);
    List<Cancion> resultado = playlistRecursiva(resto, tiempoRestante - primera.getDuracionSegundos(), conPrimera);
    
    if (!resultado.isEmpty()) return resultado;
    
    // No incluyo la primera canción
    return playlistRecursiva(resto, tiempoRestante, elegidas);
    }

    public List<Cancion> generarPlaylist(int minutos) {
    List<Cancion> canciones = productoras.stream()
        .flatMap(p -> p.getAlbumes().stream())
        .flatMap(a -> a.getCanciones().stream())
        .collect(Collectors.toList());
    
    return playlistRecursiva(canciones, minutos * 60, new ArrayList<>());
    }

    public Cancion busquedaBinaria(List<Cancion> canciones, String titulo) {
    
    int izquierda = 0;
    int derecha = canciones.size() - 1;
    
    while (izquierda <= derecha) {
        int medio = (izquierda + derecha) / 2;
        Cancion cancionMedio = canciones.get(medio);
        
        int comparacion = cancionMedio.getTitulo().compareTo(titulo);
        
        if (comparacion == 0) {
            return cancionMedio;  // encontrada
        } else if (comparacion > 0) {
            derecha = medio - 1;  // buscar izquierda
        } else {
            izquierda = medio + 1; // buscar derecha
        }
    }
    
    return null; // no encontrada
}

    public List<Cancion> ordenamientoPersonalizado(List<Cancion> canciones) {
    return canciones.stream()
        .sorted(Comparator.comparing((Cancion c) -> c.getAlbum().getArtista().getNombreArtista())
            .thenComparing(c -> c.getFechalanzamiento())
            .reversed())
        .collect(Collectors.toList());
}

    public List<Cancion> busquedaLineal(GENERO genero, int anio, double rating) {
    return productoras.stream()
        .flatMap(p -> p.getAlbumes().stream())
        .flatMap(a -> a.getCanciones().stream())
        .filter(c -> c.getGenero() == genero)
        .filter(c -> c.getFechalanzamiento().getYear() > anio)
        .filter(c -> c.getRating() > rating)
        .collect(Collectors.toList());
}

    public List<Cancion> listarCanciones() {
        return productoras.stream()
                    .flatMap(p -> p.getAlbumes().stream())
                    .flatMap(a -> a.getCanciones().stream())
                    .collect(Collectors.toList());
    }


    public Cancion buscarPorID(String id) {
        return productoras.stream()
                    .flatMap(p -> p.getAlbumes().stream())
                    .flatMap(a -> a.getCanciones().stream())
                    .filter(s -> s.getId().equals(id))
                    .findFirst()
                    .orElse(null);

    }


    public List<Cancion> busquedaFiltrada(String titulo, String artista) {
        return productoras.stream()
                    .flatMap(p -> p.getAlbumes().stream())
                    .flatMap(a -> a.getCanciones().stream())
                    .filter(s -> s.getTitulo().equals(titulo))
                    .filter(s -> s.getAlbum().getArtista().getNombreArtista().equals(artista))
                    .collect(Collectors.toList());
    }


    public boolean reproducir(String id) {
    Cancion cancion = buscarPorID(id);
    if(cancion != null){
        cancion.getReproducciones().incrementAndGet();
        return true;
    }
    return false;
    }   
    
    // artistas

    public List<Artista> listarArtistas() {
    return productoras.stream()
        .flatMap(p -> p.getArtistas().stream())
        .collect(Collectors.toList());
    }

public Artista buscarArtistaPorId(String id) {
    return productoras.stream()
        .flatMap(p -> p.getArtistas().stream())
        .filter(a -> a.getId().equals(id))
        .findFirst()
        .orElse(null);
    }

public List<Artista> buscarArtistaPorNombre(String nombre) {
    return productoras.stream()
        .flatMap(p -> p.getArtistas().stream())
        .filter(a -> a.getNombreArtista().equals(nombre))
        .collect(Collectors.toList());
    }

    // albun

    public List<Album> listarAlbumes() {
        return productoras.stream()
            .flatMap(p -> p.getAlbumes().stream())
            .collect(Collectors.toList());
    }

    public Album buscarAlbumPorId(String id) {
        return productoras.stream()
            .flatMap(p -> p.getAlbumes().stream())
            .filter(a -> a.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<Album> buscarAlbumPorNombre(String nombre) {
        return productoras.stream()
            .flatMap(p -> p.getAlbumes().stream())
            .filter(a -> a.getNombreAlbum().equals(nombre))
            .collect(Collectors.toList());
    }

    public List<Album> buscarAlbumPorArtista(String idArtista) {
        return productoras.stream()
            .flatMap(p -> p.getAlbumes().stream())
            .filter(a -> a.getArtista().getId().equals(idArtista))
            .collect(Collectors.toList());
    }

    // productora

    public List<Productora> listarProductoras() {
        return new ArrayList<>(productoras);
    }

    public Productora buscarProductoraPorId(String id) {
        return productoras.stream()
            .filter(p -> p.getId().equals(id))
            .findFirst()
            .orElse(null);
    }

    public List<Productora> buscarProductoraPorNombre(String nombre) {
        return productoras.stream()
            .filter(p -> p.getNombreProductora().equals(nombre))
            .collect(Collectors.toList());
    }


    public List<Productora> getProductoras() {
        return productoras;
    }

}
