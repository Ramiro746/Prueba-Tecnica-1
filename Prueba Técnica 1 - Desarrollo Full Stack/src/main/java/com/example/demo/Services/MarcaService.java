package com.example.demo.Services;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.demo.DTOs.MarcaDto;
import com.example.demo.DTOs.MarcaResponseDto;
import com.example.demo.Entity.Coche;
import com.example.demo.Entity.Marca;
import com.example.demo.Repository.CocheRepository;
import com.example.demo.Repository.MarcaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class MarcaService {

    private final MarcaRepository marcaRepository;

    public MarcaService (MarcaRepository marcaRepository){
        this.marcaRepository = marcaRepository;
    }   

    // ========== MÉTODOS DE CONVERSIÓN (MAPPERS) ==========

    // Helper para mapear Entity -> DTO ||  Convertir Entity a ResponseDto (para devolver al cliente - CON id)
    private MarcaResponseDto toResponseDto(Marca marca) {
        return MarcaResponseDto.builder()
                .id(marca.getId())
                .nombre(marca.getNombre())
                .build();
    }


     // Convertir MarcaDto a Entity (para guardar en BD - SIN id)
    private Marca toEntity (MarcaDto dto) {
        return Marca.builder()
                //Aqui no incluye el id ya que este se genera automaticamente
                .nombre(dto.getNombre())
                .build();
    }

    //=================================================================

    // GET ALL - Devuelve lista de MarcaResponseDto
    public List<MarcaResponseDto> getAll(){
        return marcaRepository.findAll()
            .stream()
            .map(this::toResponseDto)
            .collect(Collectors.toList());
    }

    // GET ID - Devuelve MarcaResponseDto
    public MarcaResponseDto getById(Long id){
        Marca marca =  marcaRepository.findById(id)
        .orElseThrow(() -> new EntityNotFoundException("Marca no encontrada con id"+ id));

        return toResponseDto(marca);
    }

    

    //POST - Recibe MarcaDto (porque el cliente no va a poner id) y devuelve MarcaResponseDto (ya con id)
    public MarcaResponseDto create (MarcaDto dto){
        //Covierte MarcaDto a Entity
        Marca marca = toEntity(dto);

        //Lo guarda en la BBDD
        Marca saved = marcaRepository.save(marca);

        //Se devuelve como ResponseDto
        return toResponseDto(saved);
    }

    //PUT - Recibe MarcaDto, devuelve MarcaResponseDto
    public MarcaResponseDto update (Long id, MarcaDto dto) {
        //Verificamos que existe
        Marca marcaExiste = marcaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada con id: "+ id));

        //Actualizamos campos
        marcaExiste.setNombre(dto.getNombre());

        //Guardamos cambios
        Marca updated = marcaRepository.save(marcaExiste);

        //Devolvemos como RespondeDto
        return toResponseDto(updated);
    }

    public void delete(Long id){
        Marca marca = marcaRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Marca no encontrada con id:"+ id));
        marcaRepository.delete(marca);
        
    }
}
