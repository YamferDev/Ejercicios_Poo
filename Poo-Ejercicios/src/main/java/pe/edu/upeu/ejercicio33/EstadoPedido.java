package pe.edu.upeu.ejercicio33;

import java.util.Scanner;

enum EstadoPedido {
    PENDIENTE("esperando confirmacion", "#ffa500"),
    CONFIRMADO("pedido confirmado", "#2196f3"),
    EN_PREPARACION("en preparacion", "#f44336"),
    ENVIADO("en camino", "#4caf50"),
    ENTREGADO("entregado", "#00bcd4"),
    CANCELADO("cancelado", "#9c27b0");

    private String descripcion;
    private String color;

    EstadoPedido(String descripcion, String color) {
        this.descripcion = descripcion;
        this.color = color;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getColor() {
        return color;
    }
}

class Pedido {
    private String id;
    private EstadoPedido estado;

    public Pedido(String id) {
        this.id = id;
        this.estado = EstadoPedido.PENDIENTE;
    }

    public void cambiarEstado(EstadoPedido nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public void mostrarEstado() {
        System.out.println("pedido: " + id + " | estado: " + estado.getDescripcion() + " | color: " + estado.getColor());
    }
}

