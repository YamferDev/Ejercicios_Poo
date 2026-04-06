package pe.edu.upeu.ejercicio39;

import java.util.Scanner;

class Pedido {
    private String cliente;
    private String producto;
    private int cantidad;
    private double descuento;

    private Pedido(Builder b) {
        this.cliente = b.cliente;
        this.producto = b.producto;
        this.cantidad = b.cantidad;
        this.descuento = b.descuento;
    }

    static class Builder {
        private String cliente;
        private String producto;
        private int cantidad = 1;
        private double descuento = 0.0;

        public Builder cliente(String c) {
            this.cliente = c;
            return this;
        }

        public Builder producto(String p) {
            this.producto = p;
            return this;
        }

        public Builder cantidad(int q) {
            this.cantidad = q;
            return this;
        }

        public Builder descuento(double d) {
            this.descuento = d;
            return this;
        }

        public Pedido build() {
            if (cliente == null || producto == null) {
                throw new IllegalStateException("cliente y producto requeridos");
            }
            return new Pedido(this);
        }
    }

    public void mostrarDetalle() {
        System.out.println("\n--- detalle del pedido armado ---");
        System.out.println("cliente: " + cliente);
        System.out.println("producto: " + producto);
        System.out.println("cantidad: " + cantidad);
        System.out.println("descuento aplicado: " + descuento);
    }
}

public class SistemaBuilder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        do {
            System.out.println("\n--- creacion de pedidos con builder ---");
            System.out.println("1. armar un pedido paso a paso");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("nombre del cliente: ");
                    String cliente = sc.nextLine();
                    System.out.print("nombre del producto: ");
                    String producto = sc.nextLine();
                    System.out.print("cantidad: ");
                    int cantidad = sc.nextInt();
                    System.out.print("descuento a aplicar (ej 0.15 para 15%): ");
                    double descuento = sc.nextDouble();

                    Pedido miPedido = new Pedido.Builder()
                            .cliente(cliente)
                            .producto(producto)
                            .cantidad(cantidad)
                            .descuento(descuento)
                            .build();

                    System.out.println("pedido construido exitosamente");
                    miPedido.mostrarDetalle();
                    break;
                case 0:
                    System.out.println("saliendo del sistema");
                    salir = true;
                    break;
                default:
                    System.out.println("opcion no valida");
            }
        } while (!salir);

        sc.close();
    }
}