package Balbe.tp3MusicaStreaming.strategy;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import Balbe.tp3MusicaStreaming.models.Cancion;

public class RecomendacionPorPopularidad implements EstrategiaRecomendacion {

    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        return catalogo.stream()
                    .sorted(Comparator.comparingInt(a -> ((Cancion) a).getReproducciones().get()).reversed())
                    .limit(5)
                    .collect(Collectors.toList());
    }

}
