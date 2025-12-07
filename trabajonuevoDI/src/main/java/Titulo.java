/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */

/**
 * Titulo
 */
public class Titulo {

    protected int id;
    protected String nombre;

    /**
     * Constructor
     *
     * @param id
     * @param nombre
     */
    public Titulo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

   
    public int getId() { return id; }

    
    public void setId(int id) { this.id = id; }

    
    public String getNombre() { return nombre; }

   
    public void setNombre(String nombre) { this.nombre = nombre; }
}

