package controladores;

import Modelo.ClientesPOO;
import Modelo.ConsultasClientes;
import Modelo.ConsultasEntrenadores;
import Modelo.ConsultasRutinas;
import Modelo.EjerciciosPOO;
import Modelo.EntrenadoresPOO;
import Modelo.RutinasPOO;

import Vistas.EjercicioRutinaDialog;
import Vistas.RutinaFormDialog;
import Vistas.RutinasPanel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;

public class ControladorRutinas implements ActionListener {

    private RutinasPanel vista;
    private RutinaFormDialog dialog;
    private EjercicioRutinaDialog dialogEjercicio;

    private ConsultasRutinas consultas;
    private ConsultasClientes consultasClientes;
    private ConsultasEntrenadores consultasEntrenadores;

    private RutinasPOO modelo;

    private boolean editando = false;
    private int rutinaIdEditar = 0;
    private RutinasPOO rutinaActual = null;

    private final DateTimeFormatter formatoFecha
            = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    public ControladorRutinas(RutinasPanel vista,RutinaFormDialog dialog,EjercicioRutinaDialog dialogEjercicio,ConsultasRutinas consultas,ConsultasClientes consultasClientes,ConsultasEntrenadores consultasEntrenadores,RutinasPOO modelo) {

        this.vista = vista;
        this.dialog = dialog;
        this.dialogEjercicio = dialogEjercicio;
        this.consultas = consultas;
        this.consultasClientes = consultasClientes;
        this.consultasEntrenadores = consultasEntrenadores;
        this.modelo = modelo;

        iniciarEventos();
        configurarVista();
        configurarDialog();
        configurarDialogEjercicio();
        configurarTablaEjercicios();

        cargarRutinas();
    }

