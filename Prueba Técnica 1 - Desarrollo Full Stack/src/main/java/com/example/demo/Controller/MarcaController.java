package com.example.demo.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Coche;
import com.example.demo.Entity.Marca;
import com.example.demo.Services.MarcaService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.DTOs.MarcaDto;
import com.example.demo.DTOs.MarcaResponseDto;
import org.springframework.web.bind.annotation.PutMapping;



//Controlador sin @RequiredArgsConstructor
@RestController
@RequestMapping("/marcas")
public class MarcaController {
    
    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService){
        this.marcaService= marcaService;
    }

    @GetMapping
    public ResponseEntity<List<MarcaResponseDto>> getAll() {
        return ResponseEntity.ok(marcaService.getAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<MarcaResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(marcaService.getById(id));
    }

    /*Normalmente el DTO se procesa en el Service, no en el Controller.
    El Controller debe ser lo más “tonto” posible y dejar la lógica al Service. */
    @PostMapping
    public ResponseEntity<MarcaResponseDto> create(@RequestBody MarcaDto dto) {
        MarcaResponseDto created = marcaService.create(dto);
        return ResponseEntity.status(201).body(created);
    }
    
    @PutMapping("/{id}")    
    public ResponseEntity<MarcaResponseDto> update(@PathVariable Long id, @RequestBody MarcaDto dto) {
        MarcaResponseDto updated = marcaService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public void delete (@PathVariable Long id){
        marcaService.delete(id);
    }
}
