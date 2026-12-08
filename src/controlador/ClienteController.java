package controlador;

import java.awt.Desktop;
import java.net.URI;
import java.time.LocalDate;
import java.time.Period;
import javax.swing.JOptionPane;
import modelo.BaseClientes;
import vista.LoginView;
import vista.PrincipalView;

public class ClienteController {
    private PrincipalView vista;
    private BaseClientes base = new BaseClientes();

    public ClienteController(PrincipalView vista) {
        this.vista = vista;
        vista.btnQuienes.addActionListener(e -> mostrarQuienes());
        vista.btnRegistro.addActionListener(e -> mostrarRegistro());
        vista.btnCerrar.addActionListener(e -> cerrarSesion());
        vista.btnVideo.addActionListener(e -> abrirVideo());
        vista.btnGuardar.addActionListener(e -> guardar());
    }

    private void mostrarQuienes() {
        vista.panelRegistro.setVisible(false);
        vista.panelQuienes.setVisible(true);
    }

    private void mostrarRegistro() {
        vista.panelQuienes.setVisible(false);
        vista.panelRegistro.setVisible(true);
    }

    private void abrirVideo() {
        try {
            Desktop.getDesktop().browse(new URI("https://www.youtube.com/watch?v=BxJBqWqi3tM"));
        } catch (Exception error) {
            error.printStackTrace();
        }
    }

    private void guardar() {
        String nombre = vista.txtNombre.getText();
        String fecha = vista.txtFecha.getText();
        String profesion = vista.txtProfesion.getText();
        String s1 = vista.txtSalario1.getText();
        String s2 = vista.txtSalario2.getText();
        String s3 = vista.txtSalario3.getText();

        if (nombre.isEmpty() || fecha.isEmpty() || profesion.isEmpty()
                || s1.isEmpty() || s2.isEmpty() || s3.isEmpty()) {
            JOptionPane.showMessageDialog(
                vista,
                "Por favor complete todos los campos",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!nombre.matches("[\\p{L}]+")) {
            JOptionPane.showMessageDialog(
                vista,
                "El nombre no puede contener números ni símbolos, solo letras",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!fecha.matches("\\d{2}/\\d{2}/\\d{4}")) {
            JOptionPane.showMessageDialog(
                vista,
                "La fecha debe tener el formato dd/mm/aaaa",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        int dia = Integer.parseInt(fecha.substring(0, 2));
        int mes = Integer.parseInt(fecha.substring(3, 5));
        int anio = Integer.parseInt(fecha.substring(6, 10));
        LocalDate nacimiento;
        try {
            nacimiento = LocalDate.of(anio, mes, dia);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(
                vista,
                "La fecha de nacimiento no es válida",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (anio < 1900 || nacimiento.isAfter(LocalDate.now())) {
            JOptionPane.showMessageDialog(
                vista,
                "La fecha de nacimiento no es válida",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (Period.between(nacimiento, LocalDate.now()).getYears() < 18) {
            JOptionPane.showMessageDialog(
                vista,
                "El cliente debe ser mayor de edad",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (s1.startsWith("-") || s2.startsWith("-") || s3.startsWith("-")) {
            JOptionPane.showMessageDialog(
                vista,
                "Los salarios no pueden ser negativos",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        if (!s1.matches("\\d+") || !s2.matches("\\d+") || !s3.matches("\\d+")) {
            JOptionPane.showMessageDialog(
                vista,
                "Los salarios solo pueden contener números",
                "Error de validación",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        double promedio = (Double.parseDouble(s1) + Double.parseDouble(s2) + Double.parseDouble(s3)) / 3;
        String resultado;
        if (promedio > 3000000) {
            resultado = "Préstamo aprobado";
        } else {
            resultado = "Préstamo rechazado";
        }

        if (base.guardar(nombre, fecha, profesion, resultado)) {
            vista.lblPromedio.setText("Promedio de salarios: $" + (long) promedio);
            vista.lblResultado.setText("Resultado: " + resultado);
            vista.txtNombre.setText("");
            vista.txtFecha.setText("");
            vista.txtProfesion.setText("");
            vista.txtSalario1.setText("");
            vista.txtSalario2.setText("");
            vista.txtSalario3.setText("");
        } else {
            JOptionPane.showMessageDialog(
                vista,
                "Los vectores están llenos",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void cerrarSesion() {
        LoginView login = new LoginView();
        new LoginController(login);
        login.setVisible(true);
        vista.dispose();
    }
}
