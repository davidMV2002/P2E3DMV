package ns.dam.p2e3dmv;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Punto de entrada para mostrar el panel de preferencias. */
public class P2E3DMV {

    public static void main(String[] args) {
        // Creamos la ventana en el hilo de eventos de Swing.
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Preferencias");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setContentPane(new PanelPreferencias());
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
