package pe.edu.upeu.ejercicio15;

import java.util.ArrayList;
import java.util.Scanner;

class Figura {
    protected String color;

    public Figura(String color) {
        this.color = color;
    }

    public double calcularArea() {
        return 0;
    }

    public double calcularPerimetro() {
        return 0;
    }
}

class Circulo extends Figura {
    private double radio;

    public Circulo(String color, double radio) {
        super(color);
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}

class Rectangulo extends Figura {
    private double base;
    private double altura;

    public Rectangulo(String color, double base, double altura) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * (base + altura);
    }
}

class Triangulo extends Figura {
    private double base;
    private double altura;
    private double lado1, lado2, lado3;

    public Triangulo(String color, double base, double altura, double l1, double l2, double l3) {
        super(color);
        this.base = base;
        this.altura = altura;
        this.lado1 = l1;
        this.lado2 = l2;
        this.lado3 = l3;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}

public class SistemaFiguras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Figura> figuras = new ArrayList<>();
        boolean salir = false;

        do {
            System.out.println("\n--- sistema de figuras geometricas ---");
            System.out.println("1. agregar circulo");
            System.out.println("2. agregar rectangulo");
            System.out.println("3. agregar triangulo");
            System.out.println("4. calcular area total de todas las figuras");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("color del circulo: ");
                    String colorC = sc.nextLine();
                    System.out.print("radio: ");
                    double radio = sc.nextDouble();
                    figuras.add(new Circulo(colorC, radio));
                    System.out.println("circulo agregado");
                    break;
                case 2:
                    System.out.print("color del rectangulo: ");
                    String colorR = sc.nextLine();
                    System.out.print("base: ");
                    double baseR = sc.nextDouble();
                    System.out.print("altura: ");
                    double alturaR = sc.nextDouble();
                    figuras.add(new Rectangulo(colorR, baseR, alturaR));
                    System.out.println("rectangulo agregado");
                    break;
                case 3:
                    System.out.print("color del triangulo: ");
                    String colorT = sc.nextLine();
                    System.out.print("base: ");
                    double baseT = sc.nextDouble();
                    System.out.print("altura: ");
                    double alturaT = sc.nextDouble();
                    System.out.print("lado 1: ");
                    double l1 = sc.nextDouble();
                    System.out.print("lado 2: ");
                    double l2 = sc.nextDouble();
                    System.out.print("lado 3: ");
                    double l3 = sc.nextDouble();
                    figuras.add(new Triangulo(colorT, baseT, alturaT, l1, l2, l3));
                    System.out.println("triangulo agregado");
                    break;
                case 4:
                    double totalArea = 0;
                    for (int i = 0; i < figuras.size(); i++) {
                        Figura f = figuras.get(i);
                        totalArea += f.calcularArea();
                    }
                    System.out.printf("el area total de las %d figuras es: %.2f\n", figuras.size(), totalArea);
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