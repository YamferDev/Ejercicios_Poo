package pe.edu.upeu.ejercicio6;

import java.util.Scanner;

public class CuentaBancaria {

    private String numeroCuenta;
    private String titular;
    private double saldo;

    public CuentaBancaria(String numeroCuenta, String titular, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0;
        }
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("deposito exitoso, nuevo saldo: " + saldo);
        } else {
            System.out.println("el monto a depositar debe ser mayor a 0");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("retiro exitoso, nuevo saldo: " + saldo);
        } else if (monto > saldo) {
            System.out.println("fondos insuficientes, saldo actual: " + saldo);
        } else {
            System.out.println("el monto a retirar debe ser mayor a 0");
        }
    }

    public void consultarDatos() {
        System.out.println("\n--- datos de la cuenta ---");
        System.out.println("titular: " + titular);
        System.out.println("numero de cuenta: " + numeroCuenta);
        System.out.println("saldo actual: " + saldo);
        System.out.println("--------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- creacion de cuenta bancaria ---");
        System.out.print("ingrese el nombre del titular: ");
        String titular = sc.nextLine();
        System.out.print("ingrese el numero de cuenta: ");
        String numeroCuenta = sc.nextLine();
        System.out.print("ingrese el saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        CuentaBancaria miCuenta = new CuentaBancaria(numeroCuenta, titular, saldoInicial);

        boolean salir = false;

        do {
            System.out.println("\n--- menu de operaciones ---");
            System.out.println("1. consultar datos y saldo");
            System.out.println("2. depositar dinero");
            System.out.println("3. retirar dinero");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    miCuenta.consultarDatos();
                    break;
                case 2:
                    System.out.print("ingrese el monto a depositar: ");
                    double deposito = sc.nextDouble();
                    miCuenta.depositar(deposito);
                    break;
                case 3:
                    System.out.print("ingrese el monto a retirar: ");
                    double retiro = sc.nextDouble();
                    miCuenta.retirar(retiro);
                    break;
                case 0:
                    System.out.println("gracias por usar el sistema bancario, hasta luego");
                    salir = true;
                    break;
                default:
                    System.out.println("opcion no valida, intente de nuevo");
            }
        } while (!salir);
    }
}