    private void iniciarEventos() {

        vista.btnBuscar.addActionListener(this);
        vista.btnEditar.addActionListener(this);
        vista.btnEliminar.addActionListener(this);
        vista.btnNuevo.addActionListener(this);
        vista.cmbEstadoRutina.addActionListener(this);

        dialog.btnGuardar.addActionListener(this);
        dialog.btnCancelar.addActionListener(this);
        dialog.btnAgregarEjercicio.addActionListener(this);
        dialog.btnQuitarEjercicio.addActionListener(this);

        dialogEjercicio.btnNuevoEjercicio.addActionListener(this);
        dialogEjercicio.btnGuardarEjercicio.addActionListener(this);
        dialogEjercicio.btnGuardarRutina.addActionListener(this);
        dialogEjercicio.btnCancelar.addActionListener(this);

        vista.txtBuscar.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                buscar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                buscar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                buscar();
            }
        });
    }

    private void configurarVista() {

        vista.cmbEstadoRutina.removeAllItems();
        vista.cmbEstadoRutina.addItem("Todas");
        vista.cmbEstadoRutina.addItem("Activa");
        vista.cmbEstadoRutina.addItem("Finalizada");
    }

    private void configurarDialog() {

        dialog.cmbEstado.removeAllItems();
        dialog.cmbEstado.addItem("Activa");
        dialog.cmbEstado.addItem("Finalizada");
    }

    private void configurarDialogEjercicio() {

        dialogEjercicio.cmbDia.removeAllItems();

        dialogEjercicio.cmbDia.addItem("Lunes");
        dialogEjercicio.cmbDia.addItem("Martes");
        dialogEjercicio.cmbDia.addItem("Miércoles");
        dialogEjercicio.cmbDia.addItem("Jueves");
        dialogEjercicio.cmbDia.addItem("Viernes");
        dialogEjercicio.cmbDia.addItem("Sábado");
        dialogEjercicio.cmbDia.addItem("Domingo");
        dialogEjercicio.cmbEstadoEjercicio.removeAllItems();
        dialogEjercicio.cmbEstadoEjercicio.addItem("Activo");
        dialogEjercicio.cmbEstadoEjercicio.addItem("Inactivo");
        activarNuevoEjercicio(false);
    }

    private void configurarTablaEjercicios() {

        String[] columnas = {"ID","Ejercicio","Día","Series","Repeticiones","Peso (kg)","Descanso (seg)","Observaciones"};
        DefaultTableModel tabla = new DefaultTableModel(null,columnas) {
            @Override
            public boolean isCellEditable(int row,int column) {
                return false;
            }
        };
        dialog.tblEjercicios.setModel(tabla);
        ocultarColumnasEjercicios();
    }

    private void ocultarColumnasEjercicios() {
        if (dialog.tblEjercicios.getColumnCount() >= 8) {
            dialog.tblEjercicios.getColumnModel().getColumn(0).setMinWidth(0);
            dialog.tblEjercicios.getColumnModel().getColumn(0).setMaxWidth(0);
            dialog.tblEjercicios.getColumnModel().getColumn(0).setPreferredWidth(0);
            dialog.tblEjercicios.getColumnModel().getColumn(7) .setMinWidth(0);
            dialog.tblEjercicios.getColumnModel().getColumn(7).setMaxWidth(0);
            dialog.tblEjercicios.getColumnModel().getColumn(7).setPreferredWidth(0);
        }
    }

    public void cargarRutinas() {
        DefaultTableModel tabla= consultas.cargarTablaRutinas();
        vista.tblRutinas.setModel(tabla);
        ocultarId();
    }

    private void buscar() {
        String texto = vista.txtBuscar.getText().trim();
        String estado = "Todas";
        if (vista.cmbEstadoRutina.getSelectedItem() != null) {
            estado = vista.cmbEstadoRutina.getSelectedItem().toString();
        }
        DefaultTableModel tabla= consultas.buscarRutinas(texto,estado);
        vista.tblRutinas.setModel(tabla);
        ocultarId();
    }

    private void ocultarId() {

        if (vista.tblRutinas.getColumnCount() > 0) {

            vista.tblRutinas
                    .getColumnModel()
                    .getColumn(0)
                    .setMinWidth(0);

            vista.tblRutinas
                    .getColumnModel()
                    .getColumn(0)
                    .setMaxWidth(0);

            vista.tblRutinas
                    .getColumnModel()
                    .getColumn(0)
                    .setPreferredWidth(0);
        }
    }

    private int obtenerIdSeleccionado() {

        int fila
                = vista.tblRutinas
                        .getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    vista,
                    "SELECCIONE UNA RUTINA."
            );

            return -1;
        }

        return Integer.parseInt(
                vista.tblRutinas
                        .getValueAt(fila, 0)
                        .toString()
        );
    }

    private void cargarClientes() {

        dialog.cmbCliente.removeAllItems();

        ArrayList<ClientesPOO> clientes
                = consultasClientes
                        .leerTodosclientes();

        for (ClientesPOO cliente : clientes) {

            ComboItem item = new ComboItem(
                    cliente.getCliente_id(),
                    cliente.getNombre()
                    + " "
                    + cliente.getApellido()
            );

            dialog.cmbCliente.addItem(item);
        }
    }

    private void cargarEntrenadores() {

        dialog.cmbEntrenador.removeAllItems();

        ArrayList<EntrenadoresPOO> entrenadores
                = consultasEntrenadores
                        .buscarEntrenadores(
                                "",
                                "Activo"
                        );

        for (EntrenadoresPOO entrenador : entrenadores) {

            ComboItem item = new ComboItem(
                    entrenador.getEntrenador_id(),
                    entrenador.getNombre()
                    + " "
                    + entrenador.getApellido()
            );

            dialog.cmbEntrenador.addItem(item);
        }
    }

    private void cargarEjercicios() {

        dialogEjercicio.cmbEjercicio.removeAllItems();

        ArrayList<EjerciciosPOO> ejercicios
                = consultas.listarEjerciciosActivos();

        for (EjerciciosPOO ejercicio : ejercicios) {

            ComboItem item = new ComboItem(
                    ejercicio.getEjercicio_id(),
                    ejercicio.getNombre()
            );

            dialogEjercicio.cmbEjercicio.addItem(item);
        }
    }

    private void limpiarFormulario() {

        dialog.txtNombre.setText("");
        dialog.txtObjetivo.setText("");
        dialog.txtDiasEntrenamiento.setText("");
        dialog.txtObservaciones.setText("");

        dialog.txtFechaCreacion.setText(
                LocalDate.now().format(formatoFecha)
        );

        dialog.cmbEstado.setSelectedItem("Activa");

        configurarTablaEjercicios();

        if (dialog.cmbCliente.getItemCount() > 0) {
            dialog.cmbCliente.setSelectedIndex(0);
        }

        if (dialog.cmbEntrenador.getItemCount() > 0) {
            dialog.cmbEntrenador.setSelectedIndex(0);
        }
    }

    private void nuevaRutina() {

        editando = false;
        rutinaIdEditar = 0;
        rutinaActual = null;

        cargarClientes();
        cargarEntrenadores();
        limpiarFormulario();

        dialog.setTitle("Nueva Rutina");

        dialog.lblTitulo.setText(
                "Nueva Rutina"
        );

        dialog.lblSubtitulo.setText(
                "Arma la rutina del cliente"
        );

        dialog.setLocationRelativeTo(vista);
        dialog.setVisible(true);
    }

    private void editarRutina() {

        int id = obtenerIdSeleccionado();

        if (id == -1) {
            return;
        }

        RutinasPOO rutina
                = consultas.buscarPorId(id);

        if (rutina == null) {

            JOptionPane.showMessageDialog(
                    vista,
                    "NO SE PUDO ENCONTRAR LA RUTINA."
            );

            return;
        }

        editando = true;
        rutinaIdEditar = id;
        rutinaActual = rutina;

        cargarClientes();
        cargarEntrenadores();

        dialog.txtNombre.setText(
                rutina.getNombre()
        );

        dialog.txtObjetivo.setText(
                rutina.getObjetivo() == null
                        ? ""
                        : rutina.getObjetivo()
        );

        dialog.txtDiasEntrenamiento.setText(
                rutina.getDiasEntrenamiento() == null
                        ? ""
                        : rutina.getDiasEntrenamiento()
        );

        if (rutina.getFechaCreacion() != null) {

            dialog.txtFechaCreacion.setText(
                    rutina.getFechaCreacion()
                            .toLocalDate()
                            .format(formatoFecha)
            );

        } else {

            dialog.txtFechaCreacion.setText("");
        }

        dialog.txtObservaciones.setText(
                rutina.getObservaciones() == null
                        ? ""
                        : rutina.getObservaciones()
        );

        dialog.cmbEstado.setSelectedItem(
                rutina.getEstado()
        );

        seleccionarComboPorId(
                dialog.cmbCliente,
                rutina.getCliente_id()
        );

        seleccionarComboPorId(
                dialog.cmbEntrenador,
                rutina.getEntrenador_id()
        );

        DefaultTableModel tablaDetalles
                = consultas.cargarDetallesRutina(id);

        dialog.tblEjercicios.setModel(
                tablaDetalles
        );

        ocultarColumnasEjercicios();

        dialog.setTitle("Editar Rutina");

        dialog.lblTitulo.setText(
                "Editar Rutina"
        );

        dialog.lblSubtitulo.setText(
                "Modifica los datos de la rutina"
        );

        dialog.setLocationRelativeTo(vista);
        dialog.setVisible(true);
    }

    private void seleccionarComboPorId(
            JComboBox combo,
            int id) {

        for (int i = 0;
                i < combo.getItemCount();
                i++) {

            Object objeto
                    = combo.getItemAt(i);

            if (objeto instanceof ComboItem) {

                ComboItem item
                        = (ComboItem) objeto;

                if (item.getId() == id) {

                    combo.setSelectedIndex(i);
                    break;
                }
            }
        }
    }

    private boolean validarFormulario() {

        if (dialog.cmbCliente.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    dialog,
                    "SELECCIONE UN CLIENTE."
            );

            return false;
        }

        if (dialog.cmbEntrenador.getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    dialog,
                    "SELECCIONE UN ENTRENADOR."
            );

            return false;
        }

        if (dialog.txtNombre
                .getText()
                .trim()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    dialog,
                    "INGRESE EL NOMBRE DE LA RUTINA."
            );

            dialog.txtNombre.requestFocus();

            return false;
        }

        if (dialog.txtFechaCreacion
                .getText()
                .trim()
                .isEmpty()) {

            JOptionPane.showMessageDialog(
                    dialog,
                    "INGRESE LA FECHA DE CREACIÓN."
            );

            dialog.txtFechaCreacion.requestFocus();

            return false;
        }

        try {

            LocalDate.parse(
                    dialog.txtFechaCreacion
                            .getText()
                            .trim(),
                    formatoFecha
            );

        } catch (DateTimeParseException ex) {

            JOptionPane.showMessageDialog(
                    dialog,
                    "LA FECHA DEBE TENER EL FORMATO DD/MM/AAAA."
            );

            dialog.txtFechaCreacion.requestFocus();

            return false;
        }

        if (dialog.tblEjercicios.getRowCount() == 0) {

            JOptionPane.showMessageDialog(
                    dialog,
                    "AGREGUE AL MENOS UN EJERCICIO A LA RUTINA."
            );

            return false;
        }

        return true;
    }

    private RutinasPOO obtenerDatosRutina() {

        ComboItem cliente
                = (ComboItem) dialog
                        .cmbCliente
                        .getSelectedItem();

        ComboItem entrenador
                = (ComboItem) dialog
                        .cmbEntrenador
                        .getSelectedItem();

        LocalDate fecha = LocalDate.parse(
                dialog.txtFechaCreacion
                        .getText()
                        .trim(),
                formatoFecha
        );

        RutinasPOO rutina
                = new RutinasPOO();

        rutina.setCliente_id(
                cliente.getId()
        );

        rutina.setEntrenador_id(
                entrenador.getId()
        );

        rutina.setNombre(
                dialog.txtNombre
                        .getText()
                        .trim()
        );

        rutina.setObjetivo(
                dialog.txtObjetivo
                        .getText()
                        .trim()
        );

        rutina.setDiasEntrenamiento(
                dialog.txtDiasEntrenamiento
                        .getText()
                        .trim()
        );

        rutina.setFechaCreacion(
                Date.valueOf(fecha)
        );

        rutina.setObservaciones(
                dialog.txtObservaciones
                        .getText()
                        .trim()
        );

        rutina.setEstado(
                dialog.cmbEstado
                        .getSelectedItem()
                        .toString()
        );

        return rutina;
    }

    private void guardarRutina() {

        if (!validarFormulario()) {
            return;
        }

        RutinasPOO rutina
                = obtenerDatosRutina();

        if (editando && rutinaActual != null) {

            rutina.setRutina_id(
                    rutinaIdEditar
            );

            rutina.setFechaFinalizacion(
                    rutinaActual.getFechaFinalizacion()
            );

            boolean resultado
                    = consultas.modificarRutina(
                            rutina
                    );

            if (!resultado) {

                JOptionPane.showMessageDialog(
                        dialog,
                        "NO SE PUDO ACTUALIZAR LA RUTINA."
                );

                return;
            }

            if (!consultas.eliminarDetallesRutina(
                    rutinaIdEditar)) {

                JOptionPane.showMessageDialog(
                        dialog,
                        "NO SE PUDIERON ACTUALIZAR LOS EJERCICIOS."
                );

                return;
            }

            if (!guardarDetallesRutina(
                    rutinaIdEditar)) {

                JOptionPane.showMessageDialog(
                        dialog,
                        "LA RUTINA SE ACTUALIZÓ, "
                        + "PERO OCURRIÓ UN ERROR "
                        + "AL GUARDAR SUS EJERCICIOS."
                );

                return;
            }

            JOptionPane.showMessageDialog(
                    dialog,
                    "RUTINA ACTUALIZADA CORRECTAMENTE."
            );

            dialog.dispose();
            cargarRutinas();

        } else {

            rutina.setFechaFinalizacion(null);

            int rutinaId
                    = consultas.insertarRutina(
                            rutina
                    );

            if (rutinaId <= 0) {

                JOptionPane.showMessageDialog(
                        dialog,
                        "NO SE PUDO CREAR LA RUTINA."
                );

                return;
            }

            if (!guardarDetallesRutina(
                    rutinaId)) {

                JOptionPane.showMessageDialog(
                        dialog,
                        "LA RUTINA SE CREÓ, "
                        + "PERO OCURRIÓ UN ERROR "
                        + "AL GUARDAR SUS EJERCICIOS."
                );

                return;
            }

            JOptionPane.showMessageDialog(
                    dialog,
                    "RUTINA CREADA CORRECTAMENTE."
            );

            dialog.dispose();
            cargarRutinas();
        }
    }

    private boolean guardarDetallesRutina(
            int rutinaId) {

        DefaultTableModel tabla
                = (DefaultTableModel) dialog
                        .tblEjercicios
                        .getModel();

        for (int i = 0;
                i < tabla.getRowCount();
                i++) {

            int ejercicioId
                    = Integer.parseInt(
                            tabla.getValueAt(i, 0)
                                    .toString()
                    );

            String dia
                    = tabla.getValueAt(i, 2)
                            .toString();

            int series
                    = Integer.parseInt(
                            tabla.getValueAt(i, 3)
                                    .toString()
                    );

            int repeticiones
                    = Integer.parseInt(
                            tabla.getValueAt(i, 4)
                                    .toString()
                    );

            double peso
                    = Double.parseDouble(
                            tabla.getValueAt(i, 5)
                                    .toString()
                    );

            int descanso
                    = Integer.parseInt(
                            tabla.getValueAt(i, 6)
                                    .toString()
                    );

            String observaciones = "";

            if (tabla.getValueAt(i, 7) != null) {

                observaciones
                        = tabla.getValueAt(i, 7)
                                .toString();
            }

            boolean resultado
                    = consultas.insertarDetalleRutina(
                            rutinaId,
                            ejercicioId,
                            dia,
                            series,
                            repeticiones,
                            peso,
                            descanso,
                            observaciones
                    );

            if (!resultado) {
                return false;
            }
        }

        return true;
    }

    private void eliminarRutina() {

        int id = obtenerIdSeleccionado();

        if (id == -1) {
            return;
        }

        int respuesta
                = JOptionPane.showConfirmDialog(
                        vista,
                        "¿ESTÁ SEGURO DE ELIMINAR ESTA RUTINA?",
                        "CONFIRMAR ELIMINACIÓN",
                        JOptionPane.YES_NO_OPTION
                );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        consultas.eliminarDetallesRutina(id);

        if (consultas.eliminarRutina(id)) {

            JOptionPane.showMessageDialog(
                    vista,
                    "RUTINA ELIMINADA CORRECTAMENTE."
            );

            cargarRutinas();

        } else {

            JOptionPane.showMessageDialog(
                    vista,
                    "NO SE PUDO ELIMINAR LA RUTINA."
            );
        }
    }

    private void cancelar() {

        dialog.dispose();

        editando = false;
        rutinaIdEditar = 0;
        rutinaActual = null;
    }

    private void quitarEjercicio() {

        int fila
                = dialog.tblEjercicios
                        .getSelectedRow();

        if (fila == -1) {

            JOptionPane.showMessageDialog(
                    dialog,
                    "SELECCIONE UN EJERCICIO."
            );

            return;
        }

        DefaultTableModel tabla
                = (DefaultTableModel) dialog
                        .tblEjercicios
                        .getModel();

        tabla.removeRow(fila);
    }

    private void abrirAgregarEjercicio() {

        cargarEjercicios();

        limpiarDialogEjercicio();

        activarNuevoEjercicio(false);

        dialogEjercicio.setTitle(
                "Agregar ejercicio a la rutina"
        );

        dialogEjercicio.setLocationRelativeTo(
                dialog
        );

        dialogEjercicio.setVisible(true);
    }

    private void limpiarDialogEjercicio() {

        dialogEjercicio.txtNombreEjercicio.setText("");
        dialogEjercicio.txtGrupoMuscular.setText("");
        dialogEjercicio.txtDescripcion.setText("");

        dialogEjercicio.txtSeries.setText("3");
        dialogEjercicio.txtRepeticiones.setText("10");
        dialogEjercicio.txtPeso.setText("0");
        dialogEjercicio.txtDescanso.setText("60");
        dialogEjercicio.txtObservaciones.setText("");

        dialogEjercicio.cmbEstadoEjercicio
                .setSelectedItem("Activo");

        if (dialogEjercicio.cmbDia.getItemCount() > 0) {
            dialogEjercicio.cmbDia.setSelectedIndex(0);
        }

        if (dialogEjercicio.cmbEjercicio.getItemCount() > 0) {
            dialogEjercicio.cmbEjercicio.setSelectedIndex(0);
        }
    }

    private void activarNuevoEjercicio(
            boolean activar) {

        dialogEjercicio.txtNombreEjercicio
                .setEnabled(activar);

        dialogEjercicio.txtGrupoMuscular
                .setEnabled(activar);

        dialogEjercicio.txtDescripcion
                .setEnabled(activar);

        dialogEjercicio.cmbEstadoEjercicio
                .setEnabled(activar);

        dialogEjercicio.btnGuardarEjercicio
                .setEnabled(activar);
    }

    private void nuevoEjercicio() {

        activarNuevoEjercicio(true);

        dialogEjercicio.txtNombreEjercicio
                .setText("");

        dialogEjercicio.txtGrupoMuscular
                .setText("");

        dialogEjercicio.txtDescripcion
                .setText("");

        dialogEjercicio.cmbEstadoEjercicio
                .setSelectedItem("Activo");

        dialogEjercicio.txtNombreEjercicio
                .requestFocus();
    }

    private void guardarEjercicioNuevo() {

        String nombre
                = dialogEjercicio
                        .txtNombreEjercicio
                        .getText()
                        .trim();

        String grupo
                = dialogEjercicio
                        .txtGrupoMuscular
                        .getText()
                        .trim();

        String descripcion
                = dialogEjercicio
                        .txtDescripcion
                        .getText()
                        .trim();

        String estado
                = dialogEjercicio
                        .cmbEstadoEjercicio
                        .getSelectedItem()
                        .toString();

        if (nombre.isEmpty()) {

            JOptionPane.showMessageDialog(
                    dialogEjercicio,
                    "INGRESE EL NOMBRE DEL EJERCICIO."
            );

            dialogEjercicio.txtNombreEjercicio
                    .requestFocus();

            return;
        }

        int ejercicioId
                = consultas.insertarEjercicio(
                        nombre,
                        grupo,
                        descripcion,
                        estado
                );

        if (ejercicioId <= 0) {

            JOptionPane.showMessageDialog(
                    dialogEjercicio,
                    "NO SE PUDO CREAR EL EJERCICIO."
            );

            return;
        }

        JOptionPane.showMessageDialog(
                dialogEjercicio,
                "EJERCICIO CREADO CORRECTAMENTE."
        );

        cargarEjercicios();

        seleccionarComboPorId(
                dialogEjercicio.cmbEjercicio,
                ejercicioId
        );

        activarNuevoEjercicio(false);
    }

    private boolean validarDatosEjercicioRutina() {

        if (dialogEjercicio.cmbEjercicio
                .getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    dialogEjercicio,
                    "SELECCIONE UN EJERCICIO."
            );

            return false;
        }

        if (dialogEjercicio.cmbDia
                .getSelectedItem() == null) {

            JOptionPane.showMessageDialog(
                    dialogEjercicio,
                    "SELECCIONE UN DÍA."
            );

            return false;
        }

        try {

            int series = Integer.parseInt(
                    dialogEjercicio.txtSeries
                            .getText()
                            .trim()
            );

            int repeticiones = Integer.parseInt(
                    dialogEjercicio.txtRepeticiones
                            .getText()
                            .trim()
            );

            double peso = Double.parseDouble(
                    dialogEjercicio.txtPeso
                            .getText()
                            .trim()
            );

            int descanso = Integer.parseInt(
                    dialogEjercicio.txtDescanso
                            .getText()
                            .trim()
            );

            if (series <= 0) {

                JOptionPane.showMessageDialog(
                        dialogEjercicio,
                        "LAS SERIES DEBEN SER MAYORES A 0."
                );

                return false;
            }

            if (repeticiones <= 0) {

                JOptionPane.showMessageDialog(
                        dialogEjercicio,
                        "LAS REPETICIONES DEBEN SER MAYORES A 0."
                );

                return false;
            }

            if (peso < 0) {

                JOptionPane.showMessageDialog(
                        dialogEjercicio,
                        "EL PESO NO PUEDE SER NEGATIVO."
                );

                return false;
            }

            if (descanso < 0) {

                JOptionPane.showMessageDialog(
                        dialogEjercicio,
                        "EL DESCANSO NO PUEDE SER NEGATIVO."
                );

                return false;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    dialogEjercicio,
                    "SERIES, REPETICIONES, PESO Y DESCANSO "
                    + "DEBEN SER VALORES NUMÉRICOS."
            );

            return false;
        }

        return true;
    }

    private void agregarEjercicioARutina() {

        if (!validarDatosEjercicioRutina()) {
            return;
        }

        ComboItem ejercicio
                = (ComboItem) dialogEjercicio
                        .cmbEjercicio
                        .getSelectedItem();

        String dia
                = dialogEjercicio
                        .cmbDia
                        .getSelectedItem()
                        .toString();

        int series
                = Integer.parseInt(
                        dialogEjercicio
                                .txtSeries
                                .getText()
                                .trim()
                );

        int repeticiones
                = Integer.parseInt(
                        dialogEjercicio
                                .txtRepeticiones
                                .getText()
                                .trim()
                );

        double peso
                = Double.parseDouble(
                        dialogEjercicio
                                .txtPeso
                                .getText()
                                .trim()
                );

        int descanso
                = Integer.parseInt(
                        dialogEjercicio
                                .txtDescanso
                                .getText()
                                .trim()
                );

        String observaciones
                = dialogEjercicio
                        .txtObservaciones
                        .getText()
                        .trim();

        DefaultTableModel tabla
                = (DefaultTableModel) dialog
                        .tblEjercicios
                        .getModel();

        Object[] fila = {
            ejercicio.getId(),
            ejercicio.toString(),
            dia,
            series,
            repeticiones,
            peso,
            descanso,
            observaciones
        };

        tabla.addRow(fila);

        ocultarColumnasEjercicios();

        dialogEjercicio.dispose();
    }

    private void cancelarEjercicio() {

        dialogEjercicio.dispose();

        activarNuevoEjercicio(false);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnBuscar) {

            buscar();

        } else if (e.getSource()
                == vista.btnEliminar) {

            eliminarRutina();

        } else if (e.getSource()
                == vista.btnNuevo) {

            nuevaRutina();

        } else if (e.getSource()
                == vista.btnEditar) {

            editarRutina();

        } else if (e.getSource()
                == vista.cmbEstadoRutina) {

            buscar();

        } else if (e.getSource()
                == dialog.btnGuardar) {

            guardarRutina();

        } else if (e.getSource()
                == dialog.btnCancelar) {

            cancelar();

        } else if (e.getSource()
                == dialog.btnAgregarEjercicio) {

            abrirAgregarEjercicio();

        } else if (e.getSource()
                == dialog.btnQuitarEjercicio) {

            quitarEjercicio();

        } else if (e.getSource()
                == dialogEjercicio.btnNuevoEjercicio) {

            nuevoEjercicio();

        } else if (e.getSource()
                == dialogEjercicio.btnGuardarEjercicio) {

            guardarEjercicioNuevo();

        } else if (e.getSource()
                == dialogEjercicio.btnGuardarRutina) {

            agregarEjercicioARutina();

        } else if (e.getSource()
                == dialogEjercicio.btnCancelar) {

            cancelarEjercicio();
        }
    }

    private static class ComboItem {

        private int id;
        private String texto;

        public ComboItem(
                int id,
                String texto) {

            this.id = id;
            this.texto = texto;
        }

        public int getId() {
            return id;
        }

        @Override
        public String toString() {
            return texto;
        }
    }
}