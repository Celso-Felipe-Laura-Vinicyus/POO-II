package br.com.unesp.projetobanco.app;

import br.com.unesp.projetobanco.persistencia.BancoPersistencia;
import br.com.unesp.projetobanco.view.PrincipalView;

import java.io.IOException;
import javax.swing.JOptionPane;
import com.formdev.flatlaf.FlatLightLaf;
import javax.swing.SwingUtilities;

public class App {
    public static void main(String[] args) {
        FlatLightLaf.setup();

        // Tenta carregar informações de funcionarios, clientes e contas, antes que ocorra o aparecimento da interface gráfica do sistema.
        try {
            new BancoPersistencia().carregarTudo();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro ao carregar dados: " + e.getMessage(),
                    "Erro de Persistência",
                    JOptionPane.ERROR_MESSAGE);
        }

        SwingUtilities.invokeLater(() -> {
            new PrincipalView().setVisible(true);
        });
    }
}