package pe.edu.upeu.ejercicio3;

import java.util.ArrayList;

public class Producto {
    private String nombre;
    private double precio;
    private int cantidad;
    private String categoria;

    public Producto(String nombre, double precio, int cantidad, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.categoria = categoria;
    }

    public String getNombre() {return nombre;}
    public double getPrecio() {return precio;}
    public int getCantidad() {return cantidad;}
    public String getCategoria() {return categoria;}

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Producto producto = (Producto) obj;
        return nombre.equalsIgnoreCase(producto.nombre);
    }
    @Override
    public String toString() {
        return String.format("%s (Cat: %s) | Cant: %d | Precio unitario: $%.2f | Subtotal: $%.2f",
                nombre, categoria, cantidad, precio, (precio * cantidad));
    }

}
class CarritoCompras{
    private ArrayList<Producto> carrito = new ArrayList<>();

    public void agregarAlCarrito(Producto prod){
        if(carrito.contains(prod)){
            System.out.println("el producto ya existe");
        }else{
            carrito.add(prod);
            System.out.println("producto agregado");
        }
    }
    public void eliminarDelCarrito (String nombre) {
        Producto productoFalsoParaBuscasr = new Producto(nombre, 0, 0, "");
        if (carrito.remove(productoFalsoParaBuscasr)) {
            System.out.println("producto eliminado");
        } else {
            System.out.println("no se encontro ningun producto con ese nombre");
        }
    }
    public double calcularSubtotal(){
        double total = 0;
        for (int i = 0; i < carrito.size(); i++) {
            Producto p = carrito.get(i);
            total += (p.getPrecio() * p.getCantidad());
        }
        return total;
    }
    public void mostrarResumen(){
        if(carrito.isEmpty()){
            System.out.println("tu carrito esta vacio");
        } else {
            System.out.println("---  resumen ---");
            for (int i = 0; i < carrito.size(); i++) {
                System.out.println((i+1) + ". " + carrito.get(i).toString());
            }
            System.out.println("------------------------");
            System.out.printf("total a pagar: S/. %.2fn",calcularSubtotal());
        }
    }
    public void aplicarDescuento(double porcentaje){
        if(carrito.isEmpty()){
            System.out.println("no hay productos para aplicar descuento");
        }else{
            double totalOriginal = calcularSubtotal();
            double descuento = totalOriginal * (porcentaje / 100);
            double totalFinal = totalOriginal - descuento;

            System.out.println("descuento del " + porcentaje + "% aplicado");
            System.out.printf("total original : S/ %.2f\n", totalOriginal);
            System.out.printf("ahorro         : S/ %.2f\n", descuento);
            System.out.printf("NUEVO TOTAL    : S/ %.2f\n", totalFinal);
        }
    }
    public void filtrarPorCategoria(String categoriaBuscada){
        System.out.println("\n productos en la categoria " + categoriaBuscada);
        boolean encontrado = false;

        for  (int i = 0; i < carrito.size(); i++) {
            Producto p = carrito.get(i);
            if(p.getCategoria().equals(categoriaBuscada)){
                System.out.println("- " + p.toString());
                encontrado = true;
            }
        }
        if(!encontrado){
            System.out.println("no tienes productos de esa categoria en tu carrito");
        }
    }
    public static void main(String[] args) {
        CarritoCompras miCarrito = new CarritoCompras();
        java.util.Scanner sc = new java.util.Scanner(System.in);
        boolean salir = false;

        do {
            System.out.println("\n--- tienda virtual ---");
            System.out.println("1. agregar producto al carrito");
            System.out.println("2. eliminar producto");
            System.out.println("3. ver carrito y total");
            System.out.println("4. buscar por categoria");
            System.out.println("5. aplicar cupon de descuento");
            System.out.println("0. salir y pagar");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("nombre del producto: ");
                    String nombre = sc.nextLine();
                    System.out.print("categoria: ");
                    String categoria = sc.nextLine();
                    System.out.print("precio unitario: ");
                    double precio = sc.nextDouble();
                    System.out.print("cantidad a llevar: ");
                    int cantidad = sc.nextInt();

                    Producto nuevoProd = new Producto(nombre, precio, cantidad, categoria);
                    miCarrito.agregarAlCarrito(nuevoProd);
                    break;

                case 2:
                    System.out.print("ingrese el nombre exacto del producto a eliminar: ");
                    String nombreEliminar = sc.nextLine();
                    miCarrito.eliminarDelCarrito(nombreEliminar);
                    break;

                case 3:
                    miCarrito.mostrarResumen();
                    break;

                case 4:
                    System.out.print("ingrese la categoria que desea buscar: ");
                    String catBuscar = sc.nextLine();
                    miCarrito.filtrarPorCategoria(catBuscar);
                    break;

                case 5:
                    System.out.print("ingrese el porcentaje de descuento (solo numeros, ej. 15): ");
                    double descuento = sc.nextDouble();
                    miCarrito.aplicarDescuento(descuento);
                    break;

                case 0:
                    System.out.println("procesando tu pago... gracias por tu compra");
                    salir = true;
                    break;

                default:
                    System.out.println("opcion no valida. intenta de nuevo.");
            }
        } while (!salir);

        sc.close();
    }

}


