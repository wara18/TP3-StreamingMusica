package Balbe.tp3MusicaStreaming.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Balbe.tp3MusicaStreaming.models.Artista;
import Balbe.tp3MusicaStreaming.service.StreamingService;

@RestController
public class ArtistaController {

     @Autowired
    private StreamingService service;

    @GetMapping("/api/artistas")
    public ResponseEntity<List<Artista>> listarTodos(){
        return ResponseEntity.ok(service.listarArtistas());
    }

    @GetMapping("/api/artistas/{id}")
    public ResponseEntity<Artista> buscarPorId(@PathVariable String id){
        Artista artista = service.buscarArtistaPorId(id);
        if(artista != null){
            return ResponseEntity.ok(artista);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/api/artistas/buscar")
    public ResponseEntity<List<Artista>> buscarPorNombre(@RequestParam String nombre){
        List<Artista> artistas = service.buscarArtistaPorNombre(nombre);
        if(!artistas.isEmpty()){
            return ResponseEntity.ok(artistas);
        }
        return ResponseEntity.notFound().build();
    }
}

