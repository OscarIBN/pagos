package com.ejercicio2.config;

import com.ejercicio2.model.Comida;
import com.ejercicio2.repository.ComidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private ComidaRepository comidaRepository;

    @Override
    public void run(String... args) throws Exception {
        // Check if data already exists
        if (comidaRepository.count() == 0) {
            initializeSampleData();
        }
    }

    private void initializeSampleData() {
        List<Comida> sampleComidas = Arrays.asList(
            new Comida("Pizza Margherita", "15.99"),
            new Comida("Hamburguesa Clásica", "12.50"),
            new Comida("Ensalada César", "8.75")
        );

        comidaRepository.saveAll(sampleComidas);
        
        System.out.println("✅ Datos de ejemplo insertados automáticamente:");
        sampleComidas.forEach(comida -> 
            System.out.println("   - " + comida.getNombre() + " - $" + comida.getPrecio())
        );
    }
}
