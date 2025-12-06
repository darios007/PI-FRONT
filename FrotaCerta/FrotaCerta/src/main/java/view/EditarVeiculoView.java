package view;

import javax.swing.*;
import controller.VeiculoController;
import controller.TipoDespesaController; // NOVO: Importa o TipoDespesaController
import java.awt.*;
import model.Veiculo;
import view.VeiculoView; // Importa a VeiculoView para navegação

public class EditarVeiculoView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController; // CORRIGIDO: 1. Adicionado o 2º Controller
    private final Veiculo veiculoOriginal; // Armazena o veículo que está sendo editado

    // --- ATRIBUTOS PARA ACESSAR OS CAMPOS ---
    private JTextField placaField;
    private JTextField marcaField;
    private JTextField modeloField;
    private JTextField anoField;
    private JCheckBox ativoCheckBox;
    private JButton btnSalvar;

    // Construtor CORRIGIDO: Agora recebe AMBOS os Controllers
    public EditarVeiculoView(VeiculoController veiculoController, TipoDespesaController tipoDespesaController, Veiculo veiculo) {
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController; // Inicializa o 2º Controller
        this.veiculoOriginal = veiculo;

        setTitle("Editar Dados do Veículo: " + veiculo.getPlaca());
        setSize(550, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout(10, 10));

        // --- 1. BOTÃO VOLTAR (Para a tela de Gestão/Pesquisa) ---
        JPanel painelTopo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnVoltar = new JButton("Voltar à Gestão de Veículos");
        painelTopo.add(btnVoltar);

        btnVoltar.addActionListener(e -> {
            dispose();
            // CORRIGIDO: 2. Passa AMBOS os Controllers ao voltar para VeiculoView
            new VeiculoView(this.veiculoController, this.tipoDespesaController).setVisible(true);
        });

        // --- 2. FORMULÁRIO CENTRAL ---
        JPanel painelCadastro = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // --- INSTANCIAÇÃO DOS COMPONENTES ---
        placaField = new JTextField(15);
        marcaField = new JTextField(15);
        modeloField = new JTextField(15);
        anoField = new JTextField(15);
        ativoCheckBox = new JCheckBox("Ativo");

        // --- PREENCHER OS CAMPOS COM OS DADOS ATUAIS (IMPORTANTE!) ---
        placaField.setText(veiculo.getPlaca());
        marcaField.setText(veiculo.getMarca());
        modeloField.setText(veiculo.getModelo());
        anoField.setText(String.valueOf(veiculo.getAnoFabricacao()));
        ativoCheckBox.setSelected(veiculo.isStatus());

        // --- BLOQUEAR A EDIÇÃO DA PLACA (REQUISITO SEU!) ---
        placaField.setEditable(false);
        placaField.setBackground(Color.LIGHT_GRAY);


        // --- POSICIONAMENTO DOS CAMPOS (GridBagLayout) ---
        // LINHA 0: Placa
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(new JLabel("Placa:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        painelCadastro.add(placaField, gbc);

        // LINHA 1: Marca
        gbc.gridx = 0; gbc.gridy = 1; gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(new JLabel("Marca:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        painelCadastro.add(marcaField, gbc);

        // LINHA 2: Modelo
        gbc.gridx = 0; gbc.gridy = 2; gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(new JLabel("Modelo:"), gbc);
        gbc.gridx = 1; gbc.gridy = 2;
        painelCadastro.add(modeloField, gbc);

        // LINHA 3: Ano de Fabricação
        gbc.gridx = 0; gbc.gridy = 3; gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(new JLabel("Ano de Fabricação:"), gbc);
        gbc.gridx = 1; gbc.gridy = 3;
        painelCadastro.add(anoField, gbc);

        // LINHA 4: Status
        gbc.gridx = 0; gbc.gridy = 4; gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(new JLabel("Status:"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        painelCadastro.add(ativoCheckBox, gbc);

        // --- 3. PAINEL DE AÇÕES (Salvar Edição) ---
        JPanel painelAcoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnSalvar = new JButton("Salvar Edição");

        painelAcoes.add(btnSalvar);

        // --- LISTENERS ---
        btnSalvar.addActionListener(e -> {
            salvarEdicao();
        });


        // --- ADICIONA OS PAINÉIS À JANELA PRINCIPAL ---
        add(painelTopo, BorderLayout.NORTH);
        add(painelCadastro, BorderLayout.CENTER);
        add(painelAcoes, BorderLayout.SOUTH);

        pack();
    }

    // --- LÓGICA DE SALVAR A EDIÇÃO ---
    private void salvarEdicao() {
        try {
            // Captura os novos dados (Placa é mantida, os outros podem ter mudado)
            String novaMarca = marcaField.getText();
            String novoModelo = modeloField.getText();
            int novoAno = Integer.parseInt(anoField.getText());
            boolean novoStatus = ativoCheckBox.isSelected();

            // Validação simples
            if (novaMarca.trim().isEmpty() || novoModelo.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, preencha Marca e Modelo.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Atualiza o objeto original (referência)
            veiculoOriginal.setMarca(novaMarca);
            veiculoOriginal.setModelo(novoModelo);
            veiculoOriginal.setAnoFabricacao(novoAno);
            veiculoOriginal.setStatus(novoStatus);

            // Chama o Controller para finalizar a edição (o método veiculoController.atualizarVeiculo já estava com a capitalização correta!)
            veiculoController.atualizarVeiculo(veiculoOriginal);

            JOptionPane.showMessageDialog(this, "Dados do veículo " + veiculoOriginal.getPlaca() + " atualizados com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

            // Fecha a tela de edição e volta para a tela de gestão
            dispose();
            // CORRIGIDO: 3. Passa AMBOS os Controllers para VeiculoView após salvar
            new VeiculoView(this.veiculoController, this.tipoDespesaController).setVisible(true);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "O campo 'Ano de Fabricação' deve ser um número válido.", "Erro de Dados", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro ao salvar a edição: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}