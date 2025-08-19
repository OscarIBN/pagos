package com.ejercicio2.config;

import com.ejercicio2.model.Comida;
import com.ejercicio2.repository.ComidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
@Profile("test")
public class TestDataInitializer implements CommandLineRunner {

    @Autowired
    private ComidaRepository comidaRepository;

    @Override
    public void run(String... args) throws Exception {
        // Always insert test data for test profile
        initializeTestData();
    }

    private void initializeTestData() {
        // Clear existing data first for clean test environment
        comidaRepository.deleteAll();
        
        List<Comida> testComidas = Arrays.asList(
            new Comida("Pizza Test", "10.00"),
            new Comida("Hamburguesa Test", "8.50"),
            new Comida("Ensalada Test", "6.00")
        );

        comidaRepository.saveAll(testComidas);
        
        System.out.println("🧪 Datos de prueba insertados:");
        testComidas.forEach(comida -> 
            System.out.println("   - " + comida.getNombre() + " - $" + comida.getPrecio())
        );
    }
}
