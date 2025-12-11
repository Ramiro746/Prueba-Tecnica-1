package com.example.demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entity.Coche;

public interface CocheRepository extends JpaRepository<Coche, Long>{
    
}
