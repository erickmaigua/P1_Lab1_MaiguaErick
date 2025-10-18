package logicarecursividad;

import interfaz.TorresDeHanoiPanel;
import javax.swing.*;

public class TorresDeHanoi {
    private TorresDeHanoiPanel panel;

    public TorresDeHanoi(TorresDeHanoiPanel panel) {
        this.panel = panel;
    }

    public void resolver(int n, int origen, int auxiliar, int destino, int delay) {
        if (n == 1) {
            mover(origen, destino, delay);
        } else {
            resolver(n - 1, origen, destino, auxiliar, delay);
            mover(origen, destino, delay);
            resolver(n - 1, auxiliar, origen, destino, delay);
        }
    }

    private void mover(int origen, int destino, int delay) {
        try {
            SwingUtilities.invokeAndWait(() -> panel.moverDisco(origen, destino));
            Thread.sleep(delay);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
