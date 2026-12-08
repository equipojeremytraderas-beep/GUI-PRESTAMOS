package vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class LoginView extends JFrame {
    public JTextField txtUsuario;
    public JPasswordField txtClave;
    public JButton btnIngresar;

    public LoginView() {
        setTitle("PRÉSTAMOS EMPRESA");
        setSize(350, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.BLUE);

        JLabel lblTitulo = new JLabel("PRÉSTAMOS EMPRESA");
        lblTitulo.setBounds(70, 20, 250, 30);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setForeground(Color.YELLOW);
        add(lblTitulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30, 70, 80, 30);
        lblUsuario.setForeground(Color.WHITE);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(110, 75, 150, 25);
        txtUsuario.setBackground(Color.WHITE);
        txtUsuario.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        add(txtUsuario);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(30, 110, 80, 30);
        lblPassword.setForeground(Color.WHITE);
        add(lblPassword);

        txtClave = new JPasswordField();
        txtClave.setBounds(110, 115, 150, 25);
        txtClave.setBackground(Color.WHITE);
        txtClave.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        add(txtClave);

        btnIngresar = new JButton("Ingresar");
        btnIngresar.setBounds(110, 155, 100, 30);
        btnIngresar.setBackground(Color.YELLOW);
        btnIngresar.setForeground(Color.BLACK);
        add(btnIngresar);
    }
}
