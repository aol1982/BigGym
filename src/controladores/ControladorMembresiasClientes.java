
package controladores;

import Modelo.ConsultasClientes;
import Modelo.MembresiasPOO;
import Modelo.Sesion;
import Vistas.MenbresiasPanelClientes1;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC_User
 */
public class ControladorMembresiasClientes implements ActionListener {

    private static MenbresiasPanelClientes1 Vistas;
    private ConsultasClientes conBD;
    private DefaultTableModel modelo;

    public ControladorMembresiasClientes(MenbresiasPanelClientes1 Vistas, ConsultasClientes conBD) {
        this.Vistas = Vistas;
        this.conBD = conBD;
        Vistas.btnMostrar.addActionListener(this);
    }

    public void llenarTabla() {
    modelo = (DefaultTableModel) Vistas.tblRutinas.getModel();
    modelo.setRowCount(0);
    int usuario_id = Sesion.getUsuario_id();

    ArrayList<MembresiasPOO> lista = conBD.leerMembresiasCliente(usuario_id);

    for (MembresiasPOO membresia : lista) {

        Object[] datos = new Object[4];

        datos[0] = membresia.getNombrePlan();
        datos[1] = membresia.getFechaInicio();
        datos[2] = membresia.getFechaVencimiento();
        datos[3] = membresia.getEstado();

        modelo.addRow(datos);
    }
}

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == Vistas.btnMostrar) {
            llenarTabla();
        }
    }

}
