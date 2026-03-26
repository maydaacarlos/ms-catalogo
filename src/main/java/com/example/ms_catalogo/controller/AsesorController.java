package com.example.ms_catalogo.controller;

import com.example.ms_catalogo.entity.Asesor;
import com.example.ms_catalogo.service.AsesorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Asesor")
public class AsesorController {

    @Autowired
    private AsesorService AsesorService;

    @GetMapping
    public ResponseEntity<List<Asesor>> listar() {
        return ResponseEntity.ok(AsesorService.listar());
    }

    @PostMapping
    public ResponseEntity<Asesor> guardar(@RequestBody Asesor Asesor) {
        return ResponseEntity.ok(AsesorService.guardar(Asesor));
    }

    @PutMapping
    public ResponseEntity<Asesor> actualizar(@RequestBody Asesor Asesor) {
        return ResponseEntity.ok(AsesorService.actualizar(Asesor));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asesor> listarPorId(@PathVariable(required = true) Integer id) {
        return ResponseEntity.ok(AsesorService.listarPorId(id).get());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<List<Asesor>> eliminarPorId(@PathVariable(required = true) Integer id) {
        AsesorService.eliminarPorId(id);
        return ResponseEntity.ok(AsesorService.listar());
    }
}
