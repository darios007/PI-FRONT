package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controller.VeiculoController;
import controller.TipoDespesaController;
import model.TipoDespesa;
import java.awt.*;
import java.util.List;
// NOTA: 'MenuPrincipalView' não precisa de importação explícita se estiver no mesmo pacote 'view'

public class TipoDespesaView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;
    // ... (Atributos JTable, Ações, etc.) ...
    private JTable tabelaTipos;
    private DefaultTableModel tableModel;
    private JTextField descricaoField;
    private JButton btnCadastrar;
    private JButton btnEditar;
    private JButton btnExcluir;

    public TipoDespesaView(VeiculoController veiculoController, TipoDespesaController tipoDespesaController) {
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;

        setTitle("Gestão de Tipos de Despesa");
        setSize(700, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        // --- 1. PAINEL SUPERIOR (Cadastro e Ações) ---
        JPanel painelTopo = new JPanel(new BorderLayout());

        JPanel painelCampos = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        descricaoField = new JTextField(20);
        painelCampos.add(new JLabel("Descrição do Tipo:"));
        painelCampos.add(descricaoField);

        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        btnCadastrar = new JButton("Cadastrar Novo Tipo");
        btnEditar = new JButton("Editar Selecionado");
        btnExcluir = new JButton("Excluir Selecionado");

        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);

        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnEditar);
        painelBotoes.add(btnExcluir);

        painelTopo.add(painelCampos, BorderLayout.WEST);
        painelTopo.add(painelBotoes, BorderLayout.EAST);

        // --- 2. PAINEL CENTRAL (JTable de Listagem) ---

        String[] colunas = {"ID", "Descrição"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaTipos = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(tabelaTipos);

        // --- 3. PAINEL INFERIOR (Navegação) ---
        JPanel painelRodape = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnVoltar = new JButton("Voltar ao Menu Principal");
        painelRodape.add(btnVoltar);

        // --- CHAMADA INICIAL ---
        carregarTabela();

        // --- LISTENERS ---

        // Ação Voltar (CORRIGIDA)
        btnVoltar.addActionListener(e -> {
            dispose();
            // Passa AMBOS os Controllers para o MenuPrincipalView
            new MenuPrincipalView(this.veiculoController, this.tipoDespesaController).setVisible(true);
        });

        // Ação Cadastrar (Integração com o Controller)
        btnCadastrar.addActionListener(e -> {
            cadastrarTipo();
        });

        // Ação de seleção da tabela (Ativa/Desativa botões)
        tabelaTipos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelaTipos.getSelectedRow() != -1) {
                btnEditar.setEnabled(true);
                btnExcluir.setEnabled(true);
            } else {
                btnEditar.setEnabled(false);
                btnExcluir.setEnabled(false);
            }
        });

        btnEditar.addActionListener(e -> editarTipo());
        btnExcluir.addActionListener(e -> excluirTipo());


        // --- ADICIONA OS PAINÉIS À JANELA PRINCIPAL ---
        add(painelTopo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(painelRodape, BorderLayout.SOUTH);
    }

    // =================================================================
    // MÉTODOS DE LÓGICA E INTEGRAÇÃO (RESTANTE INALTERADO)
    // =================================================================

    private void carregarTabela() {
        tableModel.setRowCount(0);
        List<TipoDespesa> todosTipos = tipoDespesaController.listarTodos();
        for (TipoDespesa tipo : todosTipos) {
            tableModel.addRow(new Object[]{
                    tipo.getIdTipoDespesa(),
                    tipo.getDescricao()
            });
        }
    }

    private void cadastrarTipo() {
        String descricao = descricaoField.getText();
        if (descricao.trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "A descrição não pode ser vazia.", "Erro", JOptionPane.ERROR_MESSAGE);
            return;
        }
        tipoDespesaController.cadastrarTipoDespesa(descricao.trim());
        JOptionPane.showMessageDialog(this, "Tipo de Despesa cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
        descricaoField.setText("");
        carregarTabela();
    }

    private void editarTipo() {
        int linhaSelecionada = tabelaTipos.getSelectedRow();
        if (linhaSelecionada != -1) {
            int id = (int) tableModel.getValueAt(linhaSelecionada, 0);
            TipoDespesa tipo = tipoDespesaController.buscarPorId(id);
            if (tipo != null) {
                String novaDescricao = JOptionPane.showInputDialog(this, "Editar descrição:", tipo.getDescricao());
                if (novaDescricao != null && !novaDescricao.trim().isEmpty()) {
                    tipo.setDescricao(novaDescricao.trim());
                    tipoDespesaController.atualizarTipoDespesa(tipo);
                    JOptionPane.showMessageDialog(this, "Tipo de Despesa atualizado!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                }
            }
        }
    }

    private void excluirTipo() {
        int linhaSelecionada = tabelaTipos.getSelectedRow();
        if (linhaSelecionada != -1) {
            int id = (int) tableModel.getValueAt(linhaSelecionada, 0);
            String descricao = (String) tableModel.getValueAt(linhaSelecionada, 1);
            int confirmacao = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente excluir o tipo: " + descricao + "?",
                    "Confirmar Exclusão",
                    JOptionPane.YES_NO_OPTION
            );
            if (confirmacao == JOptionPane.YES_OPTION) {
                if (tipoDespesaController.excluirTipoDespesa(id)) {
                    JOptionPane.showMessageDialog(this, "Tipo de despesa excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao excluir o tipo de despesa.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        }
    }
}