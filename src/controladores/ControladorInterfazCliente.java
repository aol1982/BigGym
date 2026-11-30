
package controladores;

import Vistas.MenbresiasPanelClientes1;
import Vistas.PrincipalCliente;
import Vistas.RutinasPanel;
import Vistas.RutinasPanelClientes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author PC_User
 */
public class ControladorInterfazCliente implements ActionListener {

    private PrincipalCliente vistaC;
    private RutinasPanelClientes vistaR;
    private MenbresiasPanelClientes1 vistaM;

    public ControladorInterfazCliente(PrincipalCliente vistaC, RutinasPanelClientes vistaR, MenbresiasPanelClientes1 vistaM) {
        this.vistaC = vistaC;
        this.vistaR = vistaR;
        this.vistaM = vistaM;

        vistaC.btnRutinas.addActionListener(this);
        vistaC.btnMembresias.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vistaC.btnRutinas) {
            vistaC.panelContenedor.removeAll();

            vistaR.setBounds(0, 0, vistaC.panelContenedor.getWidth(), vistaC.panelContenedor.getHeight());

            vistaC.panelContenedor.add(vistaR);

            vistaR.setVisible(true);

            vistaC.panelContenedor.revalidate();
            vistaC.panelContenedor.repaint();
        }
        if (e.getSource() == vistaC.btnMembresias) {
            vistaC.panelContenedor.removeAll();

            vistaM.setBounds(0, 0, vistaC.panelContenedor.getWidth(), vistaC.panelContenedor.getHeight());

            vistaC.panelContenedor.add(vistaM);

            vistaM.setVisible(true);

            vistaC.panelContenedor.revalidate();
            vistaC.panelContenedor.repaint();
        }
    }

}
