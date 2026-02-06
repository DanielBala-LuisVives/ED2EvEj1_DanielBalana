package org.example;

import lombok.AllArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Setter
@ToString

public class Producto {
    private int codigo;
    private String descripcion;
    private double precio;
}
