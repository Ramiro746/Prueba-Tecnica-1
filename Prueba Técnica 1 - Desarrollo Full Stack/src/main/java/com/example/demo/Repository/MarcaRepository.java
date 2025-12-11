package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Marca;

public interface MarcaRepository extends JpaRepository<Marca, Long> { //Long es el tipo de dato que utilizaste para definir la clave primaria (@Id) dentro de la clase Marca.
    
}
