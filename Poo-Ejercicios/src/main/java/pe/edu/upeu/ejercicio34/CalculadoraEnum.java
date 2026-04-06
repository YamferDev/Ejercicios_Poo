package pe.edu.upeu.ejercicio34;

import java.util.Scanner;

enum Operacion {
    SUMA("+") {
        @Override
        public double calcular(double a, double b) {
            return a + b;
        }
    },
    RESTA("-") {
        @Override
        public double calcular(double a, double b) {
            return a - b;
        }
    },
    MULTIPLICACION("*") {
        @Override
        public double calcular(double a, double b) {
            return a * b;
        }
    },
    DIVISION("/") {
        @Override
        public double calcular(double a, double b) {
            if (b == 0) {
                System.out.println("error de division por cero");
                return 0;
            }
            return a / b;
        }
    };

    private String simbolo;

    Operacion(String simbolo) {
        this.simbolo = simbolo;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public abstract double calcular(double a, double b);
}

public class CalculadoraEnum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        do {
            System.out.println("\n--- calculadora con enum ---");
            System.out.println("1. realizar operacion");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("ingrese el primer numero: ");
                    double num1 = sc.nextDouble();
                    System.out.print("ingrese el segundo numero: ");
                    double num2 = sc.nextDouble();

                    System.out.println("seleccione la operacion");
                    System.out.println("1. suma (+)");
                    System.out.println("2. resta (-)");
                    System.out.println("3. multiplicacion (*)");
                    System.out.println("4. division (/)");
                    System.out.print("opcion de calculo: ");
                    int opcMath = sc.nextInt();

                    Operacion op = null;
                    if (opcMath == 1) op = Operacion.SUMA;
                    else if (opcMath == 2) op = Operacion.RESTA;
                    else if (opcMath == 3) op = Operacion.MULTIPLICACION;
                    else if (opcMath == 4) op = Operacion.DIVISION;

                    if (op != null) {
                        double resultado = op.calcular(num1, num2);
                        System.out.println("resultado: " + num1 + " " + op.getSimbolo() + " " + num2 + " = " + resultado);
                    } else {
                        System.out.println("operacion no valida");
                    }
                    break;
                case 0:
                    System.out.println("cerrando calculadora");
                    salir = true;
                    break;
                default:
                    System.out.println("opcion no valida");
            }
        } while (!salir);

        sc.close();
    }
}