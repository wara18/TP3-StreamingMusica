package Balbe.tp3MusicaStreaming.controllers;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Balbe.tp3MusicaStreaming.models.*;
import Balbe.tp3MusicaStreaming.service.StreamingService;

@RestController
public class AlbumController {

    @Autowired
    private StreamingService service;

    @GetMapping("/api/albumes")
    public ResponseEntity<List<Album>> listarTodos() {
        return ResponseEntity.ok(service.listarAlbumes());
    }

    @GetMapping("/api/albumes/{id}")
    public ResponseEntity<Album> buscarPorId(@PathVariable String id) {
        Album album = service.buscarAlbumPorId(id);
        if (album != null) return ResponseEntity.ok(album);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/api/albumes/buscar")
    public ResponseEntity<List<Album>> buscarPorNombre(@RequestParam String nombre) {
        List<Album> albumes = service.buscarAlbumPorNombre(nombre);
        if (!albumes.isEmpty()) return ResponseEntity.ok(albumes);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/api/albumes/artista/{idArtista}")
    public ResponseEntity<List<Album>> buscarPorArtista(@PathVariable String idArtista) {
        List<Album> albumes = service.buscarAlbumPorArtista(idArtista);
        if (!albumes.isEmpty()) return ResponseEntity.ok(albumes);
        return ResponseEntity.notFound().build();
    }
}