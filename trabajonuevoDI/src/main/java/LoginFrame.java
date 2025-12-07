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
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;

    /**
     * JFrame de login
     * la contraseña es 1234 y el usuario dani
     */
    public class LoginFrame extends JFrame {

        private JTextField usuarioField;
        private JPasswordField passwordField;
        private BotonPersonalizado botonLogin;

        /**
         * Constructor
         */
        public LoginFrame() {
            setTitle("Iniciar Sesión");
            setSize(350, 200);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLocationRelativeTo(null);
            setLayout(new GridLayout(3, 2, 10, 10));

            JLabel usuarioLabel = new JLabel("Usuario:");
            usuarioField = new JTextField();

            JLabel passwordLabel = new JLabel("Contraseña:");
            passwordField = new JPasswordField();

            botonLogin = new BotonPersonalizado("Ingresar");

            add(usuarioLabel);
            add(usuarioField);
            add(passwordLabel);
            add(passwordField);
            add(new JLabel()); 
            add(botonLogin);

            botonLogin.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    verificarLogin();
                }
            });
        }
    /**         
    *<h1>Verifica si el usuario y la contraseña son correctos
    *<p>Contraseña: 1234</p>
    *<p>Usuario: dani</p></h1>
    */
        private void verificarLogin() {
            String usuario = usuarioField.getText();
            String contraseña = new String(passwordField.getPassword());

            if (usuario.equals("dani") && contraseña.equals("1234")) {
                EleccionFrame eleccion = new EleccionFrame();
                eleccion.setVisible(true);
                this.setVisible(false); 
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        /**
         * inicio
         */
        public static void iniciar() {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
        }
}
