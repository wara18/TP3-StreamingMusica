package Balbe.tp3MusicaStreaming.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Balbe.tp3MusicaStreaming.models.*;
import Balbe.tp3MusicaStreaming.service.StreamingService;

@RestController
public class CancionController {

    @Autowired
    private StreamingService service;

    @GetMapping("/api/canciones")
    public ResponseEntity<List<Cancion>> listarCanciones(){
        return ResponseEntity.ok(service.listarCanciones());
    }

    @GetMapping("/api/canciones/{id}")
    public ResponseEntity<Cancion> buscarPorID(@PathVariable String id){
        Cancion cancion = service.buscarPorID(id);

        if(cancion != null){
            return ResponseEntity.ok(cancion);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }


    @GetMapping("/api/canciones/buscar")
    public ResponseEntity<List<Cancion>> busquedaFiltrada(@RequestParam String titulo, @RequestParam String artista){
        List<Cancion> lista = service.busquedaFiltrada(titulo, artista);
        if(!lista.isEmpty()){
            return ResponseEntity.ok(lista);
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/api/canciones/{id}/reproducir")
    public ResponseEntity<Void> aumentarReproduccion(@PathVariable String id){
        if(service.reproducir(id)){
            return ResponseEntity.ok().build();
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }

}
