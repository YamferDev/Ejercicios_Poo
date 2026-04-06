package pe.edu.upeu.ejercicio33;

import java.util.Scanner;

public class SistemaPedidos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pedido miPedido = null;
        boolean salir = false;

        do {
            System.out.println("\n--- gestion de pedidos ---");
            System.out.println("1. crear nuevo pedido");
            System.out.println("2. confirmar pedido");
            System.out.println("3. enviar pedido");
            System.out.println("4. entregar pedido");
            System.out.println("5. ver estado del pedido");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ingrese el codigo del pedido: ");
                    String codigo = sc.nextLine();
                    miPedido = new Pedido(codigo);
                    System.out.println("pedido creado con estado inicial");
                    break;
                case 2:
                    if (miPedido != null) {
                        miPedido.cambiarEstado(EstadoPedido.CONFIRMADO);
                        System.out.println("el pedido ha sido confirmado");
                    } else {
                        System.out.println("primero cree un pedido");
                    }
                    break;
                case 3:
                    if (miPedido != null) {
                        miPedido.cambiarEstado(EstadoPedido.ENVIADO);
                        System.out.println("el pedido ya esta en camino");
                    } else {
                        System.out.println("primero cree un pedido");
                    }
                    break;
                case 4:
                    if (miPedido != null) {
                        miPedido.cambiarEstado(EstadoPedido.ENTREGADO);
                        System.out.println("el pedido fue entregado con exito");
                    } else {
                        System.out.println("primero cree un pedido");
                    }
                    break;
                case 5:
                    if (miPedido != null) {
                        miPedido.mostrarEstado();
                    } else {
                        System.out.println("no hay ningun pedido activo");
                    }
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
