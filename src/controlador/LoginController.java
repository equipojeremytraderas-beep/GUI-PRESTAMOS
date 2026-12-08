package controlador;

import javax.swing.JOptionPane;
import vista.LoginView;
import vista.PrincipalView;

public class LoginController {
    private LoginView vista;

    public LoginController(LoginView vista) {
        this.vista = vista;
        vista.btnIngresar.addActionListener(e -> validar());
    }

    private void validar() {
        String usuario = vista.txtUsuario.getText();
        String clave = new String(vista.txtClave.getPassword());

        if (usuario.equals("Admin1") && clave.equals("Empresa1")) {
            PrincipalView principal = new PrincipalView();
            new ClienteController(principal);
            principal.setVisible(true);
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(
                vista,
                "Datos incorrectos, intente nuevamente",
                "Error de autenticación",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
