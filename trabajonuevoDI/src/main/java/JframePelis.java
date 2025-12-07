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
import java.util.ArrayList;

public class JframePelis extends JFrame {

    private JList<Pelicula> listaPeliculas;
    private DefaultListModel<Pelicula> modeloLista;
    private JLabel lblDuracion;
    private JLabel lblImagen;
    private JButton btnFavorito;
    private ArrayList<Pelicula> favoritos; 

    public JframePelis() {
        setTitle("Listado de Películas");
        setSize(400, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        favoritos = new ArrayList<>();

        modeloLista = new DefaultListModel<>();
        ArrayList<Pelicula> peliculas = Pelicula.getPeliculasDemo();
        for (Pelicula p : peliculas) {
            modeloLista.addElement(p);
        }

        listaPeliculas = new JList<>(modeloLista);
        listaPeliculas.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaPeliculas.addListSelectionListener(e -> Detalles(listaPeliculas.getSelectedValue()));

        JScrollPane scrollPane = new JScrollPane(listaPeliculas);
        add(scrollPane, BorderLayout.WEST);

        JPanel panelDetalles = new JPanel();
        panelDetalles.setLayout(new BoxLayout(panelDetalles, BoxLayout.Y_AXIS));
        lblDuracion = new JLabel("Duración: ");
        lblImagen = new JLabel();
        panelDetalles.add(lblDuracion);

        btnFavorito = new JButton("Añadir a favoritos");
        btnFavorito.addActionListener(e -> Favoritos(listaPeliculas.getSelectedValue()));
        panelDetalles.add(btnFavorito);

        panelDetalles.add(Box.createRigidArea(new Dimension(0,10))); // Espacio
        panelDetalles.add(lblImagen);
        add(panelDetalles, BorderLayout.CENTER);
    }

    /**
     * enseña duracion
     */
    private void Detalles(Pelicula p) {
        if (p != null) {
            lblDuracion.setText("Duración: " + p.getDuracion() + " min");

            if (!p.getRutaImagen().isEmpty()) {
                ImageIcon icon = new ImageIcon(p.getRutaImagen());
                Image img = icon.getImage().getScaledInstance(200, 300, Image.SCALE_SMOOTH);
                lblImagen.setIcon(new ImageIcon(img));
            } else {
                lblImagen.setIcon(null);
            }
        } else {
            lblDuracion.setText("Duración: ");
            lblImagen.setIcon(null);
        }
    }

    /**
     * agregar a favoritos
     */
    private void Favoritos(Pelicula p) {
        if (p != null && !favoritos.contains(p)) {
            favoritos.add(p);
            JOptionPane.showMessageDialog(this, p.getNombre() + " añadido a favoritos!");
        } else if (p != null) {
            JOptionPane.showMessageDialog(this, p.getNombre() + " ya está en favoritos.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new JframePelis().setVisible(true);
        });
    }
}
