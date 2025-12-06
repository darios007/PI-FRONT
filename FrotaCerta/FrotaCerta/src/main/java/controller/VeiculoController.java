package controller;

import model.Veiculo;
import DataAccessObject.ArquivoDAO;
import java.util.ArrayList;
import java.util.List;

public class VeiculoController {

    private List<Veiculo> veiculos = new ArrayList<>();

    // NOVO: Constante com o nome do arquivo de persistência
    private static final String NOME_ARQUIVO_VEICULOS = "veiculos_dados.ser";

    public VeiculoController() {
        // --- 1. CARREGAR DADOS NA INICIALIZAÇÃO ---

        // CORRIGIDO: Agora passamos o NOME_ARQUIVO_VEICULOS como argumento
        @SuppressWarnings("unchecked")
        List<Veiculo> dadosCarregados = (List<Veiculo>) ArquivoDAO.lerDados(NOME_ARQUIVO_VEICULOS);

        if (dadosCarregados != null) {
            this.veiculos = dadosCarregados;
        } else {
            // Se o arquivo não existir ou falhar, inicializa com a lista padrão de testes
            System.out.println("Nenhum dado encontrado. Inicializando com dados de teste.");
            veiculos.add(new Veiculo("ABC1234", "Ford", "Ka", 2020, true));
            veiculos.add(new Veiculo("DEF5678", "Fiat", "Uno", 2010, true));
        }
    }

    // Método Auxiliar para SALVAR dados após qualquer alteração
    private void salvarDados() {
        // CORRIGIDO: Agora passamos a lista e o NOME_ARQUIVO_VEICULOS
        DataAccessObject.ArquivoDAO.salvarDados(this.veiculos, NOME_ARQUIVO_VEICULOS);
    }

    // --- MÉTODOS CRUD (Restante do código está OK) ---

    public boolean cadastrarVeiculo(Veiculo veiculo) {
        veiculos.add(veiculo);
        salvarDados();
        return false;
    }

    public void atualizarVeiculo(Veiculo veiculoAtualizado) {
        salvarDados();
    }

    // ... (Métodos buscarVeiculo, excluirVeiculo, listarTodos seguem inalterados) ...
    public Veiculo buscarVeiculo(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    public boolean excluirVeiculo(String placa) {
        Veiculo veiculoParaRemover = null;

        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                veiculoParaRemover = v;
                break;
            }
        }

        if (veiculoParaRemover != null) {
            veiculos.remove(veiculoParaRemover);
            salvarDados();
            System.out.println("Veículo removido: " + placa);
            return true;
        }

        return false;
    }

    public List<Veiculo> listarTodos() {
        return this.veiculos;
    }
}