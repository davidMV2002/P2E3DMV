package ns.dam.p2e3dmv;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanelPreferenciasTest {

    @Test
    void preferenciasIniciales() {
        Edt.run(() -> {
            PanelPreferencias panel = new PanelPreferencias();

            // Arrange: el panel acaba de crearse.
            // Assert: tema claro, notificaciones desactivadas y sin cambios.
            assertAll(
                    () -> assertTrue(panel.temaClaro.isSelected()),
                    () -> assertFalse(panel.temaOscuro.isSelected()),
                    () -> assertFalse(panel.notificaciones.isSelected()),
                    () -> assertEquals(1, panel.cantidad.getValue()),
                    () -> assertFalse(panel.cantidad.isEnabled()),
                    () -> assertFalse(panel.botonGuardar.isEnabled()),
                    () -> assertEquals("Tema: Claro | Notificaciones: Desactivadas",
                            panel.resumen.getText())
            );
        });
    }

    @Test
    void soloSePuedeElegirUnTema() {
        Edt.run(() -> {
            PanelPreferencias panel = new PanelPreferencias();

            // Act: elegimos el tema oscuro.
            panel.temaOscuro.doClick(0);

            // Assert: el tema claro se desmarca y hay cambios pendientes.
            assertAll(
                    () -> assertTrue(panel.temaOscuro.isSelected()),
                    () -> assertFalse(panel.temaClaro.isSelected()),
                    () -> assertTrue(panel.botonGuardar.isEnabled()),
                    () -> assertEquals("Tema: Oscuro | Notificaciones: Desactivadas",
                            panel.resumen.getText())
            );

            // Al volver al tema guardado ya no hay cambios pendientes.
            panel.temaClaro.doClick(0);
            assertFalse(panel.botonGuardar.isEnabled());
        });
    }

    @Test
    void cambiaCantidadYGuardaLasPreferencias() {
        Edt.run(() -> {
            PanelPreferencias panel = new PanelPreferencias();

            // Act: activamos las notificaciones y cambiamos la cantidad.
            panel.notificaciones.doClick(0);
            assertTrue(panel.cantidad.isEnabled());
            panel.cantidad.setValue(4);
            panel.temaOscuro.doClick(0);

            // Assert: el resumen refleja las opciones elegidas.
            assertEquals("Tema: Oscuro | Notificaciones: Activadas (4)",
                    panel.resumen.getText());
            assertTrue(panel.botonGuardar.isEnabled());

            // Al guardar, los cambios pasan a ser la nueva referencia.
            panel.botonGuardar.doClick(0);
            assertFalse(panel.botonGuardar.isEnabled());

            panel.cantidad.setValue(5);
            assertTrue(panel.botonGuardar.isEnabled());
            panel.cantidad.setValue(4);
            assertFalse(panel.botonGuardar.isEnabled());
        });
    }

    @Test
    void desactivarNotificacionesDeshabilitaLaCantidad() {
        Edt.run(() -> {
            PanelPreferencias panel = new PanelPreferencias();
            panel.notificaciones.doClick(0);
            panel.notificaciones.doClick(0);

            // Assert: se recupera el estado inicial sin cambios pendientes.
            assertAll(
                    () -> assertFalse(panel.cantidad.isEnabled()),
                    () -> assertFalse(panel.botonGuardar.isEnabled()),
                    () -> assertEquals("Tema: Claro | Notificaciones: Desactivadas",
                            panel.resumen.getText())
            );
        });
    }
}
