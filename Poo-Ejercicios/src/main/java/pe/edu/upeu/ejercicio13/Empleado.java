package pe.edu.upeu.ejercicio13;

import java.util.Scanner;

class Empleado {
    protected String nombre;
    protected String id;
    protected double salarioBase;

    public Empleado(String nombre, String id, double salarioBase) {
        this.nombre = nombre;
        this.id = id;
        this.salarioBase = salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }

    public void mostrarDatos() {
        System.out.println("id: " + id + " | empleado: " + nombre + " | salario final: " + calcularSalario());
    }
}

class EmpleadoFijo extends Empleado {
    private double bonificacion;

    public EmpleadoFijo(String nombre, String id, double salarioBase, double bonificacion) {
        super(nombre, id, salarioBase);
        this.bonificacion = bonificacion;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bonificacion;
    }
}

class EmpleadoTemporal extends Empleado {
    private int horasTrabajadas;
    private double tarifaHora;

    public EmpleadoTemporal(String nombre, String id, int horasTrabajadas, double tarifaHora) {
        super(nombre, id, 0);
        this.horasTrabajadas = horasTrabajadas;
        this.tarifaHora = tarifaHora;
    }

    @Override
    public double calcularSalario() {
        return horasTrabajadas * tarifaHora;
    }
}

class Gerente extends Empleado {
    private double bonoGerencial;
    private int empleadosACargo;

    public Gerente(String nombre, String id, double salarioBase, double bonoGerencial, int empleadosACargo) {
        super(nombre, id, salarioBase);
        this.bonoGerencial = bonoGerencial;
        this.empleadosACargo = empleadosACargo;
    }

    @Override
    public double calcularSalario() {
        return super.calcularSalario() + bonoGerencial;
    }
}

 class SistemaEmpleados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        do {
            System.out.println("\n--- sistema de nomina ---");
            System.out.println("1. registrar empleado fijo");
            System.out.println("2. registrar empleado temporal");
            System.out.println("3. registrar gerente");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("nombre: ");
                    String nombreF = sc.nextLine();
                    System.out.print("id: ");
                    String idF = sc.nextLine();
                    System.out.print("salario base: ");
                    double baseF = sc.nextDouble();
                    System.out.print("bonificacion: ");
                    double bonoF = sc.nextDouble();
                    EmpleadoFijo empFijo = new EmpleadoFijo(nombreF, idF, baseF, bonoF);
                    empFijo.mostrarDatos();
                    break;
                case 2:
                    System.out.print("nombre: ");
                    String nombreT = sc.nextLine();
                    System.out.print("id: ");
                    String idT = sc.nextLine();
                    System.out.print("horas trabajadas: ");
                    int horas = sc.nextInt();
                    System.out.print("tarifa por hora: ");
                    double tarifa = sc.nextDouble();
                    EmpleadoTemporal empTemp = new EmpleadoTemporal(nombreT, idT, horas, tarifa);
                    empTemp.mostrarDatos();
                    break;
                case 3:
                    System.out.print("nombre: ");
                    String nombreG = sc.nextLine();
                    System.out.print("id: ");
                    String idG = sc.nextLine();
                    System.out.print("salario base: ");
                    double baseG = sc.nextDouble();
                    System.out.print("bono gerencial: ");
                    double bonoG = sc.nextDouble();
                    System.out.print("empleados a cargo: ");
                    int aCargo = sc.nextInt();
                    Gerente gerente = new Gerente(nombreG, idG, baseG, bonoG, aCargo);
                    gerente.mostrarDatos();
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