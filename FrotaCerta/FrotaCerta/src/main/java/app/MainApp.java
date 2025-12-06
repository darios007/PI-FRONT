package app;

import controller.VeiculoController;
import controller.TipoDespesaController; // NOVO: Importa o Controller de Despesa
import view.MenuPrincipalView;
import javax.swing.SwingUtilities;

public class MainApp {

    public static void main(String[] args) {

        // 1. Cria a instância do VeiculoController.
        VeiculoController veiculoController = new VeiculoController();

        // 2. Cria a instância do TipoDespesaController (necessário para o MenuPrincipalView).
        TipoDespesaController tipoDespesaController = new TipoDespesaController();

        SwingUtilities.invokeLater(() -> {

            // CORRIGIDO: Passando AMBOS os Controllers para o construtor
            // que o MenuPrincipalView agora espera.
            MenuPrincipalView menu = new MenuPrincipalView(veiculoController, tipoDespesaController);

            menu.setVisible(true);
        });
    }
}