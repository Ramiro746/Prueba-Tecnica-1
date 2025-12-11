package com.example.demo.Services;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.example.demo.DTOs.CocheDto;
import com.example.demo.DTOs.CocheResponseDto;
import com.example.demo.DTOs.MarcaDto;
import com.example.demo.Entity.Coche;
import com.example.demo.Entity.Marca;
import com.example.demo.Repository.CocheRepository;
import com.example.demo.Repository.MarcaRepository;

import jakarta.persistence.EntityNotFoundException;


@Service
public class CocheService { 

    private final CocheRepository cocheRepository;
    private final MarcaRepository marcaRepository;

    public CocheService (CocheRepository cocheRepository, MarcaRepository marcaRepository){
        this.cocheRepository = cocheRepository;
        this.marcaRepository = marcaRepository;
    }

    public List<CocheResponseDto> getAll(){
        return cocheRepository.findAll()
            .stream()
            .map(c -> new CocheResponseDto(
                c.getId(),
                c.getModelo(),
                c.getAño(),
                c.getPrecio(),
                c.getColor(),
                c.getNumPuertas(),
                c.getCombustible(),
                c.getMarca() != null ? c.getMarca().getId() : null))
            .collect(Collectors.toList());


        /*Con builder:
         return cocheRepository.findAll()
        .stream()
        .map(c -> CocheDto.builder()
            .Modelo(c.getModelo())
            .Año(c.getAño())
            .Precio(c.getPrecio())
            .Color(c.getColor())
            .NumPuertas(c.getNumPuertas())
            .Combustible(c.getCombustible())
            .marcaId(c.getMarca() != null ? c.getMarca().getId() : null)
            .build())
        .collect(Collectors.toList());
         */
    }

    public CocheResponseDto getById(Long id){
        Coche coche = cocheRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Coche no encontrado con id"+ id));
        //Builder se usa si no tenemos un constructor en el dto, es decir si no esta@AllArgsConstructor y @NoArgsConstructor
        return CocheResponseDto.builder()
            .modelo(coche.getModelo())
            .año(coche.getAño())
            .precio(coche.getPrecio())
            .color(coche.getColor())
            .numPuertas(coche.getNumPuertas())
            .combustible(coche.getCombustible())
            .marcaId(coche.getMarca() != null ? coche.getMarca().getId() : null)
            .build();
    }


    public CocheResponseDto create(CocheDto dto){
        Marca marca = marcaRepository.findById(dto.getMarcaId())
            .orElseThrow(() -> new EntityNotFoundException("Marca no encontrada con id:" + dto.getMarcaId()));

        Coche coche = Coche.builder()
            .modelo(dto.getModelo())
            .año(dto.getAño())
            .precio(dto.getPrecio())
            .color(dto.getColor())
            .numPuertas(dto.getNumPuertas())
            .combustible(dto.getCombustible())
            .marca(marca)
            .build();

        Coche saved = cocheRepository.save(coche);


        return CocheResponseDto.builder()
            .modelo(saved.getModelo())
            .año(saved.getAño())
            .precio(saved.getPrecio())
            .color(saved.getColor())
            .numPuertas(saved.getNumPuertas())
            .combustible(saved.getCombustible())
            .marcaId(saved.getMarca() != null ? saved.getMarca().getId() : null)
            .build();
    }


    
    public CocheResponseDto update(Long id, CocheDto dto){
        Coche coche = cocheRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No ha sido posible actualizar el coche con id=" + id));
        
        // Validar que la marca existe
        Marca marca = marcaRepository.findById(dto.getMarcaId())
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con id: " + dto.getMarcaId()));

            // Actualizar campos
            coche.setModelo(dto.getModelo());
            coche.setAño(dto.getAño());
            coche.setPrecio(dto.getPrecio());
            coche.setColor(dto.getColor());
            coche.setNumPuertas(dto.getNumPuertas());
            coche.setCombustible(dto.getCombustible());
            coche.setMarca(marca);

            //Guardar cambios
            Coche updated = cocheRepository.save(coche);

            return toResponseDto(updated);
    }

    // Convertir Entity a ResponseDto (para devolver al cliente)
    private CocheResponseDto toResponseDto(Coche coche) {
        return CocheResponseDto.builder()
                .id(coche.getId())
                .modelo(coche.getModelo())
                .año(coche.getAño())
                .precio(coche.getPrecio())
                .color(coche.getColor())
                .numPuertas(coche.getNumPuertas())
                .combustible(coche.getCombustible())
                .marcaId(coche.getMarca().getId())
                .build();
    }

    // Convertir CocheDto a Entity (para guardar en BD)
    private Coche toEntity(CocheDto dto, Marca marca) {
        return Coche.builder()
                .modelo(dto.getModelo())
                .año(dto.getAño())
                .precio(dto.getPrecio())
                .color(dto.getColor())
                .numPuertas(dto.getNumPuertas())
                .combustible(dto.getCombustible())
                .marca(marca)
                .build();
    }

    public void delete(Long id){

        if(!cocheRepository.existsById(id)){
            throw new RuntimeException("Coche con no encontrado con id: "+ id);
        }
        cocheRepository.deleteById(id);
    }
    
}
