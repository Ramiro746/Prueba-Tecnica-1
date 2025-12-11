package com.example.demo.DTOs;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

//Si el DTO se usa para crear una nueva marca (petición POST), no debe incluir el id.
//Si el DTO se usa para actualizar una marca (petición PUT o PATCH), sí debe incluir el id.
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MarcaDto {
    // Se usará para GET, pero puede ser null en el POST si no se requiere.
    
    @NotBlank(message = "El nombre de la marca no puede estar vacío.")
    String nombre;
}
