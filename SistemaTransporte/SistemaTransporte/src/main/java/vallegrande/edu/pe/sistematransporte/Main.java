package vallegrande.edu.pe.sistematransporte;

import vallegrande.edu.pe.sistematransporte.view.Vista;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            } catch (Exception ignored) {}
            new Vista();
        });
    }
}
