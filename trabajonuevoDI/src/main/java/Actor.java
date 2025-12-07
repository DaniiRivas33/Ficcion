/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */

public class Actor extends Persona {

    /** Ruta de la imagen del actor */
    private String rutaImagen;

    /**
     * Constructor
     *
     * @param id Identificador único.
     * @param nombre Nombre del actor.
     * @param edad Edad del actor.
     * @param rutaImagen Ruta de la imagen.
     */
    public Actor(int id, String nombre, int edad, String rutaImagen) {
        super(id, nombre, edad);
        this.rutaImagen = rutaImagen;
    }

    /** @return Ruta imagen. */
    public String getRutaImagen() { return rutaImagen; }

    /**
     *
     * @param rutaImagen Nueva ruta.
     */
    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    /** Muestra los datos del actor. */
    public void mostrarDatos() {
        System.out.println("Actor: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Edad: " + edad);
        System.out.println("Imagen: " + rutaImagen);
    }
}
