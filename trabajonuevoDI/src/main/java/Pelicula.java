/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */

/**
 * peliculas
 */
public class Pelicula extends Titulo {

    private int duracion;

    private String rutaImagen;

    public Pelicula(int id, String nombre, int duracion, String rutaImagen) {
        super(id, nombre);
        this.duracion = duracion;
        this.rutaImagen = rutaImagen;
    }

    public int getDuracion() { return duracion; }

    public void setDuracion(int duracion) { this.duracion = duracion; }

    public String getRutaImagen() { return rutaImagen; }

    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    public void mostrarDatos() {
        System.out.println("Película: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Duración: " + duracion + " min");
        System.out.println("Imagen: " + rutaImagen);
    }

    @Override
    public String toString() {
        return getNombre();
    }

    /**
     * @return lista pelis.
     */
    public static java.util.ArrayList<Pelicula> getPeliculasDemo() {
        java.util.ArrayList<Pelicula> lista = new java.util.ArrayList<>();
        lista.add(new Pelicula(1, "Five nights at freddys 2", 186, ""));
        lista.add(new Pelicula(2, "Superman", 194, ""));
        lista.add(new Pelicula(3, "Vengadores:Endgame", 182, ""));
        lista.add(new Pelicula(4, "Gladiator", 155, ""));
        lista.add(new Pelicula(5, "El Señor de los Anillos", 178, ""));
        return lista;
    }
}
