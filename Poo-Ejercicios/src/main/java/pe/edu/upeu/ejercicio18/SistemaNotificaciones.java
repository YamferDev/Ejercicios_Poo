package pe.edu.upeu.ejercicio18;

import java.util.ArrayList;
import java.util.Scanner;

class Notificacion {
    protected String destinatario;
    protected String mensaje;

    public Notificacion(String destinatario, String mensaje) {
        this.destinatario = destinatario;
        this.mensaje = mensaje;
    }

    public void enviar() {
        System.out.println("enviando notificacion a " + destinatario);
    }
}

class NotifEmail extends Notificacion {
    private String asunto;

    public NotifEmail(String destinatario, String mensaje, String asunto) {
        super(destinatario, mensaje);
        this.asunto = asunto;
    }

    @Override
    public void enviar() {
        System.out.println("email enviado a " + destinatario + " | asunto: " + asunto + " | mensaje: " + mensaje);
    }
}

class NotifSMS extends Notificacion {
    private String numTelefono;

    public NotifSMS(String destinatario, String mensaje, String numTelefono) {
        super(destinatario, mensaje);
        this.numTelefono = numTelefono;
    }

    @Override
    public void enviar() {
        System.out.println("sms enviado al numero " + numTelefono + " (" + destinatario + ") | mensaje: " + mensaje);
    }
}

class NotifPush extends Notificacion {
    private String icono;

    public NotifPush(String destinatario, String mensaje, String icono) {
        super(destinatario, mensaje);
        this.icono = icono;
    }

    @Override
    public void enviar() {
        System.out.println("push [" + icono + "] a " + destinatario + " | mensaje: " + mensaje);
    }
}

public class SistemaNotificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Notificacion> bandeja = new ArrayList<>();
        boolean salir = false;

        do {
            System.out.println("\n--- sistema de notificaciones ---");
            System.out.println("1. crear notificacion por email");
            System.out.println("2. crear notificacion por sms");
            System.out.println("3. crear notificacion push");
            System.out.println("4. enviar todas las notificaciones pendientes");
            System.out.println("0. salir");
            System.out.print("seleccione una opcion: ");
            int opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("destinatario: ");
                    String destE = sc.nextLine();
                    System.out.print("mensaje: ");
                    String msjE = sc.nextLine();
                    System.out.print("asunto: ");
                    String asunto = sc.nextLine();
                    bandeja.add(new NotifEmail(destE, msjE, asunto));
                    System.out.println("email agregado a la bandeja");
                    break;
                case 2:
                    System.out.print("destinatario: ");
                    String destS = sc.nextLine();
                    System.out.print("mensaje: ");
                    String msjS = sc.nextLine();
                    System.out.print("numero de telefono: ");
                    String tel = sc.nextLine();
                    bandeja.add(new NotifSMS(destS, msjS, tel));
                    System.out.println("sms agregado a la bandeja");
                    break;
                case 3:
                    System.out.print("destinatario: ");
                    String destP = sc.nextLine();
                    System.out.print("mensaje: ");
                    String msjP = sc.nextLine();
                    System.out.print("nombre del icono: ");
                    String icono = sc.nextLine();
                    bandeja.add(new NotifPush(destP, msjP, icono));
                    System.out.println("push agregado a la bandeja");
                    break;
                case 4:
                    if (bandeja.isEmpty()) {
                        System.out.println("no hay notificaciones pendientes");
                    } else {
                        System.out.println("\n--- procesando envios ---");
                        for (int i = 0; i < bandeja.size(); i++) {
                            bandeja.get(i).enviar();
                        }
                        bandeja.clear();
                        System.out.println("todas las notificaciones fueron enviadas");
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