package Vistas;

import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import javax.swing.JComboBox;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.ListCellRenderer;
import javax.swing.text.JTextComponent;

public final class EstiloCombos {

    private static final Color FONDO = new Color(19, 19, 23);
    private static final Color FONDO_SELECCIONADO = new Color(42, 42, 49);
    private static final Color TEXTO = new Color(230, 230, 230);
    private static final Color ACENTO = new Color(228, 179, 84);

    private static final ListCellRenderer<Object> RENDERER =
            new DefaultListCellRenderer() {
                @Override
                public Component getListCellRendererComponent(
                        JList<?> lista,
                        Object valor,
                        int indice,
                        boolean seleccionado,
                        boolean tieneFoco) {
                    super.getListCellRendererComponent(
                            lista, valor, indice, seleccionado, tieneFoco);
                    setOpaque(true);
                    setBackground(seleccionado
                            ? FONDO_SELECCIONADO : FONDO);
                    setForeground(TEXTO);
                    return this;
                }
            };

    private EstiloCombos() {
    }

    public static void aplicar(Container contenedor) {
        for (Component componente : contenedor.getComponents()) {
            if (componente instanceof JComboBox<?> combo) {
                combo.setBackground(FONDO);
                combo.setForeground(TEXTO);
                combo.setRenderer(RENDERER);
            }
            if (componente instanceof JTextComponent campo) {
                campo.setOpaque(true);
                campo.setBackground(FONDO_SELECCIONADO);
                campo.setForeground(TEXTO);
                campo.setDisabledTextColor(TEXTO);
                campo.setCaretColor(ACENTO);
                campo.setSelectionColor(ACENTO);
                campo.setSelectedTextColor(FONDO);
            }
            if (componente instanceof Container anidado) {
                aplicar(anidado);
            }
        }
    }
}
