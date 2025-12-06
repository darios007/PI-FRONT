package controller;

import model.TipoDespesa;
import DataAccessObject.ArquivoDAO;
import java.util.ArrayList;
import java.util.List;

public class TipoDespesaController {

    private List<TipoDespesa> tiposDespesa = new ArrayList<>();
    private static final String NOME_ARQUIVO_TIPOS = "tipos_despesa_dados.ser";

    public TipoDespesaController() {
        @SuppressWarnings("unchecked")
        List<TipoDespesa> dadosCarregados = (List<TipoDespesa>) ArquivoDAO.lerDados(NOME_ARQUIVO_TIPOS);

        if (dadosCarregados != null) {
            this.tiposDespesa = dadosCarregados;
        } else {
            // Se o Model não estiver pronto, esta seção pode causar erros.
            // Se der erro, comente as 3 linhas abaixo (como fizemos antes).
            System.out.println("Nenhum tipo de despesa encontrado. Inicializando com dados de teste.");
            tiposDespesa.add(new TipoDespesa(1, "Combustível"));
            tiposDespesa.add(new TipoDespesa(2, "Manutenção Mecânica"));
            tiposDespesa.add(new TipoDespesa(3, "IPVA/Taxas"));
        }
    }

    private void salvarDados() {
        ArquivoDAO.salvarDados(this.tiposDespesa, NOME_ARQUIVO_TIPOS);
    }

    // Método Auxiliar para gerar um ID sequencial
    private int gerarProximoId() {
        if (tiposDespesa.isEmpty()) {
            return 1;
        }
        return tiposDespesa.get(tiposDespesa.size() - 1).getIdTipoDespesa() + 1;
    }

    public void cadastrarTipoDespesa(String descricao) {
        int novoId = gerarProximoId();
        TipoDespesa novoTipo = new TipoDespesa(novoId, descricao);
        tiposDespesa.add(novoTipo);
        salvarDados();
    }

    public List<TipoDespesa> listarTodos() {
        return this.tiposDespesa;
    }

    /**
     * MÉTODO NECESSÁRIO PARA A TIPODESPESAVIEW
     */
    public TipoDespesa buscarPorId(int id) {
        for (TipoDespesa t : tiposDespesa) {
            if (t.getIdTipoDespesa() == id) {
                return t;
            }
        }
        return null;
    }

    public boolean atualizarTipoDespesa(TipoDespesa tipoAtualizado) {
        // Atualização já está na memória; apenas salvamos
        salvarDados();
        return true;
    }

    public boolean excluirTipoDespesa(int id) {
        TipoDespesa tipoParaRemover = buscarPorId(id);

        if (tipoParaRemover != null) {
            tiposDespesa.remove(tipoParaRemover);
            salvarDados();
            return true;
        }
        return false;
    }
}