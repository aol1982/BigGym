package controladores;

import Modelo.ClientesPOO;
import Modelo.ConsultasClientes;
import Modelo.ConsultasMembresias;
import Modelo.MembresiasPOO;
import Modelo.PlanesMembresiaPOO;
import Vistas.MembresiaFormDialog;
import Vistas.MembresiasPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorMembresias implements ActionListener {

    private MembresiasPanel formMembresias;
    private MembresiasPOO mem;
    private ConsultasMembresias conBD;
    private ConsultasClientes conBDClientes;
    private MembresiaFormDialog formDialogMembresia;

    DefaultTableModel modelo;
    private Object datos[] = new Object[6];
    private ArrayList<MembresiasPOO> listaActual = new ArrayList<>();
    private ArrayList<ClientesPOO> listaClientes = new ArrayList<>();
    private ArrayList<PlanesMembresiaPOO> listaPlanes = new ArrayList<>();
    private int idEditando = 0;
    private boolean cargandoCombos = false;
    private SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

    public ControladorMembresias(MembresiasPOO mem, MembresiasPanel formMembresias, ConsultasMembresias conBD, ConsultasClientes conBDClientes, MembresiaFormDialog formDialogMembresia) {
        this.mem = mem;
        this.formMembresias = formMembresias;
        this.conBD = conBD;
        this.conBDClientes = conBDClientes;
        this.formDialogMembresia = formDialogMembresia;
        this.formatoFecha.setLenient(false);
        this.formMembresias.btnBuscar.addActionListener(this);
        this.formMembresias.btnNuevo.addActionListener(this);
        this.formMembresias.btnEditar.addActionListener(this);
        this.formMembresias.btnEliminar.addActionListener(this);
        this.formMembresias.cmbEstado.addActionListener(this);
        this.formDialogMembresia.btnGuardar.addActionListener(this);
        this.formDialogMembresia.btnCancelar.addActionListener(this);
        this.formDialogMembresia.cmbPlan.addActionListener(this);
    }

    public void recargarMembresias() {
        buscar();
    }

    public void limpiar() {
        int fila = formMembresias.tblMembresias.getRowCount();
        for (int i = fila - 1; i >= 0; i--) {
            modelo.removeRow(i);
        }
    }

    public void llenarTabla(ArrayList<MembresiasPOO> lista) {
        modelo = (DefaultTableModel) formMembresias.tblMembresias.getModel();
        limpiar();
        listaActual = lista;
        for (int i = 0; i < lista.size(); i++) {
            MembresiasPOO m = lista.get(i);
            datos[0] = m.getNombreCliente();
            datos[1] = m.getNombrePlan();
            datos[2] = m.getFechaInicio() == null ? "" : formatoFecha.format(m.getFechaInicio());
            datos[3] = m.getFechaVencimiento() == null ? "" : formatoFecha.format(m.getFechaVencimiento());
            datos[4] = String.format("L. %.2f", m.getPrecioPagado());
            datos[5] = m.getEstado();
            modelo.addRow(datos);
        }
    }

    private void buscar() {
        String texto = formMembresias.txtBuscar.getText();
        String estado = formMembresias.cmbEstado.getSelectedItem().toString();
        llenarTabla(conBD.buscarMembresias(texto, estado));
    }

    private void cargarCombos() {
        cargandoCombos = true;
        listaClientes = conBDClientes.leerTodosclientes();
        DefaultComboBoxModel modeloClientes = new DefaultComboBoxModel();
        for (int i = 0; i < listaClientes.size(); i++) {
            ClientesPOO c = listaClientes.get(i);
            modeloClientes.addElement(c.getNombre() + " " + c.getApellido());
        }
        formDialogMembresia.cmbCliente.setModel(modeloClientes);
        listaPlanes = conBD.listarPlanes();
        DefaultComboBoxModel modeloPlanes = new DefaultComboBoxModel();
        for (int i = 0; i < listaPlanes.size(); i++) {
            modeloPlanes.addElement(listaPlanes.get(i).getNombre());
        }
        formDialogMembresia.cmbPlan.setModel(modeloPlanes);
        cargandoCombos = false;
    }

    private void aplicarPlanSeleccionado() {
        int indice = formDialogMembresia.cmbPlan.getSelectedIndex();
        if (indice < 0 || indice >= listaPlanes.size()) {
            return;
        }
        PlanesMembresiaPOO plan = listaPlanes.get(indice);
        formDialogMembresia.txtPrecioPagado.setText(String.valueOf(plan.getPrecio()));
        try {
            java.util.Date inicio = formatoFecha.parse(formDialogMembresia.txtFechaInicio.getText().trim());
            Calendar cal = Calendar.getInstance();
            cal.setTime(inicio);
            cal.add(Calendar.DAY_OF_MONTH, plan.getDuracionDias());
            formDialogMembresia.txtFechaVencimiento.setText(formatoFecha.format(cal.getTime()));
        } catch (ParseException ex) {
        }
    }

    private void limpiarFormulario() {
        formDialogMembresia.txtFechaInicio.setText(formatoFecha.format(new java.util.Date()));
        formDialogMembresia.txtFechaVencimiento.setText("");
        formDialogMembresia.txtPrecioPagado.setText("");
        if (formDialogMembresia.cmbEstado.getItemCount() > 0) {
            formDialogMembresia.cmbEstado.setSelectedIndex(0);
        }
        idEditando = 0;
    }

    private boolean cargarDatosFormulario() {
        int indiceCliente = formDialogMembresia.cmbCliente.getSelectedIndex();
        int indicePlan = formDialogMembresia.cmbPlan.getSelectedIndex();

        if (indiceCliente < 0 || listaClientes.isEmpty()) {
            JOptionPane.showMessageDialog(formDialogMembresia, "Debe seleccionar un cliente");
            return false;
        }
        if (indicePlan < 0 || listaPlanes.isEmpty()) {
            JOptionPane.showMessageDialog(formDialogMembresia, "Debe seleccionar un plan");
            return false;
        }

        java.sql.Date inicio;
        java.sql.Date vencimiento;
        try {
            java.util.Date f1 = formatoFecha.parse(formDialogMembresia.txtFechaInicio.getText().trim());
            inicio = new java.sql.Date(f1.getTime());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(formDialogMembresia, "La fecha de inicio debe tener el formato dd/MM/yyyy");
            return false;
        }
        try {
            java.util.Date f2 = formatoFecha.parse(formDialogMembresia.txtFechaVencimiento.getText().trim());
            vencimiento = new java.sql.Date(f2.getTime());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(formDialogMembresia, "La fecha de vencimiento debe tener el formato dd/MM/yyyy");
            return false;
        }
        if (!vencimiento.after(inicio)) {
            JOptionPane.showMessageDialog(formDialogMembresia, "La fecha de vencimiento debe ser posterior a la fecha de inicio");
            return false;
        }

        double precio;
        try {
            precio = Double.parseDouble(formDialogMembresia.txtPrecioPagado.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(formDialogMembresia, "El precio pagado debe ser un valor numerico");
            return false;
        }
        if (precio <= 0) {
            JOptionPane.showMessageDialog(formDialogMembresia, "El precio pagado debe ser mayor que cero");
            return false;
        }

        mem.setCliente_id(listaClientes.get(indiceCliente).getCliente_id());
        mem.setPlan_id(listaPlanes.get(indicePlan).getPlan_id());
        mem.setFechaInicio(inicio);
        mem.setFechaVencimiento(vencimiento);
        mem.setPrecioPagado(precio);
        mem.setEstado(formDialogMembresia.cmbEstado.getSelectedItem().toString());
        return true;
    }

    private void guardar() {
        if (!cargarDatosFormulario()) {
            return;
        }
        if (idEditando == 0) {
            if (conBD.crearMembresia(mem)) {
                JOptionPane.showMessageDialog(formDialogMembresia, "MEMBRESIA CREADA CORRECTAMENTE");
                formDialogMembresia.dispose();
                limpiarFormulario();
                buscar();
            }
        } else {
            mem.setMembresia_id(idEditando);
            if (conBD.modificarMembresia(mem)) {
                JOptionPane.showMessageDialog(formDialogMembresia, "MEMBRESIA ACTUALIZADA CORRECTAMENTE");
                formDialogMembresia.dispose();
                limpiarFormulario();
                buscar();
            }
        }
    }

    private void editar() {
        int fila = formMembresias.tblMembresias.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(formMembresias, "Debe seleccionar una membresia de la tabla");
            return;
        }
        MembresiasPOO m = listaActual.get(fila);
        cargarCombos();
        idEditando = m.getMembresia_id();
        for (int i = 0; i < listaClientes.size(); i++) {
            if (listaClientes.get(i).getCliente_id() == m.getCliente_id()) {
                formDialogMembresia.cmbCliente.setSelectedIndex(i);
                break;
            }
        }
        cargandoCombos = true;
        for (int i = 0; i < listaPlanes.size(); i++) {
            if (listaPlanes.get(i).getPlan_id() == m.getPlan_id()) {
                formDialogMembresia.cmbPlan.setSelectedIndex(i);
                break;
            }
        }
        cargandoCombos = false;
        formDialogMembresia.txtFechaInicio.setText(m.getFechaInicio() == null ? "" : formatoFecha.format(m.getFechaInicio()));
        formDialogMembresia.txtFechaVencimiento.setText(m.getFechaVencimiento() == null ? "" : formatoFecha.format(m.getFechaVencimiento()));
        formDialogMembresia.txtPrecioPagado.setText(String.valueOf(m.getPrecioPagado()));
        formDialogMembresia.cmbEstado.setSelectedItem(m.getEstado());
        formDialogMembresia.setVisible(true);
    }

    private void eliminar() {
        int fila = formMembresias.tblMembresias.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(formMembresias, "Debe seleccionar una membresia de la tabla");
            return;
        }
        MembresiasPOO m = listaActual.get(fila);
        int opcion = JOptionPane.showConfirmDialog(formMembresias, "Esta seguro de cancelar la membresia de " + m.getNombreCliente() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            if (conBD.eliminarMembresia(m)) {
                JOptionPane.showMessageDialog(formMembresias, "MEMBRESIA CANCELADA CORRECTAMENTE");
                buscar();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == formMembresias.btnBuscar || e.getSource() == formMembresias.cmbEstado) {
            buscar();
        }

        if (e.getSource() == formMembresias.btnNuevo) {
            cargarCombos();
            if (listaClientes.isEmpty()) {
                JOptionPane.showMessageDialog(formMembresias, "Debe registrar clientes antes de crear membresias");
                return;
            }
            limpiarFormulario();
            aplicarPlanSeleccionado();
            formDialogMembresia.setVisible(true);
        }

        if (e.getSource() == formMembresias.btnEditar) {
            editar();
        }

        if (e.getSource() == formMembresias.btnEliminar) {
            eliminar();
        }

        if (e.getSource() == formDialogMembresia.btnGuardar) {
            guardar();
        }

        if (e.getSource() == formDialogMembresia.btnCancelar) {
            formDialogMembresia.dispose();
            limpiarFormulario();
        }

        if (e.getSource() == formDialogMembresia.cmbPlan && !cargandoCombos) {
            aplicarPlanSeleccionado();
        }

    }

}
