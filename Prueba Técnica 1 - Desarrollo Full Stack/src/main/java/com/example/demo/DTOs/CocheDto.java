package com.example.demo.DTOs;

import java.math.BigDecimal;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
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
//Aqui se incluyen las validaciones @NotBlank @Positive etc, en el CocheResponseDTO NO.
public class CocheDto {
    @NotBlank
    String modelo;
    @NotNull(message = "El año es obligatorio.")
    Integer año;
    @Positive
    BigDecimal precio;
    String color;
    @Min(1)
    int numPuertas;
    String combustible;
    Long marcaId;
}
