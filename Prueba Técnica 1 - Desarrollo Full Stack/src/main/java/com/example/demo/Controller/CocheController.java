    package com.example.demo.Controller;

    import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;

    import com.example.demo.Services.CocheService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

    import org.springframework.web.bind.annotation.DeleteMapping;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;

    import com.example.demo.Entity.Coche;
    import com.example.demo.DTOs.CocheDto;
    import com.example.demo.DTOs.CocheResponseDto;

    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.PutMapping;


    //Controlador con @RequiredArgsConstructor que permite hacerlo sin declarar manualmente el service

    @RestController
    @RequestMapping("/coches")
    @RequiredArgsConstructor 
    public class CocheController {
        
        private final CocheService cocheService;

        @GetMapping
        public ResponseEntity<List<CocheResponseDto>> getAll() {
            System.out.println("---El método getAll() se ha ejecutado con éxito y devuelve una respuesta OK.---");
            return ResponseEntity.ok(cocheService.getAll());
        }

        @GetMapping("/{id}")
        public ResponseEntity<CocheResponseDto> getById (@PathVariable Long id) {
            return ResponseEntity.ok(cocheService.getById(id));
        }
        
        /*Normalmente el DTO se procesa en el Service, no en el Controller.
        El Controller debe ser lo más “tonto” posible y dejar la lógica al Service. */
        @PostMapping
        public ResponseEntity<CocheResponseDto> create(@Valid @RequestBody CocheDto dto) {
            // Recibe CocheDto (sin id)
            CocheResponseDto created = cocheService.create(dto);
            // Devuelve CocheResponseDto (CON id generado por la BD)
            return ResponseEntity.status(201).body(created);
        }
        
        @PutMapping("/{id}")
        public ResponseEntity<CocheResponseDto> update(@PathVariable Long id, @RequestBody CocheDto dto) {
            CocheResponseDto updated = cocheService.update(id, dto);
            return ResponseEntity.ok(updated);
        }
        
        @DeleteMapping("/{id}")
        public void delete(@PathVariable Long id){
            cocheService.delete(id);
        }
    }
