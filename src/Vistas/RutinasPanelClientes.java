package Vistas;

public class RutinasPanelClientes extends javax.swing.JPanel {

    public RutinasPanelClientes() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlBarra = new javax.swing.JPanel();
        btnMostrar = new javax.swing.JButton();
        scrollTabla = new javax.swing.JScrollPane();
        tblRutinas = new javax.swing.JTable();

        setBackground(new java.awt.Color(12, 12, 14));
        setPreferredSize(new java.awt.Dimension(1290, 800));
        setLayout(null);

        pnlBarra.setOpaque(false);
        pnlBarra.setLayout(null);

        btnMostrar.setBackground(new java.awt.Color(228, 179, 84));
        btnMostrar.setOpaque(true);
        btnMostrar.setContentAreaFilled(true);
        btnMostrar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnMostrar.setForeground(new java.awt.Color(19, 19, 23));
        btnMostrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imgs/icons/icon-check-dark-24.png"))); // NOI18N
        btnMostrar.setText("Mostrar");
        btnMostrar.setBorderPainted(false);
        btnMostrar.setFocusPainted(false);
        btnMostrar.setIconTextGap(8);
        btnMostrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarActionPerformed(evt);
            }
        });
        pnlBarra.add(btnMostrar);
        btnMostrar.setBounds(660, 0, 210, 40);

        add(pnlBarra);
        pnlBarra.setBounds(30, 20, 1230, 38);

        scrollTabla.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(42, 42, 49), 1, true));

        tblRutinas.setBackground(new java.awt.Color(19, 19, 23));
        tblRutinas.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        tblRutinas.setForeground(new java.awt.Color(230, 230, 230));
        tblRutinas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Rutina", "Ejericio", "Grupo Muscular", "Dias", "Series", "Repeticiones", "Peso", "Tiempo Descanso", "Observaciones"
            }
        ));
        tblRutinas.setGridColor(new java.awt.Color(42, 42, 49));
        tblRutinas.setRowHeight(34);
        tblRutinas.setSelectionBackground(new java.awt.Color(42, 34, 15));
        tblRutinas.setSelectionForeground(new java.awt.Color(255, 255, 255));
        tblRutinas.setShowGrid(false);
        scrollTabla.setViewportView(tblRutinas);

        add(scrollTabla);
        scrollTabla.setBounds(30, 90, 920, 420);
    }// </editor-fold>//GEN-END:initComponents

    private void btnMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnMostrarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JButton btnMostrar;
    private javax.swing.JPanel pnlBarra;
    private javax.swing.JScrollPane scrollTabla;
    public javax.swing.JTable tblRutinas;
    // End of variables declaration//GEN-END:variables
}
