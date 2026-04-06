package pe.edu.upeu.ejercicio19;

import java.util.ArrayList;
import java.util.Scanner;

class CalculadoraImpuesto {
    protected String pais;

    public CalculadoraImpuesto(String pais) {
        this.pais = pais;
    }

    public double calcularImpuesto(double monto) {
        return 0;
    }

    public String getPais() {
        return pais;
    }
}

class ImpuestoMexico extends CalculadoraImpuesto {
    public ImpuestoMexico() {
        super("mexico");
    }

    @Override
    public double calcularImpuesto(double monto) {
        return monto * 0.16;
    }
}

class ImpuestoEspana extends CalculadoraImpuesto {
    public ImpuestoEspana() {
        super("espana");
    }

    @Override
    public double calcularImpuesto(double monto) {
        return monto * 0.21;
    }
}

class ImpuestoUSA extends CalculadoraImpuesto {
    public ImpuestoUSA() {
        super("usa");
    }

    @Override
    public double calcularImpuesto(double monto) {
        return monto * 0.07;
    }
}

public class SistemaImpuestos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<CalculadoraImpuesto> calculadoras = new ArrayList<>();

        calculadoras.add(new ImpuestoMexico());
        calculadoras.add(new ImpuestoEspana());
        calculadoras.add(new ImpuestoUSA());

        boolean salir = false;

        do {
            System.out.println("\n--- calculadora de impuestos internacional ---");
            System.out.println("1. calcular impuesto para un monto en todos los paises");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ingrese el monto base a facturar: ");
                    double monto = sc.nextDouble();

                    System.out.println("\n--- desglose de impuestos ---");
                    for (int i = 0; i < calculadoras.size(); i++) {
                        CalculadoraImpuesto calc = calculadoras.get(i);
                        double impuesto = calc.calcularImpuesto(monto);
                        double total = monto + impuesto;
                        System.out.printf("pais: %s | impuesto cobrado: %.2f | total a pagar: %.2f\n", calc.getPais(), impuesto, total);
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