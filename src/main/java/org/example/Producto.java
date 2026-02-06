package org.example;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Producto {
    private int codigo;
    private String descripcion;
    private double precio;
}
