package pe.edu.upeu.ejercicio1;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ListaCompras {
    private ArrayList<String> productos =  new ArrayList<>();

    public ListaCompras(){

    }

    public void agregarProducto(String producto) {
        if(!productos.contains(producto)){
            productos.add(producto);
        }
        else{
            System.out.println("ya existe este producto en la lista");
        }
    }
    public void eliminarProducto(int productoEliminar) {
        int indiceReal = productoEliminar - 1;

        if (indiceReal >= 0 && indiceReal < productos.size()) {
            productos.remove(indiceReal);
            System.out.println("se ha eliminado correctamente:");
        } else {
            System.out.println("la posición ingresada no existe.");
        }
    }
    public void buscarProducto(String producto) {
        boolean existe = false;

        for (int i = 0; i < productos.size(); i++) {
            if (producto.equalsIgnoreCase(productos.get(i))) {
                System.out.println("e producto sí existe: ");
                existe = true;
                break;
            }
        }

        if (!existe) {
            System.out.println("el producto que desea buscar no existe.");
        }
    }

    public void contarProductos() {
        System.out.println("tienes una cantidad de: " +  productos.size());

    }
    public void ordenarAlfabeticamente(){
        Collections.sort(productos);
        System.out.println("la lista ha sido ordenado alfabeticamente");
    }

    public void mostrarLista(){
        if(productos.isEmpty()){
            System.out.println("lista vacia");
        }else{
            System.out.println("\n--- Lista Actual ---");
            for(int i = 0; i < productos.size(); i++){
                System.out.println((i+1) + ". " + productos.get(i));
            }
        }
    }


}
