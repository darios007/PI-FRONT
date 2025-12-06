package view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import controller.VeiculoController;
import controller.TipoDespesaController;
import java.awt.*;
import model.Veiculo;
import view.MenuPrincipalView;
import view.NovoVeiculoView; // Importa NovoVeiculoView
import view.EditarVeiculoView; // Importa EditarVeiculoView

import java.util.List;

public class VeiculoView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController;

    // --- ATRIBUTOS PARA PESQUISA E BOTÕES ---
    private JTextField placaField;
    private JButton btnPesquisar;
    private JButton btnEditar;
    private JButton btnExcluir;

    // --- ATRIBUTOS DA TABELA ---
    private JTable tabelaVeiculos;
    private DefaultTableModel tableModel;
    private Veiculo veiculoEncontrado;

    // CONSTRUTOR CORRIGIDO: Agora recebe AMBOS os Controllers
    public VeiculoView(VeiculoController veiculoController, TipoDespesaController tipoDespesaController) {
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController;

        setTitle("Gestão de Veículos");
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        // --- 1. PAINEL SUPERIOR (Pesquisa + Edição/Exclusão) ---
        JPanel painelTopo = new JPanel(new BorderLayout());

        JPanel painelPesquisa = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        placaField = new JTextField(10);
        btnPesquisar = new JButton("Pesquisar Placa");

        painelPesquisa.add(new JLabel("Placa para Pesquisa:"));
        painelPesquisa.add(placaField);
        painelPesquisa.add(btnPesquisar);

        JPanel painelEdicao = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 15));
        btnEditar = new JButton("Editar Dados do Veículo");
        btnEditar.setEnabled(false);
        btnExcluir = new JButton("Excluir Veículo");
        btnExcluir.setEnabled(false);
        painelEdicao.add(btnEditar);
        painelEdicao.add(btnExcluir);

        painelTopo.add(painelPesquisa, BorderLayout.WEST);
        painelTopo.add(painelEdicao, BorderLayout.EAST);


        // --- 2. PAINEL CENTRAL (LISTA DE VEÍCULOS - JTable) ---
        String[] colunas = {"Placa", "Marca", "Modelo", "Ano", "Status"};
        tableModel = new DefaultTableModel(colunas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tabelaVeiculos = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tabelaVeiculos);

        // --- 3. PAINEL INFERIOR (Navegação) ---
        JPanel painelRodape = new JPanel(new BorderLayout());

        JPanel painelVoltar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnVoltar = new JButton("Voltar ao Menu Principal");
        painelVoltar.add(btnVoltar);

        JPanel painelNovoCadastro = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnNovoCadastro = new JButton("Cadastrar Novo Veículo");
        painelNovoCadastro.add(btnNovoCadastro);

        painelRodape.add(painelVoltar, BorderLayout.WEST);
        painelRodape.add(painelNovoCadastro, BorderLayout.EAST);
        add(painelRodape, BorderLayout.SOUTH);

        // --- CHAMADA INICIAL: Carregar todos os dados na tabela ---
        carregarTabela();


        // --- AÇÕES (Listeners) ---
        // Ação Voltar (CORRIGIDA)
        btnVoltar.addActionListener(e -> {
            dispose();
            // Passa AMBOS os Controllers ao voltar
            new MenuPrincipalView(this.veiculoController, this.tipoDespesaController).setVisible(true);
        });

        btnNovoCadastro.addActionListener(e -> {
            dispose();
            // Passa AMBOS os Controllers para NovoVeiculoView
            new NovoVeiculoView(this.veiculoController, this.tipoDespesaController).setVisible(true);
        });

        btnPesquisar.addActionListener(e -> {
            pesquisarVeiculo();
        });

        btnEditar.addActionListener(e -> {
            iniciarEdicaoPelaLista();
        });

        btnExcluir.addActionListener(e -> {
            excluirVeiculoPelaLista();
        });

        // NOVO: Adiciona um Listener para clicar na linha da tabela
        tabelaVeiculos.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tabelaVeiculos.getSelectedRow() != -1) {
                ativarBotoesEdicaoExclusao();
            }
        });

        // --- ADICIONA OS PAINÉIS À JANELA PRINCIPAL ---
        add(painelTopo, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(painelRodape, BorderLayout.SOUTH);
    }

    // --- LÓGICA DE CARREGAR A LISTA COMPLETA ---
    private void carregarTabela() {
        tableModel.setRowCount(0);
        List<Veiculo> todosVeiculos = veiculoController.listarTodos();
        for (Veiculo veiculo : todosVeiculos) {
            String status = veiculo.isStatus() ? "ATIVO" : "INATIVO";
            tableModel.addRow(new Object[]{
                    veiculo.getPlaca(),
                    veiculo.getMarca(),
                    veiculo.getModelo(),
                    veiculo.getAnoFabricacao(),
                    status
            });
        }
    }

    // --- LÓGICA DE PESQUISA POR PLACA ---
    private void pesquisarVeiculo() {
        String placa = placaField.getText().trim().toUpperCase();
        if (placa.isEmpty()) {
            JOptionPane.showMessageDialog(this, "A lista completa está abaixo. Para pesquisar, informe a placa.", "Aviso", JOptionPane.WARNING_MESSAGE);
            carregarTabela();
            return;
        }
        veiculoEncontrado = veiculoController.buscarVeiculo(placa);
        if (veiculoEncontrado != null) {
            tableModel.setRowCount(0);
            String status = veiculoEncontrado.isStatus() ? "ATIVO" : "INATIVO";
            tableModel.addRow(new Object[]{
                    veiculoEncontrado.getPlaca(),
                    veiculoEncontrado.getMarca(),
                    veiculoEncontrado.getModelo(),
                    veiculoEncontrado.getAnoFabricacao(),
                    status
            });
            tabelaVeiculos.setRowSelectionInterval(0, 0);
        } else {
            JOptionPane.showMessageDialog(this, "Veículo com placa " + placa + " não encontrado. Exibindo lista completa.", "Não Encontrado", JOptionPane.WARNING_MESSAGE);
            veiculoEncontrado = null;
            carregarTabela();
            limparSelecaoEBotões();
        }
    }

    // --- LÓGICA PARA ATIVAR BOTÕES ---
    private void ativarBotoesEdicaoExclusao() {
        btnEditar.setEnabled(true);
        btnExcluir.setEnabled(true);
    }

    // --- LÓGICA DE EDIÇÃO (Chamada pela Lista) ---
    private void iniciarEdicaoPelaLista() {
        int linhaSelecionada = tabelaVeiculos.getSelectedRow();
        if (linhaSelecionada != -1) {
            String placa = (String) tableModel.getValueAt(linhaSelecionada, 0);
            Veiculo veiculoParaEditar = veiculoController.buscarVeiculo(placa);

            if (veiculoParaEditar != null) {
                dispose();
                // CORRIGIDO: Passa AMBOS os Controllers e o objeto Veiculo
                new EditarVeiculoView(this.veiculoController, this.tipoDespesaController, veiculoParaEditar).setVisible(true);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um veículo na lista para editar.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
    }

    // --- LÓGICA DE EXCLUSÃO (Chamada pela Lista) ---
    private void excluirVeiculoPelaLista() {
        int linhaSelecionada = tabelaVeiculos.getSelectedRow();
        if (linhaSelecionada != -1) {
            String placa = (String) tableModel.getValueAt(linhaSelecionada, 0);

            int confirmacao = JOptionPane.showConfirmDialog(
                    this,
                    "Tem certeza que deseja EXCLUIR o veículo de placa " + placa + "?",
                    "Confirmar Exclusão",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
            );

            if (confirmacao == JOptionPane.YES_OPTION) {
                boolean sucesso = veiculoController.excluirVeiculo(placa);

                if (sucesso) {
                    JOptionPane.showMessageDialog(this, "Veículo excluído com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
                    carregarTabela();
                } else {
                    JOptionPane.showMessageDialog(this, "Erro ao excluir o veículo.", "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Selecione um veículo na lista para excluir.", "Aviso", JOptionPane.WARNING_MESSAGE);
        }
        limparSelecaoEBotões();
    }

    // --- Método Auxiliar para limpar seleção e botões ---
    private void limparSelecaoEBotões() {
        tabelaVeiculos.clearSelection();
        btnEditar.setEnabled(false);
        btnExcluir.setEnabled(false);
    }
}