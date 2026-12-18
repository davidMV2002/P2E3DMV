package ns.dam.p2e3dmv;

import java.awt.GridLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

/** Panel que permite elegir y guardar preferencias. */
public class PanelPreferencias extends JPanel {

    // Controles del panel. La cantidad se puede cambiar si hay notificaciones.
    final JCheckBox notificaciones = new JCheckBox("Activar notificaciones");
    final JRadioButton temaClaro = new JRadioButton("Claro", true);
    final JRadioButton temaOscuro = new JRadioButton("Oscuro");
    final JSpinner cantidad = new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
    final JLabel resumen = new JLabel();
    final JButton botonGuardar = new JButton("Guardar");
    final JLabel estado = new JLabel("Sin cambios guardados");

    // Conservamos las últimas preferencias guardadas para detectar cambios.
    private Preferencias guardadas;

    public PanelPreferencias() {
        setLayout(new GridLayout(0, 1, 6, 6));

        // ButtonGroup hace que solo se pueda elegir un tema a la vez.
        ButtonGroup grupoTema = new ButtonGroup();
        grupoTema.add(temaClaro);
        grupoTema.add(temaOscuro);

        add(notificaciones);
        add(new JLabel("Tema:"));
        add(temaClaro);
        add(temaOscuro);
        add(new JLabel("Número de notificaciones (1 a 10):"));
        add(cantidad);
        add(resumen);
        add(botonGuardar);
        add(estado);

        // El estado inicial sirve como referencia para detectar modificaciones.
        guardadas = leerPreferencias();
        actualizarPanel();

        // Cada cambio actualiza el resumen y el botón Guardar.
        notificaciones.addActionListener(evento -> actualizarPanel());
        temaClaro.addActionListener(evento -> actualizarPanel());
        temaOscuro.addActionListener(evento -> actualizarPanel());
        cantidad.addChangeListener(evento -> actualizarPanel());
        botonGuardar.addActionListener(evento -> {
            // Guardamos las opciones actuales en memoria.
            guardadas = leerPreferencias();
            actualizarPanel();
        });
    }

    private Preferencias leerPreferencias() {
        // Agrupamos las opciones para poder compararlas con las guardadas.
        return new Preferencias(notificaciones.isSelected(),
                temaClaro.isSelected(), (Integer) cantidad.getValue());
    }

    private void actualizarPanel() {
        Preferencias actuales = leerPreferencias();
        String tema = actuales.claro() ? "Claro" : "Oscuro";
        String aviso = actuales.notificaciones()
                ? "Activadas (" + actuales.cantidad() + ")" : "Desactivadas";

        // El selector solo se utiliza cuando las notificaciones están activadas.
        cantidad.setEnabled(actuales.notificaciones());
        resumen.setText("Tema: " + tema + " | Notificaciones: " + aviso);

        // Guardar se habilita únicamente si hay cambios pendientes.
        boolean hayCambios = !actuales.equals(guardadas);
        botonGuardar.setEnabled(hayCambios);
        estado.setText(hayCambios ? "Cambios pendientes" : "Sin cambios pendientes");
    }

    /** Valores que forman un conjunto de preferencias. */
    private record Preferencias(boolean notificaciones, boolean claro, int cantidad) {
    }
}
