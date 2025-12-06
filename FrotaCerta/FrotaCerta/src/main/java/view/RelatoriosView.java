package view;

import javax.swing.*; // Importa todas as classes Swing, usadas para componentes gráficos (JFrame, JButton, JLabel, etc.).

import controller.TipoDespesaController;
import controller.VeiculoController; // Importa o Controller, necessário para acessar a lógica de negócio e o fluxo de navegação.
import java.awt.*; // Importa classes de layout (BorderLayout, FlowLayout).


// A classe herda de JFrame, o que a estabelece como uma janela da interface gráfica (View).
public class RelatoriosView extends JFrame {

    // Campo privado para armazenar a instância do Controller recebida no construtor.
    private final TipoDespesaController tipoDespesaController;
    private final VeiculoController veiculoController;

    // Construtor: Deve receber o Controller para manter a referência à lógica de negócio e permitir o retorno.
    public RelatoriosView(TipoDespesaView tipoDespesaView, VeiculoController veiculoController) {
        this.tipoDespesaController = new TipoDespesaController();
        this.veiculoController = veiculoController; // Armazena a referência do Controller.

        setTitle("Relatórios Gerenciais"); // Define o título exibido na barra da janela.
        setSize(700, 500); // Define as dimensões da janela.
        setLocationRelativeTo(null); // Centraliza a janela na tela do monitor.
        // Define que, ao clicar no 'X', apenas esta janela será fechada (DISPOSE_ON_CLOSE).
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // --- 1. CONFIGURA O LAYOUT PRINCIPAL ---
        // Utiliza o BorderLayout, que organiza os componentes nas regiões Norte, Sul, Leste, Oeste e Centro.
        setLayout(new BorderLayout());

        // --- 2. PAINEL INFERIOR (Botão Voltar) ---
        // Cria um painel para hospedar o botão. FlowLayout.LEFT posiciona o botão à esquerda.
        JPanel painelInferior = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnVoltar = new JButton("Voltar ao Menu Principal");
        painelInferior.add(btnVoltar); // Adiciona o botão ao painel.

        // --- 3. AÇÃO DO BOTÃO VOLTAR (Listener) ---
        // Define o que acontece ao clicar no botão "Voltar".
        btnVoltar.addActionListener(e -> {
            dispose(); // Fecha e libera os recursos da janela RelatoriosView atual.
            // Reabre o Menu Principal. O Controller é passado de volta para restaurar o estado da aplicação.
            new MenuPrincipalView(this.veiculoController, this.tipoDespesaController).setVisible(true);
        });

        // --- 4. CONTEÚDO DA TELA ---
        // Cria um rótulo simples que será exibido no centro da tela.
        JLabel titulo = new JLabel("Tela de Relatórios");
        titulo.setHorizontalAlignment(SwingConstants.CENTER); // Centraliza o texto do rótulo.

        // Adiciona os componentes à janela, usando as posições do BorderLayout.
        add(titulo, BorderLayout.CENTER); // Coloca o rótulo principal no centro.
        add(painelInferior, BorderLayout.SOUTH); // Coloca o painel com o botão Voltar na parte inferior.
    }
}