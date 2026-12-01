package biggym;

import Modelo.ClientesPOO;
import Modelo.ConsultasClientes;
import Modelo.ConsultasEntrenadores;
import Modelo.ConsultasMembresias;
import Modelo.ConsultasUsuarios;
import Modelo.EntrenadoresPOO;
import Modelo.MembresiasPOO;
import Modelo.ConsultasRutinas;
import Modelo.RutinasPOO;
import Modelo.ConsultasProductos;
import Modelo.ConsultasInventario;
import Modelo.ConsultasProveedores;
import Modelo.ConsultasCategorias;
import Modelo.ConsultasVentas;
import Modelo.GeneradorReportes;

import Vistas.RutinaFormDialog;
import Vistas.EjercicioRutinaDialog;
import Vistas.ProductoFormDialog;
import Vistas.ProveedorFormDialog;
import Vistas.CajaPanel;
import Vistas.ClienteFormDialog;
import Vistas.ClientesPanel;
import Vistas.EntrenadorFormDialog;
import Vistas.EntrenadoresPanel;
import Vistas.InventarioPanel;
import Vistas.Login;
import Vistas.MembresiaFormDialog;
import Vistas.MembresiasPanel;
import Vistas.MenbresiasPanelClientes1;
import Vistas.Principal;
import Vistas.PrincipalCliente;
import Vistas.ReportesPanel;
import Vistas.RutinasPanel;
import Vistas.RutinasPanelClientes;
import Vistas.UsuariosPanel;
import Vistas.VentasPanel;

import controladores.ControladorRutinas;
import controladores.ControladorInventario;
import controladores.ControladorClientes;
import controladores.ControladorEntrenadores;
import controladores.ControladorLogin;
import controladores.ControladorMembresias;
import controladores.ControladorPrincipal;
import controladores.ControladorUsuarios;
import controladores.ControladorVentas;
import controladores.ControladorCaja;
import controladores.ControladorReportes;
import controladores.ControladorInterfazCliente;
import controladores.ControladorMembresiasClientes;
import controladores.ControladorRutinasClientes;

import javax.swing.SwingUtilities;


public class BigGym {

    public static Login log;
    public static Principal pri;
    private static ControladorCaja controladorCaja;
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            
            log = new Login();
            pri = new Principal();


            // Paneles del sistema

            ClientesPanel clientes = new ClientesPanel();
            EntrenadoresPanel entrenadores = new EntrenadoresPanel();
            MembresiasPanel membresias = new MembresiasPanel();
            RutinasPanel rutinas = new RutinasPanel();
            InventarioPanel inventario = new InventarioPanel();
            VentasPanel ventas = new VentasPanel();
            CajaPanel caja = new CajaPanel();
            ReportesPanel reportes = new ReportesPanel();
            UsuariosPanel usuarios = new UsuariosPanel();

            // Controlado Cliente
            ClientesPOO modeloCliente = new ClientesPOO();
            ConsultasClientes consultasClientes = new ConsultasClientes();
            ClienteFormDialog dialogoCliente = new ClienteFormDialog();
            ControladorClientes controladorClientes = new ControladorClientes(modeloCliente,clientes,consultasClientes,dialogoCliente);

            MembresiasPOO modeloMembresia = new MembresiasPOO();
            ConsultasMembresias consultasMembresias = new ConsultasMembresias();
            MembresiaFormDialog dialogoMembresia = new MembresiaFormDialog(pri, true);
            ControladorMembresias controladorMembresias = new ControladorMembresias(
                    modeloMembresia,
                    membresias,
                    consultasMembresias,
                    consultasClientes,
                    dialogoMembresia
            );

            // Controlador Entrenadores
            EntrenadoresPOO modeloEntrenador = new EntrenadoresPOO();
            ConsultasEntrenadores consultasEntrenadores = new ConsultasEntrenadores();
            EntrenadorFormDialog dialogoEntrenador = new EntrenadorFormDialog(pri, true);
            ControladorEntrenadores controladorEntrenadores = new ControladorEntrenadores(modeloEntrenador,entrenadores,consultasEntrenadores,dialogoEntrenador);


            // Controlador Rutinas
            RutinasPOO modeloRutina = new RutinasPOO();
            ConsultasRutinas consultasRutinas = new ConsultasRutinas();
            RutinaFormDialog dialogoRutina = new RutinaFormDialog(pri, true);
            EjercicioRutinaDialog dialogoEjercicio = new EjercicioRutinaDialog(pri, true);
            ControladorRutinas controladorRutinas = new ControladorRutinas(rutinas,dialogoRutina,dialogoEjercicio,consultasRutinas,consultasClientes,consultasEntrenadores,modeloRutina);

