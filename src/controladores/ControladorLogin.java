package controladores;

import Modelo.ConsultasUsuarios;
import Modelo.Sesion;
import Modelo.UsuariosPOO;
import Vistas.Login;
import Vistas.Principal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import biggym.BigGym;

public class ControladorLogin implements ActionListener {

    private Login formLogin;
    private ConsultasUsuarios conBD;
    private UsuariosPOO Usuarios;
    private Principal formPrincipal;

    public ControladorLogin(Login formLogin, ConsultasUsuarios conBD, Principal formPrincipal) {
        this.formLogin = formLogin;
        this.conBD = conBD;
        this.formPrincipal = formPrincipal;
        this.Usuarios = new UsuariosPOO();

        this.formLogin.btnLogin.addActionListener(this);
    }

    private void iniciarSesion() {
        String usuario = formLogin.getJtfLoginUsuario().getText().trim();
        String contrasena = new String(formLogin.getJpfLoginContrasena().getPassword());
        if (usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(formLogin, "Debe ingresar usuario y contraseña", "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        UsuariosPOO usuarioLogueado = conBD.iniciarsesion(usuario, contrasena);

        if (usuarioLogueado != null) {
            Sesion.setUsuario_id(usuarioLogueado.getUsuario_id());

            Sesion.setRol_id(usuarioLogueado.getRol_id()
            );
            Sesion.setUsuario(usuarioLogueado.getUsuario());
            Sesion.setCliente_id(null);
            Sesion.setCaja_id(0);
            JOptionPane.showMessageDialog(formLogin, "Bienvenido " + usuarioLogueado.getUsuario(), "Acceso correcto", JOptionPane.INFORMATION_MESSAGE);

            BigGym.iniciarSistema(
                    usuarioLogueado.getUsuario(),
                    usuarioLogueado.getRol_id());
        } else {

            JOptionPane.showMessageDialog(formLogin, "Usuario o contraseña incorrectos", "Error de acceso", JOptionPane.ERROR_MESSAGE);
            formLogin.getJpfLoginContrasena().setText("");
            formLogin.getJpfLoginContrasena().requestFocus();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == formLogin.btnLogin) {
            iniciarSesion();
        }
    }
}
