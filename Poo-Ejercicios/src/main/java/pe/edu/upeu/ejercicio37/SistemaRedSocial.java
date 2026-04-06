package pe.edu.upeu.ejercicio37;

import java.util.ArrayList;
import java.util.Scanner;

class Publicacion {
    private String autor;
    private String contenido;
    private ArrayList<Comentario> comentarios = new ArrayList<>();

    public Publicacion(String autor, String contenido) {
        this.autor = autor;
        this.contenido = contenido;
    }

    class Comentario {
        private String texto;
        private String autorComentario;

        public Comentario(String texto, String autorComentario) {
            this.texto = texto;
            this.autorComentario = autorComentario;
        }

        public void notificarAutor() {
            System.out.println("notificando a " + Publicacion.this.autor + " sobre un nuevo comentario de " + autorComentario);
        }

        public String getTexto() {
            return texto;
        }

        public String getAutorComentario() {
            return autorComentario;
        }
    }

    public void agregarComentario(String texto, String autorCom) {
        Comentario nuevo = new Comentario(texto, autorCom);
        comentarios.add(nuevo);
        nuevo.notificarAutor();
    }

    public void mostrarPublicacion() {
        System.out.println("\npublicacion de " + autor + ": " + contenido);
        System.out.println("comentarios (" + comentarios.size() + ")");
        for (int i = 0; i < comentarios.size(); i++) {
            Comentario c = comentarios.get(i);
            System.out.println("- " + c.getAutorComentario() + " dice: " + c.getTexto());
        }
    }
}

public class SistemaRedSocial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Publicacion miPost = null;
        boolean salir = false;

        do {
            System.out.println("\n--- red social ---");
            System.out.println("1. crear publicacion");
            System.out.println("2. agregar comentario");
            System.out.println("3. ver publicacion y comentarios");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("nombre del autor: ");
                    String autor = sc.nextLine();
                    System.out.print("contenido de la publicacion: ");
                    String contenido = sc.nextLine();
                    miPost = new Publicacion(autor, contenido);
                    System.out.println("publicacion creada");
                    break;
                case 2:
                    if (miPost != null) {
                        System.out.print("tu nombre: ");
                        String autorCom = sc.nextLine();
                        System.out.print("tu comentario: ");
                        String texto = sc.nextLine();
                        miPost.agregarComentario(texto, autorCom);
                        System.out.println("comentario registrado");
                    } else {
                        System.out.println("primero debes crear una publicacion");
                    }
                    break;
                case 3:
                    if (miPost != null) {
                        miPost.mostrarPublicacion();
                    } else {
                        System.out.println("no hay publicaciones para mostrar");
                    }
                    break;
                case 0:
                    System.out.println("cerrando la aplicacion");
                    salir = true;
                    break;
                default:
                    System.out.println("opcion no valida");
            }
        } while (!salir);

        sc.close();
    }
}