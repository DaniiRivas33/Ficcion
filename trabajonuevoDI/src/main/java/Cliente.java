/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */

/**
 * cliente
 */
public class Cliente extends Persona {

    private TipoClientes tipoCliente;

    /** Ruta del avatar del cliente */
    private String rutaImagen;

    /**
     * Constructor del Cliente.
     *
     * @param id Identificador único.
     * @param nombre Nombre del cliente.
     * @param edad Edad del cliente.
     * @param tipoCliente Tipo cliente.
     * @param rutaImagen Ruta avatar.
     */
    public Cliente(int id, String nombre, int edad,
                   TipoClientes tipoCliente, String rutaImagen) {

        super(id, nombre, edad);
        this.tipoCliente = tipoCliente;
        this.rutaImagen = rutaImagen;
    }

    /** @return tipo de cliente. */
    public TipoClientes getTipoCliente() { return tipoCliente; }

    /**
     * nuevo cliente.
     *
     * @param tipoCliente Tipo nuevo.
     */
    public void setTipoCliente(TipoClientes tipoCliente) { this.tipoCliente = tipoCliente; }

    /** @return Ruta del avatar. */
    public String getRutaImagen() { return rutaImagen; }

    /**
     *
     * @param rutaImagen.
     */
    public void setRutaImagen(String rutaImagen) { this.rutaImagen = rutaImagen; }

    /** datos de cliente */
    public void mostrarDatos() {
        System.out.println("Cliente: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Edad: " + edad);
        System.out.println("Tipo: " + tipoCliente);
        System.out.println("Imagen: " + rutaImagen);
    }
}
