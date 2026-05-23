package Balbe.tp3MusicaStreaming.strategy;

import java.util.List;

import Balbe.tp3MusicaStreaming.models.Cancion;

public interface EstrategiaRecomendacion {
    List<Cancion> recomendar(List<Cancion> catalogo, Cancion base);
}
