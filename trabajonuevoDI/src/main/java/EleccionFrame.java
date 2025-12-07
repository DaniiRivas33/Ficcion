/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author danie
 */
import javax.swing.*;
import java.awt.*;


/**
 * JFrame para elegir entre pelis o series
 */


public class EleccionFrame extends JFrame {

    private JButton botonPeliculas;
    private JButton botonSeries;

    public EleccionFrame() {
        setTitle("Elige Películas o Series");
        setSize(400, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        botonPeliculas = new JButton("Películas");
        botonSeries = new JButton("Series");

        add(botonPeliculas);
        add(botonSeries);

        botonPeliculas.addActionListener(e -> abrir("peliculas"));
        botonSeries.addActionListener(e -> abrir("series"));
    }

    private void abrir(String tipo) {
        if (tipo.equals("peliculas")) {
            new JframePelis().setVisible(true);
        } else if (tipo.equals("series")) {
            new JframeSerie().setVisible(true);
        }
        this.dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new EleccionFrame().setVisible(true);
        });
    }
}
