
package controladores;

import Modelo.ConsultasClientes;
import Modelo.Detalle_rutinaPOO;
import Modelo.Sesion;
import Vistas.RutinasPanelClientes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author PC_User
 */
public class ControladorRutinasClientes implements ActionListener {
    
    private RutinasPanelClientes vista;
    private ConsultasClientes conBD;
     private DefaultTableModel modelo;

    public ControladorRutinasClientes(RutinasPanelClientes vista, ConsultasClientes conBD) {
        this.vista = vista;
        this.conBD = conBD;
        //llenarTabla();
        vista.btnMostrar.addActionListener(this);
        
    }
    
    
     public void llenarTabla() {

        modelo = (DefaultTableModel) vista.tblRutinas.getModel();

        modelo.setRowCount(0);

        int usuario_id = Sesion.getUsuario_id();

        ArrayList<Detalle_rutinaPOO> lista =
                conBD.leerTodosDetallesRutina(usuario_id);

        for (Detalle_rutinaPOO detalle : lista) {

            Object[] datos = new Object[9];

            datos[0] = detalle.getRutinaNombre();
            datos[1] = detalle.getEjercicioNombre();
            datos[2] = detalle.getGrupoMuscular();
            datos[3] = detalle.getDiaSemana();
            datos[4] = detalle.getSeries();
            datos[5] = detalle.getRepeticiones();
            datos[6] = detalle.getPeso();
            datos[7] = detalle.getTiempoDescanso();
            datos[8] = detalle.getObservaciones();
            modelo.addRow(datos);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
if(e.getSource() == vista.btnMostrar){
    llenarTabla();
}
    }
}