            // Controlado Inventario
            ConsultasProductos consultasProductos = new ConsultasProductos();
            ConsultasInventario consultasInventario = new ConsultasInventario();
            ConsultasProveedores consultasProveedores = new ConsultasProveedores();
            ConsultasCategorias consultasCategorias = new ConsultasCategorias();
            ProductoFormDialog dialogoProducto = new ProductoFormDialog(pri, true);
            ProveedorFormDialog dialogoProveedor = new ProveedorFormDialog(pri, true);
            ControladorInventario controladorInventario
                    = new ControladorInventario(
                            inventario,
                            dialogoProducto,
                            dialogoProveedor,
                            consultasProductos,
                            consultasInventario,
                            consultasProveedores,
                            consultasCategorias
                    );

            // Controlador punto de ventas
            ConsultasVentas consultasVentas = new ConsultasVentas();
            ControladorVentas controladorVentas = new ControladorVentas(ventas,consultasVentas);


            // Controlado de caja
            controladorCaja = new ControladorCaja(caja);

            // Controlador de reportes (JasperReports)
            new ControladorReportes(reportes, new GeneradorReportes());

            // Controlado de usuarios
            ControladorUsuarios controladorUsuarios = new ControladorUsuarios(usuarios);

            // Controlador menu principal
            ControladorPrincipal controladorPrincipal
                    = new ControladorPrincipal(
                            pri,
                            clientes,
                            entrenadores,
                            membresias,
                            rutinas,
                            inventario,
                            ventas,
                            caja,
                            reportes,
                            usuarios,
                            controladorClientes::recargarClientes,
                            controladorMembresias::recargarMembresias
                    );

            controladorPrincipal.iniciar();

            // Controlador Login
            ConsultasUsuarios consultasUsuarios = new ConsultasUsuarios();
            ControladorLogin controladorLogin = new ControladorLogin(log,consultasUsuarios,pri);

            // Mostrar Login
            log.setLocationRelativeTo(null);
            log.setVisible(true);

        });
    }
    
    public static void actualizarCaja() {

    if (controladorCaja != null) {
        controladorCaja.cargarCaja();
    }
}

    public static void mostrarLogin() {
        log = new Login();
        new ControladorLogin(log, new ConsultasUsuarios(), pri);
        log.setLocationRelativeTo(null);
        log.setVisible(true);
    }

    public static void iniciarSistema(String usuario, int rolId) {

        System.out.println("BIGGYM - INICIO DE SESIÓN");
        System.out.println("Usuario: " + usuario);
        System.out.println("Rol ID: " + rolId);

        if (rolId == 3) {
            PrincipalCliente principalCliente = new PrincipalCliente();
            principalCliente.setUsuarioActual(usuario, "Cliente");

            RutinasPanelClientes panelRutinas =
                    new RutinasPanelClientes();
            MenbresiasPanelClientes1 panelMembresias =
                    new MenbresiasPanelClientes1();
            ConsultasClientes consultasClientes =
                    new ConsultasClientes();

            new ControladorRutinasClientes(
                    panelRutinas,
                    consultasClientes
            );
            new ControladorMembresiasClientes(
                    panelMembresias,
                    consultasClientes
            );
            new ControladorInterfazCliente(
                    principalCliente,
                    panelRutinas,
                    panelMembresias
            );

            log.dispose();
            principalCliente.setLocationRelativeTo(null);
            principalCliente.setVisible(true);
            return;
        }



        // Datos del usuario
        pri.lblUsuarioActual.setText(usuario);


        // Deshabilitar los modulos

        pri.btnClientes.setEnabled(false);
        pri.btnEntrenadores.setEnabled(false);
        pri.btnRutinas.setEnabled(false);
        pri.btnMembresias.setEnabled(false);
        pri.btnInventario.setEnabled(false);
        pri.btnVentas.setEnabled(false);
        pri.btnCaja.setEnabled(false);
        pri.btnReportes.setEnabled(false);
        pri.btnUsuarios.setEnabled(false);


        // Permisos por rol
       
        switch (rolId) {

            case 1:

                pri.btnClientes.setEnabled(true);
                pri.btnEntrenadores.setEnabled(true);
                pri.btnRutinas.setEnabled(true);
                pri.btnMembresias.setEnabled(true);
                pri.btnInventario.setEnabled(true);
                pri.btnVentas.setEnabled(true);
                pri.btnCaja.setEnabled(true);
                pri.btnReportes.setEnabled(true);
                pri.btnUsuarios.setEnabled(true);

                pri.lblRolActual.setText("Administrador");

                break;

            case 2:

                pri.btnClientes.setEnabled(true);
                pri.btnRutinas.setEnabled(true);
                pri.btnVentas.setEnabled(true);

                pri.lblRolActual.setText("Entrenador");

                break;
                
            default:

                System.out.println("Rol no válido.");
                return;
        }


        // Caja despues del login
        // Solo el administrador tiene acceso al módulo Caja en la configuración actual.
        if (rolId == 1 && controladorCaja != null) {
            controladorCaja.cargarCaja();

            System.out.println( "Caja asociada a la sesión: " + Modelo.Sesion.getCaja_id());
        }

        // Actualizar y mostrar ventana principal

        pri.revalidate();
        pri.repaint();
        log.dispose();
        pri.setLocationRelativeTo(null);
        pri.setVisible(true);
        pri.toFront();
    }
}
