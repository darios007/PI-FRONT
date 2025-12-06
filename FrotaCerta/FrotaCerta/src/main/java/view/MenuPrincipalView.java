package view;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.WindowConstants;
import controller.VeiculoController;
import controller.TipoDespesaController;
import javax.swing.JPanel; // Necessário para criar o painel de botões
import java.awt.GridLayout;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;

public class MenuPrincipalView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;

    public MenuPrincipalView(VeiculoController veiculoController, TipoDespesaController tipoDespesaController) {
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;

        setTitle("Menu Principal - FrotaCerta");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        // Usa BorderLayout como layout principal do Frame
        this.setLayout(new BorderLayout(10, 10));

        // Cria um painel central com GridLayout para organizar os botões
        // 3 linhas, 2 colunas, com 15px de espaçamento
        JPanel painelBotoes = new JPanel(new GridLayout(3, 2, 15, 15));

        // --- DEFINIÇÃO DOS BOTÕES ---
        JButton btnCadastroVeiculos = new JButton("Gestão de Veículos");
        JButton btnTiposDespesa = new JButton("Tipos de Despesa");
        JButton btnMovimentacoes = new JButton("Movimentações");
        JButton btnRelatorios = new JButton("Relatórios");
        JButton btnSair = new JButton("Sair");

        // --- CORREÇÃO: ADICIONANDO BOTÕES AO PAINEL (painelBotoes) ---
        painelBotoes.add(btnCadastroVeiculos);
        painelBotoes.add(btnTiposDespesa);
        painelBotoes.add(btnMovimentacoes);
        painelBotoes.add(btnRelatorios);
        painelBotoes.add(btnSair);

        // Adiciona o painel de botões ao Frame, com um padding lateral (EAST e WEST)
        this.add(painelBotoes, BorderLayout.CENTER);

        // --- AÇÕES DOS BOTÕES (LISTENERS) ---

        btnCadastroVeiculos.addActionListener(e -> {
            new VeiculoView(this.veiculoController, this.tipoDespesaController).setVisible(true);
            dispose();
        });

        btnTiposDespesa.addActionListener(e -> {
            // CORRIGIDO: Passando AMBOS os Controllers
            new TipoDespesaView(this.veiculoController, this.tipoDespesaController).setVisible(true);
            dispose();
        });

        // Os demais Listeners seguem a mesma lógica...
        btnMovimentacoes.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Aguardando implementação da MovimentacaoView.");
        });

        btnRelatorios.addActionListener(e -> {
            JOptionPane.showMessageDialog(this, "Aguardando implementação da RelatoriosView.");
        });

        btnSair.addActionListener(e -> {
            System.exit(0);
        });
    }
}