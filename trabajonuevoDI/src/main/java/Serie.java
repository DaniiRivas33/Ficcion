/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */


/**
 * Serie
 */
public class Serie extends Titulo {

    private int numTemporadas;
    private int[] capitulosPorTemporada;
    private int[] duracionEpisodios;
    private String rutaImagen;

    private int duracionTotal;

    public Serie(int id, String nombre, int numTemporadas,
                 int[] capitulosPorTemporada, int[] duracionEpisodios,
                 String rutaImagen, int duracionTotal) {

        super(id, nombre);
        this.numTemporadas = numTemporadas;
        this.capitulosPorTemporada = capitulosPorTemporada;
        this.duracionEpisodios = duracionEpisodios;
        this.rutaImagen = rutaImagen;
        this.duracionTotal = duracionTotal;
    }

    public int getNumTemporadas() { return numTemporadas; }
    public String getRutaImagen() { return rutaImagen; }
    public int getDuracionTotal() { return duracionTotal; }

    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }
    public void setDuracionTotal(int duracionTotal) { this.duracionTotal = duracionTotal; }

    @Override
    public String toString() {
        return getNombre();
    }

    /**
     * @return lista de series
     */
    public static java.util.ArrayList<Serie> getSeriesDemo() {
        java.util.ArrayList<Serie> lista = new java.util.ArrayList<>();

        lista.add(new Serie(1, "Breaking Bad", 5,new int[]{7,13,13,13,16},new int[]{47,48,49,50,52},"/Imagenes/br.jpg",3100));

        lista.add(new Serie( 2, "La Casa de Papel", 5,new int[]{13,9,10,8,10}, new int[]{45,47,49,50,48}, "",2400));

        lista.add(new Serie(3, "Cyberpunk:Edgerunners", 1,new int[]{12},new int[]{20},"",24));

        lista.add(new Serie(4, "Dark", 3,new int[]{10,8,8},new int[]{53,55,60},"",1350));

        lista.add(new Serie(5, "Stranger Things", 5,new int[]{8,9,8,9,4},new int[]{50,51,49,52,56},"",1900));

        return lista;
    }
}
