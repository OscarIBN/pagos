package com.ejercicio2.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "comida")
@Schema(description = "Entidad que representa una comida en el sistema")
public class Comida {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único de la comida", example = "1")
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 255, message = "El nombre no puede exceder 255 caracteres")
    @Column(name = "nombre", nullable = false, length = 255)
    @Schema(description = "Nombre de la comida", example = "Pizza Margherita", maxLength = 255)
    private String nombre;

    @NotBlank(message = "El precio es obligatorio")
    @Size(max = 255, message = "El precio no puede exceder 255 caracteres")
    @Column(name = "precio", nullable = false, length = 255)
    @Schema(description = "Precio de la comida", example = "15.99", maxLength = 255)
    private String precio;

    // Constructors
    public Comida() {}

    public Comida(String nombre, String precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public Comida(Long id, String nombre, String precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    @Override
    public String toString() {
        return "Comida{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", precio='" + precio + '\'' +
                '}';
    }
}

