package vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class PrincipalView extends JFrame {
    public JButton btnQuienes;
    public JButton btnRegistro;
    public JButton btnCerrar;

    public JPanel panelQuienes;
    public JButton btnVideo;

    public JPanel panelRegistro;
    public JTextField txtNombre;
    public JTextField txtFecha;
    public JTextField txtProfesion;
    public JTextField txtSalario1;
    public JTextField txtSalario2;
    public JTextField txtSalario3;
    public JButton btnGuardar;
    public JLabel lblPromedio;
    public JLabel lblResultado;

    public PrincipalView() {
        setTitle("PRÉSTAMOS EMPRESA");
        setSize(600, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(Color.BLUE);

        JLabel lblLogo = new JLabel("PRÉSTAMOS EMPRESA");
        lblLogo.setBounds(190, 5, 300, 35);
        lblLogo.setFont(new Font("Arial", Font.BOLD, 20));
        lblLogo.setForeground(Color.YELLOW);
        add(lblLogo);

        btnQuienes = new JButton("Quiénes somos");
        btnQuienes.setBounds(20, 50, 170, 30);
        btnQuienes.setBackground(Color.YELLOW);
        btnQuienes.setForeground(Color.BLACK);
        add(btnQuienes);

        btnRegistro = new JButton("Registro de clientes");
        btnRegistro.setBounds(210, 50, 170, 30);
        btnRegistro.setBackground(Color.YELLOW);
        btnRegistro.setForeground(Color.BLACK);
        add(btnRegistro);

        btnCerrar = new JButton("Cerrar sesión");
        btnCerrar.setBounds(400, 50, 170, 30);
        btnCerrar.setBackground(Color.YELLOW);
        btnCerrar.setForeground(Color.BLACK);
        add(btnCerrar);

        panelQuienes = new JPanel();
        panelQuienes.setLayout(null);
        panelQuienes.setBounds(0, 90, 600, 380);
        panelQuienes.setBackground(Color.BLUE);
        add(panelQuienes);

        JLabel lblMision = new JLabel("Misión: Brindar préstamos de dinero de forma rápida y segura.");
        lblMision.setBounds(30, 40, 540, 25);
        lblMision.setForeground(Color.WHITE);
        panelQuienes.add(lblMision);

        JLabel lblVision = new JLabel("Visión: Ser la empresa de préstamos virtual más confiable del país.");
        lblVision.setBounds(30, 90, 540, 25);
        lblVision.setForeground(Color.WHITE);
        panelQuienes.add(lblVision);

        btnVideo = new JButton("Ver video corporativo");
        btnVideo.setBounds(190, 150, 200, 35);
        btnVideo.setBackground(Color.YELLOW);
        btnVideo.setForeground(Color.BLACK);
        panelQuienes.add(btnVideo);

        panelRegistro = new JPanel();
        panelRegistro.setLayout(null);
        panelRegistro.setBounds(0, 90, 600, 380);
        panelRegistro.setBackground(Color.BLUE);
        panelRegistro.setVisible(false);
        add(panelRegistro);

        JLabel lblNombre = new JLabel("Primer nombre:");
        lblNombre.setBounds(30, 20, 150, 25);
        lblNombre.setForeground(Color.WHITE);
        panelRegistro.add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(190, 20, 250, 25);
        txtNombre.setBackground(Color.WHITE);
        txtNombre.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        panelRegistro.add(txtNombre);

        JLabel lblFecha = new JLabel("Nacimiento (dd/mm/aaaa):");
        lblFecha.setBounds(30, 60, 160, 25);
        lblFecha.setForeground(Color.WHITE);
        panelRegistro.add(lblFecha);

        txtFecha = new JTextField();
        txtFecha.setBounds(190, 60, 250, 25);
        txtFecha.setBackground(Color.WHITE);
        txtFecha.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        panelRegistro.add(txtFecha);

        JLabel lblProfesion = new JLabel("Profesión:");
        lblProfesion.setBounds(30, 100, 150, 25);
        lblProfesion.setForeground(Color.WHITE);
        panelRegistro.add(lblProfesion);

        txtProfesion = new JTextField();
        txtProfesion.setBounds(190, 100, 250, 25);
        txtProfesion.setBackground(Color.WHITE);
        txtProfesion.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        panelRegistro.add(txtProfesion);

        JLabel lblSalario1 = new JLabel("Salario 1 (COP):");
        lblSalario1.setBounds(30, 140, 150, 25);
        lblSalario1.setForeground(Color.WHITE);
        panelRegistro.add(lblSalario1);

        txtSalario1 = new JTextField();
        txtSalario1.setBounds(190, 140, 250, 25);
        txtSalario1.setBackground(Color.WHITE);
        txtSalario1.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        panelRegistro.add(txtSalario1);

        JLabel lblSalario2 = new JLabel("Salario 2 (COP):");
        lblSalario2.setBounds(30, 180, 150, 25);
        lblSalario2.setForeground(Color.WHITE);
        panelRegistro.add(lblSalario2);

        txtSalario2 = new JTextField();
        txtSalario2.setBounds(190, 180, 250, 25);
        txtSalario2.setBackground(Color.WHITE);
        txtSalario2.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        panelRegistro.add(txtSalario2);

        JLabel lblSalario3 = new JLabel("Salario 3 (COP):");
        lblSalario3.setBounds(30, 220, 150, 25);
        lblSalario3.setForeground(Color.WHITE);
        panelRegistro.add(lblSalario3);

        txtSalario3 = new JTextField();
        txtSalario3.setBounds(190, 220, 250, 25);
        txtSalario3.setBackground(Color.WHITE);
        txtSalario3.setBorder(BorderFactory.createLineBorder(Color.YELLOW));
        panelRegistro.add(txtSalario3);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(190, 265, 120, 35);
        btnGuardar.setBackground(Color.YELLOW);
        btnGuardar.setForeground(Color.BLACK);
        panelRegistro.add(btnGuardar);

        lblPromedio = new JLabel("Promedio de salarios:");
        lblPromedio.setBounds(30, 320, 500, 25);
        lblPromedio.setForeground(Color.WHITE);
        panelRegistro.add(lblPromedio);

        lblResultado = new JLabel("Resultado:");
        lblResultado.setBounds(30, 350, 500, 25);
        lblResultado.setForeground(Color.YELLOW);
        panelRegistro.add(lblResultado);
    }
}
