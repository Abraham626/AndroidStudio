package com.example.listadelacompraabraham;
public class Item {
    private int imageResId;
    private String nombre;
    private int cantidad;

    public Item(int imageResId, String nombre, int cantidad) {
        this.imageResId = imageResId;
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public int getImageResId() {
        return imageResId;
    }

    public void setImageResId(int imageResId) {
        this.imageResId = imageResId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}
