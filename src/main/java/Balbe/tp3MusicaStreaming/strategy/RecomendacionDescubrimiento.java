package Balbe.tp3MusicaStreaming.strategy;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import Balbe.tp3MusicaStreaming.models.Cancion;

public class RecomendacionDescubrimiento implements EstrategiaRecomendacion {

    @Override
    public List<Cancion> recomendar(List<Cancion> catalogo, Cancion base) {
        return catalogo.stream()
                    .filter(s -> s.getReproducciones().get() < 1000)
                    .filter(s -> s.getFechalanzamiento().isAfter(LocalDate.now().minusYears(2)))
                    .filter(s -> s.getGenero() != base.getGenero())
                    .collect(Collectors.toList());
    }



}
