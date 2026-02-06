package org.example;

public class Aplicacion {
    public static void main(String[] args) {
        Producto p = new Producto(32, "patatas", 1.32);
        System.out.println(p);
        Almacen a = new Almacen();
        a.añadir(p);
        a.getProductos()[0].setPrecio(3.33);
        System.out.println(a);
    }
}
