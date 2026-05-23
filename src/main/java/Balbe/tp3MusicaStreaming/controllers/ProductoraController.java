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
public class ProductoraController {

    @Autowired
    private StreamingService service;

    @GetMapping("/api/productoras")
    public ResponseEntity<List<Productora>> listarTodas() {
        return ResponseEntity.ok(service.listarProductoras());
    }

    @GetMapping("/api/productoras/{id}")
    public ResponseEntity<Productora> buscarPorId(@PathVariable String id) {
        Productora productora = service.buscarProductoraPorId(id);
        if (productora != null) return ResponseEntity.ok(productora);
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/api/productoras/buscar")
    public ResponseEntity<List<Productora>> buscarPorNombre(@RequestParam String nombre) {
        List<Productora> productoras = service.buscarProductoraPorNombre(nombre);
        if (!productoras.isEmpty()) return ResponseEntity.ok(productoras);
        return ResponseEntity.notFound().build();
    }
}
