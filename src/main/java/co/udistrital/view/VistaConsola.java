package co.udistrital.view;

import java.util.Scanner;
import co.udistrital.model.Persona;

public class VistaConsola {

    private Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public int solicitarOpcion() {
        mostrarMenuPrincipal();
        int opcion = 0;
        try {
            opcion = scanner.nextInt();
        } catch (java.util.InputMismatchException e) {
            scanner.nextLine();
            return -1;
        }
        scanner.nextLine();
        return opcion;
    }

    public Persona solicitarDatosPersona() {
        mostrarMensaje("Ingrese los datos de la Persona");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Edad: ");
        int edad = 0;
        try {
            edad = scanner.nextInt();
        } catch (java.util.InputMismatchException e) {
            mostrarMensaje("Entrada no válida para la edad. Se asignará 0.");
        }
        scanner.nextLine();

        System.out.print("Pais de origen: ");
        String pais = scanner.nextLine();

        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();

        Persona p = new Persona();
        p.setNombre(nombre);
        p.setEdad(edad);
        p.setPaisOrigen(pais);
        p.setTelefono(telefono);
        return p;
    }

    public String solicitarNombre() {
        System.out.print("Ingrese el nombre del contacto: ");
        return scanner.nextLine();
    }
    
    private void mostrarMenuPrincipal() {
        mostrarMensaje("Menu");
        mostrarMensaje("1. Agregar contacto");
        mostrarMensaje("2. Eliminar contacto");
        mostrarMensaje("3. Editar contacto");
        mostrarMensaje("4. Mostrar todos los contactos");
        mostrarMensaje("5. Salir");
        System.out.print("Seleccione una opcion: ");
    }
}