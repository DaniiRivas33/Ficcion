/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author danie
 */
/**
 * Interfaz para objetos que poseen un ID.
 */
public interface Identificable {

    /**
     * Muestra el ID del objeto por pantalla.
     * No tiene parámetros ni valor de retorno.
     */
    default void mostrarID() {
        System.out.println("ID: " + getId());
    }

    /**
     * Devuelve el ID del objeto.
     *
     * @return El ID del objeto.
     */
    int getId();
}
