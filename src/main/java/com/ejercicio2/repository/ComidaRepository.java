package com.ejercicio2.repository;

import com.ejercicio2.model.Comida;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ComidaRepository extends JpaRepository<Comida, Long> {
    // Spring Data JPA provides basic CRUD operations automatically
}

