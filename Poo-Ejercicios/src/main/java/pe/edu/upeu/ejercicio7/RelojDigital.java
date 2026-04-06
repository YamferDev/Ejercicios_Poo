package pe.edu.upeu.ejercicio7;

import java.util.Scanner;

public class RelojDigital {

    private int horas;
    private int minutos;
    private int segundos;

    public RelojDigital(int horas, int minutos, int segundos) {
        if (horas >= 0 && horas < 24) {
            this.horas = horas;
        } else {
            this.horas = 0;
        }

        if (minutos >= 0 && minutos < 60) {
            this.minutos = minutos;
        } else {
            this.minutos = 0;
        }

        if (segundos >= 0 && segundos < 60) {
            this.segundos = segundos;
        } else {
            this.segundos = 0;
        }
    }

    public void configurarHora(int h, int m, int s) {
        if (h >= 0 && h < 24 && m >= 0 && m < 60 && s >= 0 && s < 60) {
            this.horas = h;
            this.minutos = m;
            this.segundos = s;
            System.out.println("hora configurada exitosamente");
        } else {
            System.out.println("valores invalidos, no se realizo ningun cambio");
        }
    }

    public void avanzarSegundo() {
        segundos++;
        if (segundos == 60) {
            segundos = 0;
            minutos++;
            if (minutos == 60) {
                minutos = 0;
                horas++;
                if (horas == 24) {
                    horas = 0;
                }
            }
        }
    }

    public void mostrarHora() {
        System.out.printf("la hora es %02d:%02d:%02d\n", horas, minutos, segundos);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        RelojDigital reloj = new RelojDigital(0, 0, 0);
        boolean salir = false;

        do {
            System.out.println("\n--- menu del reloj ---");
            System.out.println("1. ver hora actual");
            System.out.println("2. configurar hora manualmente");
            System.out.println("3. avanzar 1 segundo");
            System.out.println("4. avanzar varios segundos de golpe");
            System.out.println("0. apagar reloj");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    reloj.mostrarHora();
                    break;
                case 2:
                    System.out.print("ingrese las horas (0-23): ");
                    int h = sc.nextInt();
                    System.out.print("ingrese los minutos (0-59): ");
                    int m = sc.nextInt();
                    System.out.print("ingrese los segundos (0-59): ");
                    int s = sc.nextInt();
                    reloj.configurarHora(h, m, s);
                    break;
                case 3:
                    reloj.avanzarSegundo();
                    System.out.println("el tiempo avanzo 1 segundo");
                    reloj.mostrarHora();
                    break;
                case 4:
                    System.out.print("cuantos segundos desea avanzar: ");
                    int cant = sc.nextInt();
                    for (int i = 0; i < cant; i++) {
                        reloj.avanzarSegundo();
                    }
                    System.out.println("el tiempo ha avanzado " + cant + " segundos");
                    reloj.mostrarHora();
                    break;
                case 0:
                    System.out.println("apagando el reloj");
                    salir = true;
                    break;
                default:
                    System.out.println("opcion no valida");
            }
        } while (!salir);

        sc.close();
    }
}