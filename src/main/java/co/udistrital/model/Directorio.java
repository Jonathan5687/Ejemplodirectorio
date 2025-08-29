package co.udistrital.model;

public class Directorio {
    private Persona[] listaContactos;
    private int tamano;
    private int ocupado;

    public Directorio() {
        this.tamano = 10;
        this.listaContactos = new Persona[this.tamano];
        this.ocupado = 0;
    }

    public boolean agregarContacto(Persona nuevaPersona) {
        if (ocupado < tamano) {
            listaContactos[ocupado] = nuevaPersona;
            ocupado++;
            return true;
        } else {
            System.out.println("El directorio está lleno. No se puede agregar más contactos.");
            return false;
        }
    }

    public boolean eliminarContacto(String nombre) {
        for (int i = 0; i < ocupado; i++) {
            if (listaContactos[i].getNombre().equalsIgnoreCase(nombre)) {
                for (int j = i; j < ocupado - 1; j++) {
                    listaContactos[j] = listaContactos[j + 1];
                }
                listaContactos[ocupado - 1] = null;
                ocupado--;
                return true;
            }
        }
        System.out.println("No se encontró un contacto con el nombre '" + nombre + "'.");
        return false;
    }

    public boolean editarContacto(String nombreOriginal, Persona contactoActualizado) {
        for (int i = 0; i < ocupado; i++) {
            if (listaContactos[i].getNombre().equalsIgnoreCase(nombreOriginal)) {
                listaContactos[i] = contactoActualizado;
                return true;
            }
        }
        System.out.println("No se encontró un contacto con el nombre '" + nombreOriginal + "'.");
        return false;
    }
}
