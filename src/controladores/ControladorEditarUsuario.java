package controladores;

import Modelo.ConsultasUsuarios;
import Modelo.UsuariosPOO;
import Vistas.UsuarioEditarDialog;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;

public class ControladorEditarUsuario implements ActionListener {

    private UsuarioEditarDialog vista;
    private ConsultasUsuarios consultas;
    private UsuariosPOO usuario;

    public ControladorEditarUsuario(UsuarioEditarDialog vista, UsuariosPOO usuario) {

        this.vista = vista;
        this.usuario = usuario;
        this.consultas = new ConsultasUsuarios();

        vista.btnGuardar.addActionListener(this);
        vista.btnCancelar.addActionListener(this);

        cargarDatos();
    }

    private void cargarDatos() {

        vista.txtUsuario.setText(usuario.getUsuario());
        vista.txtContrasena.setText("");

        switch (usuario.getRol_id()) {

            case 1:
                vista.cmbRol.setSelectedIndex(0);
                break;

            case 2:
                vista.cmbRol.setSelectedIndex(1);
                break;

            case 3:
                vista.cmbRol.setSelectedIndex(2);
                break;
        }

        vista.cmbEstado.setSelectedItem(usuario.getEstado());

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnGuardar) {
            editarUsuario();
        }

        if (e.getSource() == vista.btnCancelar) {
            vista.dispose();
        }

    }

    private void editarUsuario() {

        if (vista.txtUsuario.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(vista, "LLENE EL CAMPO DE USUARIO");
            vista.txtUsuario.setBackground(Color.red);
            return;
        }

        if (vista.cmbRol.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un rol");
            return;
        }

        usuario.setUsuario(vista.txtUsuario.getText().trim());
        usuario.setContrasenia(new String(vista.txtContrasena.getPassword()));

        switch (vista.cmbRol.getSelectedIndex()) {

            case 0:
                usuario.setRol_id(1);
                break;

            case 1:
                usuario.setRol_id(2);
                break;

            case 2:
                usuario.setRol_id(3);
                break;
        }

        usuario.setEstado(vista.cmbEstado.getSelectedItem().toString());
        if (consultas.modificarUsuario(usuario)) {
            JOptionPane.showMessageDialog(vista, "Usuario actualizado correctamente.");
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(vista, "No se pudo actualizar el usuario.");
        }
    }

}
