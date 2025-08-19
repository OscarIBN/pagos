package com.ejercicio2.service;

import com.ejercicio2.dto.ComidaRequest;
import com.ejercicio2.model.Comida;
import com.ejercicio2.repository.ComidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ComidaService {

    private final ComidaRepository comidaRepository;

    @Autowired
    public ComidaService(ComidaRepository comidaRepository) {
        this.comidaRepository = comidaRepository;
    }

    public List<Comida> findAll() {
        return comidaRepository.findAll();
    }

    public Optional<Comida> findById(Long id) {
        return comidaRepository.findById(id);
    }

    public Comida save(ComidaRequest comidaRequest) {
        Comida comida = new Comida();
        comida.setNombre(comidaRequest.getNombre());
        comida.setPrecio(comidaRequest.getPrecio());
        return comidaRepository.save(comida);
    }

    public Optional<Comida> update(Long id, ComidaRequest comidaRequest) {
        return comidaRepository.findById(id)
                .map(existingComida -> {
                    existingComida.setNombre(comidaRequest.getNombre());
                    existingComida.setPrecio(comidaRequest.getPrecio());
                    return comidaRepository.save(existingComida);
                });
    }

    public boolean deleteById(Long id) {
        if (comidaRepository.existsById(id)) {
            comidaRepository.deleteById(id);
            return true;
        }
        return false;
    }
}

