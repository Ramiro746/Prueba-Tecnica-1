package com.example.demo.DTOs;


import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CocheResponseDto {
    
    private Long id;
    String modelo;
    int año;
    BigDecimal precio;
    String color;
    int numPuertas;
    String combustible;
    Long marcaId;
}
