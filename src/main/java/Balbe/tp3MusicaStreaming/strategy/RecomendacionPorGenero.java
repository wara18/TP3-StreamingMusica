package Balbe.tp3MusicaStreaming.strategy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import Balbe.tp3MusicaStreaming.models.Cancion;

public class RecomendacionPorGenero implements EstrategiaRecomendacion{

    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        return catalogo.stream()
                .filter(s -> s.getGenero() == base.getGenero())
                .sorted(Comparator.comparing(Cancion::getRating).reversed())
                .collect(Collectors.toList());
    }

}
