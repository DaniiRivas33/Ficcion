/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;

/**
 * <h1>Botón Personalizado</h1>
 * <p>
 * boton para el login
 * </p>
 */
public class BotonPersonalizado extends JButton {

    /**
     *
     * @param texto Texto que se mostrará en el botón.
     */
    public BotonPersonalizado(String texto) {
        super(texto);
        estil();
    }

    /**
     *
     * @return color fondo
     */
    public Color negro() {
        return new Color(0, 0, 0);
    }

    /**
     * 
     *
     *@return Color del texto
     */
    public Color blanco() {
        return Color.WHITE;
    }

    /**
     *  estilo
     * 
     */
    private void estil() {
        this.setBackground(negro());
        this.setForeground(blanco());
        this.setFont(new Font("Arial", Font.BOLD, 14));
        this.setFocusPainted(false);
    }
}
