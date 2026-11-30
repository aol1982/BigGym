package controladores;

import Modelo.CajaPOO;
import Modelo.ConsultasCaja;
import Modelo.MovimientosCajaPOO;
import Modelo.Sesion;
import Vistas.CajaPanel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ControladorCaja implements ActionListener {

    private CajaPanel vista;
    private ConsultasCaja consultas;
    private CajaPOO cajaActual;

    public ControladorCaja(CajaPanel vista) {

    this.vista = vista;
    this.consultas = new ConsultasCaja();

    this.vista.btnAbrirCaja.addActionListener(this);
    this.vista.btnCerrarCaja.addActionListener(this);
    this.vista.btnRegistrarIngreso.addActionListener(this);
    this.vista.btnRegistrarEgreso.addActionListener(this);

    mostrarCajaCerrada();
}

    public void actualizarCaja() {
        cargarCaja();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vista.btnAbrirCaja) {
            abrirCaja();
        }

        if (e.getSource() == vista.btnCerrarCaja) {
            cerrarCaja();
        }

        if (e.getSource() == vista.btnRegistrarIngreso) {
            registrarIngreso();
        }

        if (e.getSource() == vista.btnRegistrarEgreso) {
            registrarEgreso();
        }
    }

    public void cargarCaja() {

        cajaActual = consultas.buscarCajaAbierta();

        if (cajaActual != null) {

            Sesion.setCaja_id(
                    cajaActual.getCaja_id()
            );

            mostrarCajaAbierta();

        } else {

            Sesion.setCaja_id(0);

            mostrarCajaCerrada();
        }
    }

    private void mostrarCajaAbierta() {

        vista.lblEstadoCaja.setText(
                "Caja abierta"
        );

        vista.lblFondoInicial.setText(
                formatoMoneda(
                        cajaActual.getMontoInicial()
                )
        );

        vista.btnAbrirCaja.setEnabled(false);
        vista.btnCerrarCaja.setEnabled(true);
        vista.btnRegistrarIngreso.setEnabled(true);
        vista.btnRegistrarEgreso.setEnabled(true);

        actualizarTotales();
        cargarMovimientos();
    }

    private void mostrarCajaCerrada() {

        vista.lblEstadoCaja.setText(
                "Caja cerrada"
        );

        vista.lblFondoInicial.setText(
                "L. 0.00"
        );

        vista.lblIngresosDia.setText(
                "L. 0.00"
        );

        vista.lblEgresosDia.setText(
                "L. 0.00"
        );

        vista.lblTotalCaja.setText(
                "L. 0.00"
        );

        vista.btnAbrirCaja.setEnabled(true);
        vista.btnCerrarCaja.setEnabled(false);
        vista.btnRegistrarIngreso.setEnabled(false);
        vista.btnRegistrarEgreso.setEnabled(false);

        limpiarTabla();
    }

    private void abrirCaja() {

        if (Sesion.getCaja_id() > 0) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Ya existe una caja abierta",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String montoTexto = JOptionPane.showInputDialog(
                vista,
                "Ingrese el fondo inicial:",
                "Abrir caja",
                JOptionPane.QUESTION_MESSAGE
        );

        if (montoTexto == null) {
            return;
        }

        montoTexto = montoTexto.trim();

        if (montoTexto.isEmpty()) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Debe ingresar el fondo inicial",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        double montoInicial;

        try {

            montoInicial = Double.parseDouble(
                    montoTexto
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Ingrese un monto válido",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (montoInicial < 0) {

            JOptionPane.showMessageDialog(
                    vista,
                    "El fondo inicial no puede ser negativo",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String observaciones = JOptionPane.showInputDialog(
                vista,
                "Observaciones de apertura:",
                "Abrir caja",
                JOptionPane.QUESTION_MESSAGE
        );

        if (observaciones == null) {
            observaciones = "";
        }

        CajaPOO nuevaCaja = new CajaPOO();

        nuevaCaja.setUsuario_id(
                Sesion.getUsuario_id()
        );

        nuevaCaja.setMontoInicial(
                montoInicial
        );

        nuevaCaja.setEstado(
                "Abierta"
        );

        nuevaCaja.setObservaciones(
                observaciones
        );

        int cajaId = consultas.abrirCaja(
                nuevaCaja
        );

        if (cajaId > 0) {

            Sesion.setCaja_id(
                    cajaId
            );

            cajaActual = nuevaCaja;

            JOptionPane.showMessageDialog(
                    vista,
                    "CAJA ABIERTA CORRECTAMENTE",
                    "Caja",
                    JOptionPane.INFORMATION_MESSAGE
            );

            cargarCaja();
        }
    }

    private void registrarIngreso() {

        if (Sesion.getCaja_id() <= 0) {

            JOptionPane.showMessageDialog(
                    vista,
                    "No hay una caja abierta",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String montoTexto = JOptionPane.showInputDialog(
                vista,
                "Ingrese el monto del ingreso:",
                "Registrar ingreso",
                JOptionPane.QUESTION_MESSAGE
        );

        if (montoTexto == null) {
            return;
        }

        double monto;

        try {

            monto = Double.parseDouble(
                    montoTexto.trim()
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Ingrese un monto válido",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (monto <= 0) {

            JOptionPane.showMessageDialog(
                    vista,
                    "El monto debe ser mayor que cero",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String descripcion = JOptionPane.showInputDialog(
                vista,
                "Descripción del ingreso:",
                "Registrar ingreso",
                JOptionPane.QUESTION_MESSAGE
        );

        if (descripcion == null) {
            return;
        }

        descripcion = descripcion.trim();

        if (descripcion.isEmpty()) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Debe ingresar una descripción",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        MovimientosCajaPOO movimiento
                = new MovimientosCajaPOO();

        movimiento.setCaja_id(
                Sesion.getCaja_id()
        );

        movimiento.setUsuario_id(
                Sesion.getUsuario_id()
        );

        movimiento.setTipo(
                "Ingreso"
        );

        movimiento.setDescripcion(
                descripcion
        );

        movimiento.setMonto(
                monto
        );

        movimiento.setVenta_id(null);
        movimiento.setPagoMembresia_id(null);

        boolean registrado
                = consultas.registrarMovimiento(
                        movimiento
                );

        if (registrado) {

            JOptionPane.showMessageDialog(
                    vista,
                    "INGRESO REGISTRADO CORRECTAMENTE",
                    "Caja",
                    JOptionPane.INFORMATION_MESSAGE
            );

            actualizarTotales();
            cargarMovimientos();
        }
    }

    private void registrarEgreso() {

        if (Sesion.getCaja_id() <= 0) {

            JOptionPane.showMessageDialog(
                    vista,
                    "No hay una caja abierta",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String montoTexto = JOptionPane.showInputDialog(
                vista,
                "Ingrese el monto del egreso:",
                "Registrar egreso",
                JOptionPane.QUESTION_MESSAGE
        );

        if (montoTexto == null) {
            return;
        }

        double monto;

        try {

            monto = Double.parseDouble(
                    montoTexto.trim()
            );

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Ingrese un monto válido",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        if (monto <= 0) {

            JOptionPane.showMessageDialog(
                    vista,
                    "El monto debe ser mayor que cero",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        double totalCaja
                = consultas.calcularTotalCaja(
                        Sesion.getCaja_id()
                );

        if (monto > totalCaja) {

            JOptionPane.showMessageDialog(
                    vista,
                    "No hay suficiente dinero en caja"
                    + "\nDisponible: "
                    + formatoMoneda(totalCaja),
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String descripcion = JOptionPane.showInputDialog(
                vista,
                "Descripción del egreso:",
                "Registrar egreso",
                JOptionPane.QUESTION_MESSAGE
        );

        if (descripcion == null) {
            return;
        }

        descripcion = descripcion.trim();

        if (descripcion.isEmpty()) {

            JOptionPane.showMessageDialog(
                    vista,
                    "Debe ingresar una descripción",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        MovimientosCajaPOO movimiento
                = new MovimientosCajaPOO();

        movimiento.setCaja_id(
                Sesion.getCaja_id()
        );

        movimiento.setUsuario_id(
                Sesion.getUsuario_id()
        );

        movimiento.setTipo(
                "Egreso"
        );

        movimiento.setDescripcion(
                descripcion
        );

        movimiento.setMonto(
                monto
        );

        movimiento.setVenta_id(null);
        movimiento.setPagoMembresia_id(null);

        boolean registrado
                = consultas.registrarMovimiento(
                        movimiento
                );

        if (registrado) {

            JOptionPane.showMessageDialog(
                    vista,
                    "EGRESO REGISTRADO CORRECTAMENTE",
                    "Caja",
                    JOptionPane.INFORMATION_MESSAGE
            );

            actualizarTotales();
            cargarMovimientos();
        }
    }

    private void cerrarCaja() {

        if (Sesion.getCaja_id() <= 0) {

            JOptionPane.showMessageDialog(
                    vista,
                    "No hay una caja abierta",
                    "Caja",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        double totalCaja
                = consultas.calcularTotalCaja(
                        Sesion.getCaja_id()
                );

        int opcion = JOptionPane.showConfirmDialog(
                vista,
                "Total actual en caja: "
                + formatoMoneda(totalCaja)
                + "\n\n¿Desea cerrar la caja?",
                "Cerrar caja",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (opcion != JOptionPane.YES_OPTION) {
            return;
        }

        String observaciones = JOptionPane.showInputDialog(
                vista,
                "Observaciones del cierre:",
                "Cerrar caja",
                JOptionPane.QUESTION_MESSAGE
        );

        if (observaciones == null) {
            observaciones = "";
        }

        boolean cerrada
                = consultas.cerrarCaja(
                        Sesion.getCaja_id(),
                        totalCaja,
                        observaciones
                );

        if (cerrada) {

            JOptionPane.showMessageDialog(
                    vista,
                    "CAJA CERRADA CORRECTAMENTE"
                    + "\nTOTAL FINAL: "
                    + formatoMoneda(totalCaja),
                    "Caja",
                    JOptionPane.INFORMATION_MESSAGE
            );

            Sesion.setCaja_id(0);
            cajaActual = null;

            mostrarCajaCerrada();
        }
    }

    private void actualizarTotales() {

        if (Sesion.getCaja_id() <= 0) {
            return;
        }

        double ingresos
                = consultas.calcularIngresos(
                        Sesion.getCaja_id()
                );

        double egresos
                = consultas.calcularEgresos(
                        Sesion.getCaja_id()
                );

        double total
                = consultas.calcularTotalCaja(
                        Sesion.getCaja_id()
                );

        vista.lblIngresosDia.setText(
                formatoMoneda(ingresos)
        );

        vista.lblEgresosDia.setText(
                formatoMoneda(egresos)
        );

        vista.lblTotalCaja.setText(
                formatoMoneda(total)
        );

        if (cajaActual != null) {

            vista.lblFondoInicial.setText(
                    formatoMoneda(
                            cajaActual.getMontoInicial()
                    )
            );
        }
    }

    private void cargarMovimientos() {

        DefaultTableModel modelo
                = new DefaultTableModel();

        modelo.addColumn("Fecha y hora");
        modelo.addColumn("Tipo");
        modelo.addColumn("Descripción");
        modelo.addColumn("Monto");
        modelo.addColumn("Usuario");

        if (Sesion.getCaja_id() > 0) {

            ArrayList<MovimientosCajaPOO> lista
                    = consultas.listarMovimientos(
                            Sesion.getCaja_id()
                    );

            for (int i = 0; i < lista.size(); i++) {

                MovimientosCajaPOO movimiento
                        = lista.get(i);

                Object[] fila = new Object[5];

                fila[0] = movimiento.getFechaHora();
                fila[1] = movimiento.getTipo();
                fila[2] = movimiento.getDescripcion();
                fila[3] = formatoMoneda(
                        movimiento.getMonto()
                );
                fila[4] = movimiento.getUsuario();

                modelo.addRow(fila);
            }
        }

        vista.tblMovimientos.setModel(
                modelo
        );
    }

    private void limpiarTabla() {

        DefaultTableModel modelo
                = new DefaultTableModel();

        modelo.addColumn("Fecha y hora");
        modelo.addColumn("Tipo");
        modelo.addColumn("Descripción");
        modelo.addColumn("Monto");
        modelo.addColumn("Usuario");

        vista.tblMovimientos.setModel(
                modelo
        );
    }

    private String formatoMoneda(double monto) {

        return String.format(
                "L. %.2f",
                monto
        );
    }
}