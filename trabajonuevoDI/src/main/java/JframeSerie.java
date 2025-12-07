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

public class JframeSerie extends JFrame {

    private JList<Serie> listaSeries;
    private DefaultListModel<Serie> modeloLista;
    private JLabel lblTemporadas;
    private JLabel lblDuracionTotal;
    private JLabel lblImagen;
    private JButton btnFavorito; // Botón para agregar a favoritos
    private ArrayList<Serie> favoritos; // Lista que almacena favoritos

    public JframeSerie() {
        setTitle("Listado de Series");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        favoritos = new ArrayList<>();

        modeloLista = new DefaultListModel<>();
        ArrayList<Serie> series = Serie.getSeriesDemo();
        for (Serie s : series) {
            modeloLista.addElement(s);
        }

        listaSeries = new JList<>(modeloLista);
        listaSeries.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        listaSeries.addListSelectionListener(e -> Detalles(listaSeries.getSelectedValue()));

        JScrollPane scrollPane = new JScrollPane(listaSeries);
        add(scrollPane, BorderLayout.WEST);

        JPanel panelDetalles = new JPanel();
        panelDetalles.setLayout(new BoxLayout(panelDetalles, BoxLayout.Y_AXIS));
        lblTemporadas = new JLabel("Temporadas: ");
        lblDuracionTotal = new JLabel("Duración total: ");
        lblImagen = new JLabel();
        panelDetalles.add(lblTemporadas);
        panelDetalles.add(lblDuracionTotal);
        panelDetalles.add(Box.createRigidArea(new Dimension(0,10)));

        btnFavorito = new JButton("Añadir a favoritos");
        btnFavorito.addActionListener(e -> Favoritos(listaSeries.getSelectedValue()));
        panelDetalles.add(btnFavorito);

        panelDetalles.add(lblImagen);
        add(panelDetalles, BorderLayout.CENTER);
    }

    /**
     *enseña la duracion y las temporadas de la serie
     */
    private void Detalles(Serie s) {
        if (s != null) {
            lblTemporadas.setText("Temporadas: " + s.getNumTemporadas());
            lblDuracionTotal.setText("Duración total: " + s.getDuracionTotal() + " min");

            if (!s.getRutaImagen().isEmpty()) {
                ImageIcon icon = new ImageIcon(s.getRutaImagen());
                Image img = icon.getImage().getScaledInstance(200, 300, Image.SCALE_SMOOTH);
                lblImagen.setIcon(new ImageIcon(img));
            } else {
                lblImagen.setIcon(null);
            }
        } else {
            lblTemporadas.setText("Temporadas: ");
            lblDuracionTotal.setText("Duración total: ");
            lblImagen.setIcon(null);
        }
    }

    /**
     * añadir favoritos
     */
    private void Favoritos(Serie s) {
        if (s != null && !favoritos.contains(s)) {
            favoritos.add(s);
            JOptionPane.showMessageDialog(this, s.getNombre() + " añadido a favoritos!");
        } else if (s != null) {
            JOptionPane.showMessageDialog(this, s.getNombre() + " ya está en favoritos.");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new JframeSerie().setVisible(true);
        });
    }
}
