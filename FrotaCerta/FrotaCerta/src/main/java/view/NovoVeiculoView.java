package view;

import javax.swing.*;
import controller.VeiculoController;
import controller.TipoDespesaController; // 1. NOVO: Importa o TipoDespesaController
import model.Veiculo;
import java.awt.*;
import view.MenuPrincipalView;
import view.VeiculoView; // Importa a VeiculoView para navegação

public class NovoVeiculoView extends JFrame {

    private final VeiculoController veiculoController;
    private final TipoDespesaController tipoDespesaController; // 2. NOVO: Atributo para o 2º Controller

    // --- Componentes do Formulário ---
    private JTextField placaField;
    private JTextField marcaField;
    private JTextField modeloField;
    private JTextField anoField;
    private JCheckBox statusCheckBox;

    // 3. CONSTRUTOR CORRIGIDO: Agora recebe AMBOS os Controllers
    public NovoVeiculoView(VeiculoController veiculoController, TipoDespesaController tipoDespesaController) {
        this.veiculoController = veiculoController;
        this.tipoDespesaController = tipoDespesaController; // Inicializa o 2º Controller

        setTitle("Cadastro de Novo Veículo");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // --- 1. PAINEL PRINCIPAL (GRID) ---
        JPanel painelFormulario = new JPanel(new GridLayout(6, 2, 10, 10));
        painelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // --- 2. CAMPOS ---
        placaField = new JTextField(15);
        marcaField = new JTextField(15);
        modeloField = new JTextField(15);
        anoField = new JTextField(15);
        statusCheckBox = new JCheckBox("Veículo Ativo", true);

        painelFormulario.add(new JLabel("Placa:"));
        painelFormulario.add(placaField);

        painelFormulario.add(new JLabel("Marca:"));
        painelFormulario.add(marcaField);

        painelFormulario.add(new JLabel("Modelo:"));
        painelFormulario.add(modeloField);

        painelFormulario.add(new JLabel("Ano de Fabricação:"));
        painelFormulario.add(anoField);

        painelFormulario.add(new JLabel("Status:"));
        painelFormulario.add(statusCheckBox);

        // --- 3. PAINEL DE BOTÕES (Rodapé) ---
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 15));
        JButton btnSalvar = new JButton("Salvar Cadastro");
        JButton btnVoltar = new JButton("Voltar para Gestão de Veículos");

        painelBotoes.add(btnSalvar);
        painelBotoes.add(btnVoltar);

        // --- 4. ADICIONA COMPONENTES À JANELA ---
        add(painelFormulario, BorderLayout.CENTER);
        add(painelBotoes, BorderLayout.SOUTH);


        // --- LISTENERS ---

        // Ação Salvar
        btnSalvar.addActionListener(e -> {
            salvarNovoVeiculo();
        });

        // Ação Voltar
        btnVoltar.addActionListener(e -> {
            dispose();
            // Passa AMBOS os Controllers ao voltar para VeiculoView
            new VeiculoView(this.veiculoController, this.tipoDespesaController).setVisible(true);
        });
    }

    /**
     * Valida os campos e chama o Controller para salvar o novo veículo.
     */
    private void salvarNovoVeiculo() {
        try {
            String placa = placaField.getText().trim().toUpperCase();
            String marca = marcaField.getText().trim();
            String modelo = modeloField.getText().trim();
            // Valida e converte o ano antes de criar o Veiculo
            int ano = Integer.parseInt(anoField.getText().trim());
            boolean status = statusCheckBox.isSelected();

            // 1. Validação básica
            if (placa.isEmpty() || marca.isEmpty() || modelo.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Todos os campos de texto devem ser preenchidos.", "Erro de Validação", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 2. Cria o objeto Model
            Veiculo novoVeiculo = new Veiculo(placa, marca, modelo, ano, status);

            // 3. Chama o Controller
            // NOTA: O método cadastrarVeiculo() no seu controller deve retornar um boolean (true/false) para esta lógica funcionar.
            if (veiculoController.cadastrarVeiculo(novoVeiculo)) {
                JOptionPane.showMessageDialog(this, "Veículo cadastrado com sucesso!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);

                // Retorna à tela de gestão de veículos
                dispose();
                new VeiculoView(this.veiculoController, this.tipoDespesaController).setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Erro: A placa " + placa + " já está cadastrada.", "Erro de Cadastro", JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "O campo Ano de Fabricação deve ser um número válido (número inteiro).", "Erro de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ocorreu um erro inesperado ao salvar: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
        }
    }
}