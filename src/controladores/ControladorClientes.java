package controladores;

import Modelo.ClientesPOO;
import Modelo.ConsultasClientes;
import Vistas.ClienteFormDialog;
import Vistas.ClientesPanel;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorClientes implements ActionListener {

    private ClientesPanel formClientes;
    private ClientesPOO cli;
    private ConsultasClientes conBD;
    private ClienteFormDialog formDialogCliente;

    DefaultTableModel modelo;
    private Object datos[] = new Object[7];
    private ArrayList<ClientesPOO> listaActual = new ArrayList<>();
    private int idEditando = 0;
    private String ruta = "";
    private SimpleDateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy");

    public ControladorClientes(ClientesPOO cli, ClientesPanel formClientes, ConsultasClientes conBD, ClienteFormDialog formDialogCliente) {
        this.cli = cli;
        this.formClientes = formClientes;
        this.formDialogCliente = formDialogCliente;
        this.conBD = conBD;
        this.formatoFecha.setLenient(false);
        this.formClientes.btnBuscar.addActionListener(this);
        this.formClientes.btnNuevo.addActionListener(this);
        this.formClientes.btnEditar.addActionListener(this);
        this.formClientes.btnEliminar.addActionListener(this);
        this.formClientes.cmbObjetivo.addActionListener(this);
        this.formDialogCliente.btnGuardar.addActionListener(this);
        this.formDialogCliente.btnCancelar.addActionListener(this);
        this.formDialogCliente.btnSeleccionarFoto.addActionListener(this);
        this.formDialogCliente.btnQuitarFoto.addActionListener(this);
    }

    public void limpiar() {
        int fila = formClientes.tblClientes.getRowCount();
        for (int i = fila - 1; i >= 0; i--) {
            modelo.removeRow(i);
        }
    }

    public void verImagen(String rutaImagen) {
        ImageIcon icon = new ImageIcon(rutaImagen);
        Image img = icon.getImage();
        Image nueva = img.getScaledInstance(formDialogCliente.lblFotoPreview.getWidth(), formDialogCliente.lblFotoPreview.getHeight(), Image.SCALE_SMOOTH);
        formDialogCliente.lblFotoPreview.setIcon(new ImageIcon(nueva));
    }

    public void llenarTabla(ArrayList<ClientesPOO> lista) {
        modelo = (DefaultTableModel) formClientes.tblClientes.getModel();
        limpiar();
        listaActual = lista;
        for (int i = 0; i < lista.size(); i++) {
            ClientesPOO c = lista.get(i);
            datos[0] = c.getCliente_id();
            datos[1] = c.getNombre() + " " + c.getApellido();
            datos[2] = c.getIdentidad();
            datos[3] = c.getTelefono();
            datos[4] = c.getCorreo();
            datos[5] = c.getObjetivo();
            datos[6] = c.getFechaIngreso() == null ? "" : formatoFecha.format(c.getFechaIngreso());
            modelo.addRow(datos);
        }
    }

    private void buscar() {
        String texto = formClientes.txtBuscar.getText();
        String objetivo = formClientes.cmbObjetivo.getSelectedItem().toString();
        llenarTabla(conBD.buscarClientes(texto, objetivo));
    }

    public void recargarClientes() {
        buscar();
    }

    private void limpiarFormulario() {
        formDialogCliente.txtCodigo.setText("");
        formDialogCliente.txtNombre.setText("");
        formDialogCliente.txtApellido.setText("");
        formDialogCliente.txtIdentidad.setText("");
        formDialogCliente.txtTelefono.setText("");
        formDialogCliente.txtCorreo.setText("");
        formDialogCliente.txtDireccion.setText("");
        formDialogCliente.txtFechaIngreso.setText("");
        formDialogCliente.cmbObjetivo.setSelectedIndex(0);
        formDialogCliente.lblFotoPreview.setIcon(null);
        ruta = "";
        idEditando = 0;
    }

    private boolean cargarDatosFormulario() {
        String codigo = formDialogCliente.txtCodigo.getText().trim();
        String nombre = formDialogCliente.txtNombre.getText().trim();
        String apellido = formDialogCliente.txtApellido.getText().trim();
        String identidad = formDialogCliente.txtIdentidad.getText().trim();
        String telefono = formDialogCliente.txtTelefono.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || apellido.isEmpty()|| identidad.isEmpty() || telefono.isEmpty()) {
            JOptionPane.showMessageDialog(formDialogCliente,"Codigo, Nombre, Apellido, Identidad y Telefono son obligatorios");
            return false;
        }
        int usuarioId;
        try {
            usuarioId = Integer.parseInt(codigo);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(formDialogCliente,"El código debe ser un número");
            return false;
        }
        java.sql.Date fecha;
        try {
            java.util.Date f = formatoFecha.parse(formDialogCliente.txtFechaIngreso.getText().trim());
            fecha = new java.sql.Date(f.getTime());
        } catch (ParseException ex) {
            JOptionPane.showMessageDialog(formDialogCliente,"La fecha de ingreso debe tener el formato dd/MM/yyyy");
            return false;
        }

        cli.setCodigo(codigo);
        cli.setUsuario_id(usuarioId);
        cli.setNombre(nombre);
        cli.setApellido(apellido);
        cli.setIdentidad(identidad);
        cli.setTelefono(telefono);
        cli.setCorreo(formDialogCliente.txtCorreo.getText().trim());
        cli.setDireccion(formDialogCliente.txtDireccion.getText().trim());
        cli.setFechaIngreso(fecha);
        cli.setObjetivo(formDialogCliente.cmbObjetivo.getSelectedItem().toString());
        cli.setFoto(ruta);
        return true;
    }

    private void guardar() {
        if (!cargarDatosFormulario()) {
            return;
        }
        if (idEditando == 0) {
            if (ruta == null || ruta.isEmpty()) {JOptionPane.showMessageDialog(formDialogCliente,"Debe seleccionar una fotografia");
                return;
            }
            if (cli.getUsuario_id() == null) {JOptionPane.showMessageDialog(formDialogCliente,"Debe ingresar el ID del usuario");
                return;
            }
            if (!conBD.existeUsuario(cli.getUsuario_id())) {
                JOptionPane.showMessageDialog(formDialogCliente,"El Usuario_id " + cli.getUsuario_id() + " no existe o está inactivo." );

                return;
            }
            if (conBD.crearCliente(cli)) {
                JOptionPane.showMessageDialog(formDialogCliente,"CLIENTE CREADO CORRECTAMENTE");
                formDialogCliente.dispose();
                limpiarFormulario();
                buscar();
            }

        } else {

            cli.setCliente_id(idEditando);

            if (conBD.modificarCliente(cli)) {
                JOptionPane.showMessageDialog(formDialogCliente,"CLIENTE ACTUALIZADO CORRECTAMENTE");
                formDialogCliente.dispose();
                limpiarFormulario();
                buscar();
            }
        }
    }

    private void editar() {
        int fila = formClientes.tblClientes.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(formClientes, "Debe seleccionar un cliente de la tabla");
            return;
        }
        ClientesPOO c = listaActual.get(fila);
        idEditando = c.getCliente_id();
        formDialogCliente.txtCodigo.setText(c.getCodigo());
        formDialogCliente.txtNombre.setText(c.getNombre());
        formDialogCliente.txtApellido.setText(c.getApellido());
        formDialogCliente.txtIdentidad.setText(c.getIdentidad());
        formDialogCliente.txtTelefono.setText(c.getTelefono());
        formDialogCliente.txtCorreo.setText(c.getCorreo());
        formDialogCliente.txtDireccion.setText(c.getDireccion());
        formDialogCliente.txtFechaIngreso.setText(c.getFechaIngreso() == null ? "" : formatoFecha.format(c.getFechaIngreso()));
        formDialogCliente.cmbObjetivo.setSelectedItem(c.getObjetivo());
        ruta = "";
        formDialogCliente.lblFotoPreview.setIcon(null);
        if (c.getFoto() != null && !c.getFoto().isEmpty()) {
            verImagen(c.getFoto());
        }
        formDialogCliente.setVisible(true);
    }

    private void eliminar() {
        int fila = formClientes.tblClientes.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(formClientes, "Debe seleccionar un cliente de la tabla");
            return;
        }
        ClientesPOO c = listaActual.get(fila);
        int opcion = JOptionPane.showConfirmDialog(formClientes, "Esta seguro de eliminar al cliente " + c.getNombre() + " " + c.getApellido() + "?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (opcion == JOptionPane.YES_OPTION) {
            if (conBD.eliminarCliente(c)) {
                JOptionPane.showMessageDialog(formClientes, "CLIENTE ELIMINADO CORRECTAMENTE");
                buscar();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == formClientes.btnBuscar || e.getSource() == formClientes.cmbObjetivo) {
            buscar();
        }

        if (e.getSource() == formClientes.btnNuevo) {
            limpiarFormulario();
            formDialogCliente.setVisible(true);
        }

        if (e.getSource() == formClientes.btnEditar) {
            editar();
        }

        if (e.getSource() == formClientes.btnEliminar) {
            eliminar();
        }

        if (e.getSource() == formDialogCliente.btnGuardar) {
            guardar();
        }

        if (e.getSource() == formDialogCliente.btnCancelar) {
            formDialogCliente.dispose();
            limpiarFormulario();
        }

        if (e.getSource() == formDialogCliente.btnSeleccionarFoto) {
            String seleccion = formDialogCliente.seleccionarFoto();
            if (seleccion != null && !seleccion.isEmpty()) {
                ruta = seleccion;
                verImagen(ruta);
            }
        }

        if (e.getSource() == formDialogCliente.btnQuitarFoto) {
            ruta = "";
            formDialogCliente.lblFotoPreview.setIcon(null);
        }

    }

}
