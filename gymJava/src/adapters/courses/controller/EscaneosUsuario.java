package adapters.courses.controller;
import domain.entities.courses.Curso;
import domain.entities.users.Instructor;
import domain.entities.users.Suscriptor;
import domain.entities.users.Usuario;

import java.util.Scanner;

public class EscaneosUsuario {

    public static final Scanner sc = new Scanner(System.in);

    private static Usuario scanUser(){
        System.out.println("Ingrese el nombre: \t");
        String nombre = sc.next();
        System.out.println("Ingrese los apellidos: \t");
        String apellidos = sc.next();
        System.out.println("Ingrese un contacto: \t");
        String contacto = sc.next();
        return new Usuario(nombre, apellidos, 0, contacto);
    }

    public static Suscriptor scanSubscriber(){
        Usuario user = scanUser();
        System.out.println("Ingrese el tipo de suscripción: \t");
        String subscriptionType = sc.next();
        return new Suscriptor(user.getNombre(), user.getApellidos(), 0, user.getContacto(), subscriptionType, 0);
    }

    public static Suscriptor scanSubscriberBD(){
        System.out.println("=== CREAR SUSCRIPTOR (BASE DE DATOS) ===");
        System.out.println("Ingrese el nombre: ");
        String nombre = sc.next();
        System.out.println("Ingrese los apellidos: ");
        String apellidos = sc.next();
        System.out.println("Ingrese el contacto: ");
        String contacto = sc.next();
        System.out.println("Ingrese el nivel de membresía (1-5): ");
        int membershipLvl = sc.nextInt();

        int membershipId = membershipLvl;

        Suscriptor subscriber = new Suscriptor(nombre, apellidos, 0, contacto, "subscription", membershipId);
        subscriber.setMembershipLvl(membershipLvl);
        return subscriber;
    }

    public static Suscriptor updateSubscriber(Suscriptor subscriber){
        System.out.println("=== ACTUALIZAR SUSCRIPTOR ===");
        System.out.println("Datos actuales: " + subscriber);

        System.out.println("Nuevo nombre (actual: " + subscriber.getNombre() + ") - Enter para mantener: ");
        sc.nextLine(); // Limpiar buffer
        String nombre = sc.nextLine();
        if (!nombre.trim().isEmpty()) {
            subscriber.setNombre(nombre);
        }

        System.out.println("Nuevos apellidos (actual: " + subscriber.getApellidos() + ") - Enter para mantener: ");
        String apellidos = sc.nextLine();
        if (!apellidos.trim().isEmpty()) {
            subscriber.setApellidos(apellidos);
        }

        System.out.println("Nuevo contacto (actual: " + subscriber.getContacto() + ") - Enter para mantener: ");
        String contacto = sc.nextLine();
        if (!contacto.trim().isEmpty()) {
            subscriber.setContacto(contacto);
        }

        System.out.println("Nuevo nivel de membresía (actual: " + subscriber.getMembershipLvl() + ") - Enter para mantener: ");
        String levelStr = sc.nextLine();
        if (!levelStr.trim().isEmpty()) {
            try {
                int newLevel = Integer.parseInt(levelStr);
                subscriber.setMembershipLvl(newLevel);
            } catch (NumberFormatException e) {
                System.out.println("Nivel no válido, se mantiene el actual.");
            }
        }

        return subscriber;
    }

    public static Curso scanCourse() {
        System.out.println("Ingrese el nombre del curso: ");
        String courseName = sc.next();
        System.out.println("Ingrese el período del curso: ");
        String coursePeriod = sc.next();
        System.out.println("Ingrese la descripción del curso: ");
        String courseDescription = sc.next();

        return new Curso(0, coursePeriod, courseName, courseDescription, null);
    }

    public static Instructor scanInstructor(){
        Usuario user = scanUser();
        return new Instructor(user.getNombre(), user.getApellidos(), 0, user.getContacto(), 0);
    }

}
