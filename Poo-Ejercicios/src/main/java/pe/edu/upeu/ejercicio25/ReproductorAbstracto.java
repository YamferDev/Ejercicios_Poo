package pe.edu.upeu.ejercicio25;

import java.util.ArrayList;
import java.util.Scanner;

abstract class Multimedia {
    protected String titulo;
    protected String formato;
    protected int duracionSeg;

    public Multimedia(String titulo, String formato, int duracionSeg) {
        this.titulo = titulo;
        this.formato = formato;
        this.duracionSeg = duracionSeg;
    }

    public abstract void reproducir();
    public abstract void pausar();
    public abstract String obtenerInfo();

    public String resumen() {
        return titulo + " (" + formato + ") " + duracionSeg + "s";
    }
}

class Audio extends Multimedia {
    public Audio(String titulo, String formato, int duracionSeg) {
        super(titulo, formato, duracionSeg);
    }

    @Override
    public void reproducir() {
        System.out.println("reproduciendo pista de audio: " + titulo);
    }

    @Override
    public void pausar() {
        System.out.println("audio pausado: " + titulo);
    }

    @Override
    public String obtenerInfo() {
        return "audio | " + resumen();
    }
}

class Video extends Multimedia {
    private String resolucion;

    public Video(String titulo, String formato, int duracionSeg, String resolucion) {
        super(titulo, formato, duracionSeg);
        this.resolucion = resolucion;
    }

    @Override
    public void reproducir() {
        System.out.println("reproduciendo video en " + resolucion + ": " + titulo);
    }

    @Override
    public void pausar() {
        System.out.println("video pausado: " + titulo);
    }

    @Override
    public String obtenerInfo() {
        return "video [" + resolucion + "] | " + resumen();
    }
}

public class ReproductorAbstracto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Multimedia> playlist = new ArrayList<>();
        boolean salir = false;

        do {
            System.out.println("\n--- reproductor multimedia ---");
            System.out.println("1. agregar audio");
            System.out.println("2. agregar video");
            System.out.println("3. reproducir toda la playlist");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("titulo del audio: ");
                    String tituloA = sc.nextLine();
                    System.out.print("formato (ej. mp3): ");
                    String formA = sc.nextLine();
                    System.out.print("duracion en segundos: ");
                    int durA = sc.nextInt();
                    playlist.add(new Audio(tituloA, formA, durA));
                    System.out.println("audio agregado");
                    break;
                case 2:
                    System.out.print("titulo del video: ");
                    String tituloV = sc.nextLine();
                    System.out.print("formato (ej. mp4): ");
                    String formV = sc.nextLine();
                    System.out.print("duracion en segundos: ");
                    int durV = sc.nextInt();
                    sc.nextLine();
                    System.out.print("resolucion (ej. 1080p): ");
                    String res = sc.nextLine();
                    playlist.add(new Video(tituloV, formV, durV, res));
                    System.out.println("video agregado");
                    break;
                case 3:
                    if (playlist.isEmpty()) {
                        System.out.println("la playlist esta vacia");
                    } else {
                        System.out.println("\n--- reproduciendo playlist ---");
                        for (int i = 0; i < playlist.size(); i++) {
                            Multimedia m = playlist.get(i);
                            System.out.println(m.obtenerInfo());
                            m.reproducir();
                        }
                    }
                    break;
                case 0:
                    System.out.println("cerrando reproductor");
                    salir = true;
                    break;
                default:
                    System.out.println("opcion no valida");
            }
        } while (!salir);

        sc.close();
    }
}