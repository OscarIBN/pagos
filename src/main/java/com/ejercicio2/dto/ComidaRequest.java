package com.ejercicio2.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "DTO para crear o actualizar una comida")
public class ComidaRequest {

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 255, message = "El nombre no puede exceder 255 caracteres")
    @Schema(description = "Nombre de la comida", example = "Pizza Margherita", maxLength = 255)
    private String nombre;

    @NotBlank(message = "El precio es obligatorio")
    @Size(max = 255, message = "El precio no puede exceder 255 caracteres")
    @Schema(description = "Precio de la comida", example = "15.99", maxLength = 255)
    private String precio;

    // Constructors
    public ComidaRequest() {}

    public ComidaRequest(String nombre, String precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters and Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrecio() {
        return precio;
    }

    public void setPrecio(String precio) {
        this.precio = precio;
    }
}

