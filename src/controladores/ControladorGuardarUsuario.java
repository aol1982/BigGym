package controladores;

import Modelo.ClientesPOO;
import Modelo.ConsultasClientes;
import Modelo.ConsultasUsuarios;
import Modelo.UsuariosPOO;
import Vistas.UsuarioFormDialog;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;

public class ControladorGuardarUsuario implements ActionListener {

    private UsuarioFormDialog vista;
    private ConsultasUsuarios consultas;
    private ConsultasClientes consultasClientes;

    public ControladorGuardarUsuario(UsuarioFormDialog vista) {

        this.vista = vista;
        this.consultas = new ConsultasUsuarios();
        this.consultasClientes = new ConsultasClientes();

        vista.btnGuardar.addActionListener(this);
        vista.btnCancelar.addActionListener(this);
        vista.cmbRol.addActionListener(e ->
                vista.mostrarSelectorCliente(vista.cmbRol.getSelectedIndex() == 2));
        cargarClientes();
        vista.mostrarSelectorCliente(vista.cmbRol.getSelectedIndex() == 2);

    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnGuardar) {
            guardarUsuario();
        }

        if (e.getSource() == vista.btnCancelar) {
            vista.dispose();
        }

    }

    private void guardarUsuario() {

        String nombreUsuario = vista.txtUsuario.getText().trim();
        if (nombreUsuario.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingrese el nombre de usuario.");
            vista.txtUsuario.setBackground(Color.red);
            return;
        }
        if (vista.txtContrasena.getPassword().length == 0) {
            JOptionPane.showMessageDialog(vista, "Ingrese una contraseña.");
            vista.txtContrasena.setBackground(Color.red);
            return;
        }
        if (vista.cmbRol.getSelectedIndex() == -1) {
            JOptionPane.showMessageDialog(vista, "Seleccione un rol.");
            return;
        }

        ClientesPOO cliente = null;
        if (vista.cmbRol.getSelectedIndex() == 2) {
            Object seleccionado = vista.cmbCliente.getSelectedItem();
            if (!(seleccionado instanceof ClientesPOO)) {
                JOptionPane.showMessageDialog(
                        vista,
                        vista.cmbCliente.getItemCount() <= 1
                                ? "No hay clientes activos sin usuario asociado."
                                : "Seleccione un cliente activo que aún no tenga usuario."
                );
                return;
            }
            cliente = (ClientesPOO) seleccionado;
        }

        UsuariosPOO usuario = new UsuariosPOO();
        usuario.setUsuario(nombreUsuario);
        usuario.setContrasenia(
                new String(vista.txtContrasena.getPassword())
        );
        switch (vista.cmbRol.getSelectedIndex()) {
            case 0 -> usuario.setRol_id(1);
            case 1 -> usuario.setRol_id(2);
            case 2 -> usuario.setRol_id(3);
            default -> {
                JOptionPane.showMessageDialog(vista, "Seleccione un rol.");
                return;
            }
        }
        usuario.setEstado(vista.cmbEstado.getSelectedItem().toString());

        Integer clienteId = cliente == null
                ? null : cliente.getCliente_id();
        if (consultas.crearUsuario(usuario, clienteId)) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Usuario guardado correctamente."
            );
            vista.dispose();
        } else {
            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudo guardar el usuario. Verifique que el nombre "
                    + "no esté repetido y que el cliente siga disponible."
            );
        }
    }

    private void cargarClientes() {
        DefaultComboBoxModel<ClientesPOO> modelo =
                new DefaultComboBoxModel<>();
        modelo.addElement(null);
        for (ClientesPOO cliente :
                consultasClientes.leerClientesSinUsuario()) {
            modelo.addElement(cliente);
        }
        vista.cmbCliente.setModel(modelo);
        vista.cmbCliente.setSelectedIndex(0);
    }

}
