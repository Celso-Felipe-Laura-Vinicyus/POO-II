package br.com.unesp.projetobanco.app;

import br.com.unesp.projetobanco.view.PrincipalView;

import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            new PrincipalView().setVisible(true);
        });
    }
}