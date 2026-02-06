package org.example;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@ToString

public class Almacen {
    private String nombre;
    private int prodsDisponibles=0;
    private final static int MAXPRODS = 3;
    private Producto[] productos = new Producto[MAXPRODS];
    int añadir(Producto producto) {
        if (prodsDisponibles < MAXPRODS) {
            productos[prodsDisponibles++] = producto;
            return 0;
        }
        else return -1;
    }
}
