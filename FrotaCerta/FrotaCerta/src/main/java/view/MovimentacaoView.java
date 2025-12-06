package view;

import javax.swing.*;
import controller.VeiculoController;
import controller.TipoDespesaController; // NOVO: Importa o TipoDespesaController
import java.awt.*;
import view.MenuPrincipalView; // Importa a View que será chamada no retorno

public class MovimentacaoView extends JFrame {

    private final VeiculoController veiculoController;
    // NOVO: Campo para armazenar o Controller de Despesa
    private final TipoDespesaController tipoDespesaController;

    // Construtor: AGORA RECEBE AMBOS OS CONTROLLERS
    public MovimentacaoView(VeiculoController veiculoController, TipoDespesaController tipoDespesaController) {
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController; // NOVO: Armazena o Controller

        setTitle("Registro de Movimentações (Gastos/Entradas)");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        // --- 1. PAINEL INFERIOR (Botão Voltar) ---
        JPanel painelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnVoltar = new JButton("Voltar ao Menu Principal");
        painelInferior.add(btnVoltar);

        // --- 2. AÇÃO DO BOTÃO VOLTAR (CORRIGIDA) ---
        btnVoltar.addActionListener(e -> {
            dispose();
            // CORRIGIDO:
            // 1. Usa 'veiculoController' (v minúsculo).
            // 2. Passa AMBOS os Controllers para o MenuPrincipalView.
            new MenuPrincipalView(this.veiculoController, this.tipoDespesaController).setVisible(true);
        });

        // --- 3. CONTEÚDO DA TELA ---
        JLabel titulo = new JLabel("Tela de Movimentações");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);

        add(titulo, BorderLayout.CENTER);
        add(painelInferior, BorderLayout.SOUTH);
    }
}