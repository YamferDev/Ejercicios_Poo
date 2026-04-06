package pe.edu.upeu.ejercicio29;

import java.util.Scanner;

interface Pagable {
    double calcularMonto();
    boolean procesarPago();
}

interface Imprimible {
    void imprimir();
}

interface Exportable {
    String exportar(String formato);
}

class Factura implements Pagable, Imprimible, Exportable {
    private String cliente;
    private double subtotal;
    private boolean pagado = false;

    public Factura(String cliente, double subtotal) {
        this.cliente = cliente;
        this.subtotal = subtotal;
    }

    @Override
    public double calcularMonto() {
        return subtotal * 1.18;
    }

    @Override
    public boolean procesarPago() {
        pagado = true;
        return true;
    }

    @Override
    public void imprimir() {
        System.out.println("imprimiendo factura de " + cliente + " por s/ " + calcularMonto());
    }

    @Override
    public String exportar(String formato) {
        return "factura_" + cliente.replace(" ", "_") + "." + formato;
    }

    public boolean isPagado() {
        return pagado;
    }
}

public class SistemaPagos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Factura miFactura = null;
        boolean salir = false;

        do {
            System.out.println("\n--- sistema de facturacion ---");
            System.out.println("1. crear nueva factura");
            System.out.println("2. pagar factura");
            System.out.println("3. imprimir factura fisica");
            System.out.println("4. exportar factura digital");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("cliente: ");
                    String cliente = sc.nextLine();
                    System.out.print("subtotal sin igv: ");
                    double subtotal = sc.nextDouble();
                    miFactura = new Factura(cliente, subtotal);
                    System.out.println("factura creada con exito");
                    break;
                case 2:
                    if (miFactura != null) {
                        if (!miFactura.isPagado()) {
                            miFactura.procesarPago();
                            System.out.println("pago procesado por s/ " + miFactura.calcularMonto());
                        } else {
                            System.out.println("la factura ya esta pagada");
                        }
                    } else {
                        System.out.println("primero debe crear una factura");
                    }
                    break;
                case 3:
                    if (miFactura != null) {
                        miFactura.imprimir();
                    } else {
                        System.out.println("no hay factura para imprimir");
                    }
                    break;
                case 4:
                    if (miFactura != null) {
                        System.out.print("ingrese el formato (pdf, xml, excel): ");
                        String formato = sc.nextLine();
                        System.out.println("archivo generado: " + miFactura.exportar(formato));
                    } else {
                        System.out.println("no hay factura para exportar");
                    }
                    break;
                case 0:
                    System.out.println("cerrando sistema");
                    salir = true;
                    break;
                default:
                    System.out.println("opcion no valida");
            }
        } while (!salir);

        sc.close();
    }
}