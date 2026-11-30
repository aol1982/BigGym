package controladores;

import Modelo.ConsultasEntrenadores;
import Modelo.EntrenadoresPOO;
import Vistas.EntrenadorFormDialog;
import Vistas.EntrenadoresPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorEntrenadores implements ActionListener {

    private EntrenadoresPanel formEntrenadores;
    private EntrenadoresPOO ent;
    private ConsultasEntrenadores conBD;
    private EntrenadorFormDialog formDialogEntrenador;

    DefaultTableModel modelo;
    private Object datos[] = new Object[8];
    private ArrayList<EntrenadoresPOO> listaActual = new ArrayList<>();
    private int idEditando = 0;
    private SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

    public ControladorEntrenadores(EntrenadoresPOO ent, EntrenadoresPanel formEntrenadores, ConsultasEntrenadores conBD, EntrenadorFormDialog formDialogEntrenador) {
        this.ent = ent;
        this.formEntrenadores = formEntrenadores;
        this.conBD = conBD;
        this.formDialogEntrenador = formDialogEntrenador;
        this.formatoFecha.setLenient(false);
        this.formEntrenadores.btnBuscar.addActionListener(this);
        this.formEntrenadores.btnNuevo.addActionListener(this);
        this.formEntrenadores.btnEditar.addActionListener(this);
        this.formEntrenadores.btnEliminar.addActionListener(this);
        this.formEntrenadores.cmbEstado.addActionListener(this);
        this.formDialogEntrenador.btnGuardar.addActionListener(this);
        this.formDialogEntrenador.btnCancelar.addActionListener(this);
        buscar();
    }

    public void limpiar() {
        int fila = formEntrenadores.tblEntrenadores.getRowCount();
        for (int i = fila - 1; i >= 0; i--) {
            modelo.removeRow(i);
        }
    }

    public void llenarTabla(ArrayList<EntrenadoresPOO> lista) {
        modelo = (DefaultTableModel) formEntrenadores.tblEntrenadores.getModel();
        limpiar();
        listaActual = lista;
        for (int i = 0; i < lista.size(); i++) {
            EntrenadoresPOO e = lista.get(i);
            datos[0] = e.getCodigo();
            datos[1] = e.getNombre() + " " + e.getApellido();
            datos[2] = e.getIdentidad();
            datos[3] = e.getTelefono();
            datos[4] = e.getCorreo();
            datos[5] = e.getEspecialidad();
            datos[6] = e.getFechaContratacion() == null ? "" : formatoFecha.format(e.getFechaContratacion());
            datos[7] = e.getEstado();
            modelo.addRow(datos);
        }
    }

    private void buscar() {
        String texto = formEntrenadores.txtBuscar.getText();
        String estado = formEntrenadores.cmbEstado.getSelectedItem().toString();
        llenarTabla(conBD.buscarEntrenadores(texto, estado));
    }

    private void limpiarFormulario() {
        formDialogEntrenador.txtCodigo.setText("");
        formDialogEntrenador.txtNombre.setText("");
        formDialogEntrenador.txtApellido.setText("");
        formDialogEntrenador.txtIdentidad.setText("");
        formDialogEntrenador.txtTelefono.setText("");
        formDialogEntrenador.txtCorreo.setText("");
        formDialogEntrenador.txtDireccion.setText("");
        formDialogEntrenador.txtFechaContratacion.setText("");
        formDialogEntrenador.cmbEspecialidad.setSelectedIndex(0);
        formDialogEntrenador.cmbEstado.setSelectedIndex(0);
        idEditando = 0;
    }

    private boolean cargarDatosFormulario() {
        String codigo = formDialogEntrenador.txtCodigo.getText().trim();
        String nombre = formDialogEntrenador.txtNombre.getText().trim();
        String apellido = formDialogEntrenador.txtApellido.getText().trim();
        String identidad = formDialogEntrenador.txtIdentidad.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || apellido.isEmpty() || identidad.isEmpty()) {
            JOptionPane.showMessageDialog(formDialogEntrenador, "Codigo, Nombre, Apellido e Identidad son obligatorios");
            return false;
        }

        java.sql.Date fecha = null;
        String textoFecha = formDialogEntrenador.txtFechaContratacion.getText().trim();
        if (!textoFecha.isEmpty()) {
            try {
                java.util.Date f = formatoFecha.parse(textoFecha);
                fecha = new java.sql.Date(f.getTime());
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(formDialogEntrenador, "La fecha de contratacion debe tener el formato dd/MM/yyyy");
                return false;
            }
        }

        ent.setCodigo(codigo);
        ent.setNombre(nombre);
        ent.setApellido(apellido);
        ent.setIdentidad(identidad);
        ent.setTelefono(formDialogEntrenador.txtTelefono.getText().trim());
        ent.setCorreo(formDialogEntrenador.txtCorreo.getText().trim());
        ent.setDireccion(formDialogEntrenador.txtDireccion.getText().trim());
        ent.setEspecialidad(formDialogEntrenador.cmbEspecialidad.getSelectedItem().toString());
        ent.setFechaContratacion(fecha);
        ent.setEstado(formDialogEntrenador.cmbEstado.getSelectedItem().toString());
        return true;
    }

    private void guardar() {
        if (!cargarDatosFormulario()) {
            return;
        }
        if (idEditando == 0) {
            if (ent.getCodigo().equals("0")) {
                ent.setCodigo(conBD.siguienteCodigo());
            }
            ent.setUsuario_id(null);
            if (conBD.crearEntrenador(ent)) {
                JOptionPane.showMessageDialog(formDialogEntrenador, "ENTRENADOR CREADO CORRECTAMENTE");
                formDialogEntrenador.dispose();
                limpiarFormulario();
                buscar();
            }
        } else {
            ent.setEntrenador_id(idEditando);
            if (conBD.modificarEntrenador(ent)) {
                JOptionPane.showMessageDialog(formDialogEntrenador, "ENTRENADOR ACTUALIZADO CORRECTAMENTE");
                formDialogEntrenador.dispose();
                limpiarFormulario();
                buscar();
            }
        }
    }

    private void editar() {
        int fila = formEntrenadores.tblEntrenadores.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(formEntrenadores, "Debe seleccionar un entrenador de la tabla");
            return;
        }
        EntrenadoresPOO e = listaActual.get(fila);
        idEditando = e.getEntrenador_id();
        formDialogEntrenador.txtCodigo.setText(e.getCodigo());
        formDialogEntrenador.txtNombre.setText(e.getNombre());
        formDialogEntrenador.txtApellido.setText(e.getApellido());
        formDialogEntrenador.txtIdentidad.setText(e.getIdentidad());
        formDialogEntrenador.txtTelefono.setText(e.getTelefono());
        formDialogEntrenador.txtCorreo.setText(e.getCorreo());
        formDialogEntrenador.txtDireccion.setText(e.getDireccion());
        formDialogEntrenador.txtFechaContratacion.setText(e.getFechaContratacion() == null ? "" : formatoFecha.format(e.getFechaContratacion()));
        formDialogEntrenador.cmbEspecialidad.setSelectedItem(e.getEspecialidad());
        formDialogEntrenador.cmbEstado.setSelectedItem(e.getEstado());
        formDialogEntrenador.setVisible(true);
    }

    private void eliminar() {
        int fila = formEntrenadores.tblEntrenadores.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(formEntrenadores, "Debe seleccionar un entrenador de la tabla");
            return;
        }
        EntrenadoresPOO e = listaActual.get(fila);
        int opcion = JOptionPane.showConfirmDialog(formEntrenadores, "Esta seguro de eliminar al entrenador " + e.getNombre() + " " + e.getApellido() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            if (conBD.eliminarEntrenador(e)) {
                JOptionPane.showMessageDialog(formEntrenadores, "ENTRENADOR ELIMINADO CORRECTAMENTE");
                buscar();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == formEntrenadores.btnBuscar || e.getSource() == formEntrenadores.cmbEstado) {
            buscar();
        }

        if (e.getSource() == formEntrenadores.btnNuevo) {
            limpiarFormulario();
            formDialogEntrenador.txtCodigo.setText(conBD.siguienteCodigo());
            formDialogEntrenador.setVisible(true);
        }

        if (e.getSource() == formEntrenadores.btnEditar) {
            editar();
        }

        if (e.getSource() == formEntrenadores.btnEliminar) {
            eliminar();
        }

        if (e.getSource() == formDialogEntrenador.btnGuardar) {
            guardar();
        }

        if (e.getSource() == formDialogEntrenador.btnCancelar) {
            formDialogEntrenador.dispose();
            limpiarFormulario();
        }

    }

}
