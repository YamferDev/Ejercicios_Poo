package pe.edu.upeu.ejercicio24;

import java.util.ArrayList;
import java.util.Scanner;

abstract class Envio {
    protected double peso;
    protected double distancia;
    protected String estado = "preparando";

    public Envio(double peso, double distancia) {
        this.peso = peso;
        this.distancia = distancia;
    }

    public abstract double calcularCosto();
    public abstract int calcularTiempoHoras();

    public String generarGuia() {
        return "envio | costo: s/ " + calcularCosto() + " | tiempo: " + calcularTiempoHoras() + "h | estado: " + estado;
    }
}

class EnvioTerrestre extends Envio {
    public EnvioTerrestre(double peso, double distancia) {
        super(peso, distancia);
    }

    @Override
    public double calcularCosto() {
        return peso * distancia * 0.02;
    }

    @Override
    public int calcularTiempoHoras() {
        return (int) (distancia / 80);
    }
}

class EnvioAereo extends Envio {
    public EnvioAereo(double peso, double distancia) {
        super(peso, distancia);
    }

    @Override
    public double calcularCosto() {
        return peso * distancia * 0.10;
    }

    @Override
    public int calcularTiempoHoras() {
        return (int) (distancia / 800);
    }
}

class EnvioMaritimo extends Envio {
    public EnvioMaritimo(double peso, double distancia) {
        super(peso, distancia);
    }

    @Override
    public double calcularCosto() {
        return peso * distancia * 0.01;
    }

    @Override
    public int calcularTiempoHoras() {
        return (int) (distancia / 40);
    }
}

public class SistemaEnvios {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Envio> envios = new ArrayList<>();
        boolean salir = false;

        do {
            System.out.println("\n--- sistema de envios logisticos ---");
            System.out.println("1. registrar envio terrestre");
            System.out.println("2. registrar envio aereo");
            System.out.println("3. registrar envio maritimo");
            System.out.println("4. generar guias de todos los envios");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ingrese el peso en kg: ");
                    double pesoT = sc.nextDouble();
                    System.out.print("ingrese la distancia en km: ");
                    double distT = sc.nextDouble();
                    envios.add(new EnvioTerrestre(pesoT, distT));
                    System.out.println("envio terrestre registrado");
                    break;
                case 2:
                    System.out.print("ingrese el peso en kg: ");
                    double pesoA = sc.nextDouble();
                    System.out.print("ingrese la distancia en km: ");
                    double distA = sc.nextDouble();
                    envios.add(new EnvioAereo(pesoA, distA));
                    System.out.println("envio aereo registrado");
                    break;
                case 3:
                    System.out.print("ingrese el peso en kg: ");
                    double pesoM = sc.nextDouble();
                    System.out.print("ingrese la distancia en km: ");
                    double distM = sc.nextDouble();
                    envios.add(new EnvioMaritimo(pesoM, distM));
                    System.out.println("envio maritimo registrado");
                    break;
                case 4:
                    if (envios.isEmpty()) {
                        System.out.println("no hay envios registrados");
                    } else {
                        System.out.println("\n--- guias de remision ---");
                        for (int i = 0; i < envios.size(); i++) {
                            System.out.println("guia " + (i + 1) + ": " + envios.get(i).generarGuia());
                        }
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