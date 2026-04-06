package pe.edu.upeu.ejercicio28;

import java.util.ArrayList;
import java.util.Scanner;

interface Conectable {
    void conectar();
    void desconectar();
    boolean estaConectado();
    String getNombreDispositivo();
}

class Teclado implements Conectable {
    private boolean conectado = false;

    @Override
    public void conectar() {
        conectado = true;
    }

    @Override
    public void desconectar() {
        conectado = false;
    }

    @Override
    public boolean estaConectado() {
        return conectado;
    }

    @Override
    public String getNombreDispositivo() {
        return "teclado usb";
    }
}

class Mouse implements Conectable {
    private boolean conectado = false;

    @Override
    public void conectar() {
        conectado = true;
    }

    @Override
    public void desconectar() {
        conectado = false;
    }

    @Override
    public boolean estaConectado() {
        return conectado;
    }

    @Override
    public String getNombreDispositivo() {
        return "mouse inalambrico";
    }
}

public class SistemaDispositivos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Conectable> perifericos = new ArrayList<>();
        perifericos.add(new Teclado());
        perifericos.add(new Mouse());
        boolean salir = false;

        do {
            System.out.println("\n--- administrador de dispositivos ---");
            System.out.println("1. ver estado de dispositivos");
            System.out.println("2. conectar todos");
            System.out.println("3. desconectar todos");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    for (int i = 0; i < perifericos.size(); i++) {
                        Conectable disp = perifericos.get(i);
                        String estado;
                        if (disp.estaConectado()) {
                            estado = "conectado";
                        } else {
                            estado = "desconectado";
                        }
                        System.out.println(disp.getNombreDispositivo() + " - estado: " + estado);
                    }
                    break;
                case 2:
                    for (int i = 0; i < perifericos.size(); i++) {
                        perifericos.get(i).conectar();
                    }
                    System.out.println("todos los dispositivos fueron conectados");
                    break;
                case 3:
                    for (int i = 0; i < perifericos.size(); i++) {
                        perifericos.get(i).desconectar();
                    }
                    System.out.println("todos los dispositivos fueron desconectados");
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