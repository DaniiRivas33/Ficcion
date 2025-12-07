/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */

/**
 * <h1>Clase Persona</h1>
 */
/**
 * Representa una persona con nombre y edad.
 */
public class Persona {

    protected int id;
    protected String nombre;
    protected int edad;

    /**
     * Constructor de la clase Persona.
     *
     * @param id id
     * @param nombre Nombre 
     * @param edad Edad
     */
    public Persona(int id, String nombre, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }

   
    public int getId() { return id; }

    
    public void setId(int id) { this.id = id; }

    
    public String getNombre() { return nombre; }

    
    public void setNombre(String nombre) { this.nombre = nombre; }

    
    public int getEdad() { return edad; }

   
    public void setEdad(int edad) { this.edad = edad; }
}
