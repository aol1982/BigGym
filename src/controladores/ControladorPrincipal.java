package controladores;

import Vistas.CajaPanel;
import Vistas.ClientesPanel;
import Vistas.EntrenadoresPanel;
import Vistas.InventarioPanel;
import Vistas.MembresiasPanel;
import Vistas.Principal;
import Vistas.ReportesPanel;
import Vistas.RutinasPanel;
import Vistas.UsuariosPanel;
import Vistas.VentasPanel;
import biggym.BigGym;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorPrincipal implements ActionListener {

    private final Principal formPrincipal;
    private final ClientesPanel formClientes;
    private final EntrenadoresPanel formEntrenadores;
    private final MembresiasPanel formMembresias;
    private final RutinasPanel formRutinas;
    private final InventarioPanel formInventario;
    private final VentasPanel formVentas;
    private final CajaPanel formCaja;
    private final ReportesPanel formReportes;
    private final UsuariosPanel formUsuarios;
    private final Runnable recargarClientes;
    private final Runnable recargarMembresias;

    public ControladorPrincipal(
            Principal formPrincipal,
            ClientesPanel formClientes,
            EntrenadoresPanel formEntrenadores,
            MembresiasPanel formMembresias,
            RutinasPanel formRutinas,
            InventarioPanel formInventario,
            VentasPanel formVentas,
            CajaPanel formCaja,
            ReportesPanel formReportes,
            UsuariosPanel formUsuarios,
            Runnable recargarClientes,
            Runnable recargarMembresias) {

        this.formPrincipal = formPrincipal;
        this.formClientes = formClientes;
        this.formEntrenadores = formEntrenadores;
        this.formMembresias = formMembresias;
        this.formRutinas = formRutinas;
        this.formInventario = formInventario;
        this.formVentas = formVentas;
        this.formCaja = formCaja;
        this.formReportes = formReportes;
        this.formUsuarios = formUsuarios;
        this.recargarClientes = recargarClientes;
        this.recargarMembresias = recargarMembresias;

        this.formPrincipal.btnClientes.addActionListener(this);
        this.formPrincipal.btnEntrenadores.addActionListener(this);
        this.formPrincipal.btnMembresias.addActionListener(this);
        this.formPrincipal.btnRutinas.addActionListener(this);
        this.formPrincipal.btnInventario.addActionListener(this);
        this.formPrincipal.btnVentas.addActionListener(this);
        this.formPrincipal.btnCaja.addActionListener(this);
        this.formPrincipal.btnReportes.addActionListener(this);
        this.formPrincipal.btnUsuarios.addActionListener(this);
    }

    public void iniciar() {

        formPrincipal.setLocationRelativeTo(null);
    }

    private void mostrarClientes() {

        formPrincipal.panelContenedor.removeAll();

        formClientes.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formClientes);

        formClientes.setVisible(true);
        recargarClientes.run();

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarEntrenadores() {

        formPrincipal.panelContenedor.removeAll();

        formEntrenadores.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formEntrenadores);

        formEntrenadores.setVisible(true);

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarMembresias() {

        formPrincipal.panelContenedor.removeAll();

        formMembresias.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formMembresias);

        formMembresias.setVisible(true);
        recargarMembresias.run();

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarRutinas() {

        formPrincipal.panelContenedor.removeAll();

        formRutinas.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formRutinas);

        formRutinas.setVisible(true);

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarInventario() {

        formPrincipal.panelContenedor.removeAll();

        formInventario.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formInventario);

        formInventario.setVisible(true);

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarVentas() {

        formPrincipal.panelContenedor.removeAll();

        formVentas.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formVentas);

        formVentas.setVisible(true);

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarCaja() {

        formPrincipal.panelContenedor.removeAll();

        formCaja.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formCaja);

        formCaja.setVisible(true);

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarReportes() {

        formPrincipal.panelContenedor.removeAll();

        formReportes.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formReportes);

        formReportes.setVisible(true);

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    private void mostrarUsuarios() {

        formPrincipal.panelContenedor.removeAll();

        formUsuarios.setBounds(
                0,
                0,
                formPrincipal.panelContenedor.getWidth(),
                formPrincipal.panelContenedor.getHeight()
        );

        formPrincipal.panelContenedor.add(formUsuarios);

        formUsuarios.setVisible(true);

        formPrincipal.panelContenedor.revalidate();
        formPrincipal.panelContenedor.repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == formPrincipal.btnClientes) {
            mostrarClientes();
        }

        if (e.getSource() == formPrincipal.btnEntrenadores) {
            mostrarEntrenadores();
        }

        if (e.getSource() == formPrincipal.btnMembresias) {
            mostrarMembresias();
        }

        if (e.getSource() == formPrincipal.btnRutinas) {
            mostrarRutinas();
        }

        if (e.getSource() == formPrincipal.btnInventario) {
            mostrarInventario();
        }

        if (e.getSource() == formPrincipal.btnVentas) {
            mostrarVentas();
        }

        if (e.getSource() == formPrincipal.btnCaja) {

            BigGym.actualizarCaja();

            mostrarCaja();
        }

        if (e.getSource() == formPrincipal.btnReportes) {
            mostrarReportes();
        }

        if (e.getSource() == formPrincipal.btnUsuarios) {
            mostrarUsuarios();
        }
    }
}
