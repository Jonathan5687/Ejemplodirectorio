package co.udistrital.controller;

import co.udistrital.model.Directorio;
import co.udistrital.model.Persona;
import co.udistrital.view.VistaConsola;

public class Controller {

    private Directorio directorio;
    private VistaConsola vista;

    public Controller() {
        this.directorio = new Directorio();
        this.vista = new VistaConsola();
    }

    public void iniciar() {
        int opcion;
        do {
            opcion = vista.solicitarOpcion();
            switch (opcion) {
                case 1:
                    agregarContacto();
                    break;
                case 2:
                    eliminarContacto();
                    break;
                case 3:
                    editarContacto();
                    break;
                case 4:
                    vista.mostrarMensaje("Saliendo del programa...");
                    break;
                default:
                    vista.mostrarMensaje("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 5);
    }

    private void agregarContacto() {
        vista.mostrarMensaje("\n Agregar Contacto");
        Persona nuevaPersona = vista.solicitarDatosPersona();
        if (directorio.agregarContacto(nuevaPersona)) {
            vista.mostrarMensaje("Contacto agregado.");
        } else {
            vista.mostrarMensaje("El directorio está lleno. No se pudo agregar el contacto.");
        }
    }

    private void eliminarContacto() {
        vista.mostrarMensaje("\n Eliminar Contacto");
        String nombre = vista.solicitarNombre();
        if (directorio.eliminarContacto(nombre)) {
            vista.mostrarMensaje("Contacto eliminado.");
        } else {
            vista.mostrarMensaje("El contacto no se pudo eliminar, verifique el nombre.");
        }
    }

    private void editarContacto() {
        vista.mostrarMensaje("\n Editar Contacto");
        String nombreOriginal = vista.solicitarNombre();
        vista.mostrarMensaje("Ingrese los nuevos datos para " + nombreOriginal + ":");
        Persona contactoActualizado = vista.solicitarDatosPersona();
        if (directorio.editarContacto(nombreOriginal, contactoActualizado)) {
            vista.mostrarMensaje("Contacto editado.");
        } else {
            vista.mostrarMensaje("El contacto no se pudo editar, verifique el nombre.");
        }
    }
}