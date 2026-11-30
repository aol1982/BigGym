package controladores;

import Modelo.ConsultasUsuarios;
import Modelo.UsuariosPOO;
import Vistas.UsuarioEditarDialog;
import Vistas.UsuarioFormDialog;
import Vistas.UsuariosPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorUsuarios implements ActionListener {

    private UsuariosPanel vista;
    private UsuarioFormDialog formulario;
    private UsuarioEditarDialog formulario2;
    private ConsultasUsuarios consultas;
    private ArrayList<UsuariosPOO> usuariosMostrados;

    public ControladorUsuarios(UsuariosPanel vista) {

        this.vista = vista;
        this.consultas = new ConsultasUsuarios();
        this.usuariosMostrados = new ArrayList<>();

        this.vista.btnNuevo.addActionListener(this);
        this.vista.btnEditar.addActionListener(this);
        this.vista.cmbRol.addActionListener(this);
        this.vista.btnBuscar.addActionListener(this);
        this.vista.btnEliminar.addActionListener(this);

        this.vista.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                actualizarTabla();
            }
        });

        actualizarTabla();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnNuevo) {
            abrirFormularioC();
        }

        if (e.getSource() == vista.btnEditar) {
            abrirFormularioE();
        }

        if (e.getSource() == vista.cmbRol) {
            filtrarRol();
        }

        if (e.getSource() == vista.btnBuscar) {
            buscarUsuario();
        }

        if (e.getSource() == vista.btnEliminar) {
            eliminarUsuario();
        }
    }

    private void abrirFormularioC() {

        formulario = new UsuarioFormDialog(null, true);

        new ControladorGuardarUsuario(formulario);

        formulario.setLocationRelativeTo(vista);
        formulario.setVisible(true);

        actualizarTabla();
    }

    private void abrirFormularioE() {

        int filaVista = vista.tblUsuarios.getSelectedRow();

        if (filaVista == -1) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Debe seleccionar un usuario para editar"
            );
            return;
        }

        int filaModelo = vista.tblUsuarios.convertRowIndexToModel(filaVista);

        if (filaModelo < 0 || filaModelo >= usuariosMostrados.size()) {
            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudo obtener el usuario seleccionado"
            );
            return;
        }

        UsuariosPOO usuarioSeleccionado =
                usuariosMostrados.get(filaModelo);

        formulario2 = new UsuarioEditarDialog(null, true);

        new ControladorEditarUsuario(
                formulario2,
                usuarioSeleccionado
        );

        formulario2.setLocationRelativeTo(vista);
        formulario2.setVisible(true);

        actualizarTabla();
    }

    private void filtrarRol() {

        if (vista.cmbRol.getSelectedItem() == null) {
            return;
        }

        String rol = vista.cmbRol
                .getSelectedItem()
                .toString();

        ArrayList<UsuariosPOO> lista;

        switch (rol) {

            case "Todos los roles":
                lista = consultas.leerTodosusuarios();
                break;

            case "Administrador":
                lista = consultas.leerUsuariosPorRol(1);
                break;

            case "Entrenador":
                lista = consultas.leerUsuariosPorRol(2);
                break;

            case "Cliente":
                lista = consultas.leerUsuariosPorRol(3);
                break;

            default:
                lista = consultas.leerTodosusuarios();
                break;
        }

        cargarTabla(lista);
    }

    private void cargarTabla(ArrayList<UsuariosPOO> lista) {

        if (lista == null) {
            lista = new ArrayList<>();
        }

        usuariosMostrados = lista;

        DefaultTableModel modelo =
                (DefaultTableModel) vista.tblUsuarios.getModel();

        modelo.setRowCount(0);

        for (UsuariosPOO usu : lista) {

            String nombreRol;

            switch (usu.getRol_id()) {

                case 1:
                    nombreRol = "Administrador";
                    break;

                case 2:
                    nombreRol = "Entrenador";
                    break;

                case 3:
                    nombreRol = "Cliente";
                    break;

                default:
                    nombreRol = "Sin rol";
                    break;
            }

            modelo.addRow(new Object[]{
                usu.getUsuario_id(),
                usu.getUsuario(),
                nombreRol,
                usu.getEstado()
            });
        }

        vista.tblUsuarios.clearSelection();
        vista.tblUsuarios.revalidate();
        vista.tblUsuarios.repaint();
    }

    public void actualizarTabla() {

        ArrayList<UsuariosPOO> lista =
                consultas.leerTodosusuarios();

        cargarTabla(lista);
    }

    private void buscarUsuario() {

        String texto =
                vista.txtBuscar.getText().trim();

        if (texto.isEmpty()) {
            actualizarTabla();
            return;
        }

        ArrayList<UsuariosPOO> lista =
                consultas.buscarUsuario(texto);

        cargarTabla(lista);
    }

    public void eliminarUsuario() {

        int filaVista = vista.tblUsuarios.getSelectedRow();

        if (filaVista == -1) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Debe seleccionar un usuario primero"
            );
            return;
        }

        int filaModelo = vista.tblUsuarios.convertRowIndexToModel(filaVista);

        if (filaModelo < 0 || filaModelo >= usuariosMostrados.size()) {
            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudo obtener el usuario seleccionado"
            );
            return;
        }

        UsuariosPOO usuarioSeleccionado =
                usuariosMostrados.get(filaModelo);

        int respuesta = JOptionPane.showConfirmDialog(
                vista,
                "¿Desea desactivar al usuario "
                + usuarioSeleccionado.getUsuario() + "?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        boolean eliminado = consultas.eliminarUsuario(
                usuarioSeleccionado.getUsuario_id()
        );

        if (eliminado) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Usuario desactivado correctamente"
            );

            actualizarTabla();

        } else {

            JOptionPane.showMessageDialog(
                    vista,
                    "No se pudo desactivar el usuario"
            );
        }
    }
}