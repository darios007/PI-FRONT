package model;

import java.io.Serializable;

public class TipoDespesa implements Serializable {

    private static final long serialVersionUID = 1L;

    private int idTipoDespesa;
    private String descricao;

    // Construtor completo (usado pelo Controller)
    public TipoDespesa(int idTipoDespesa, String descricao) {
        this.idTipoDespesa = idTipoDespesa;
        this.descricao = descricao;
    }

    // Getters
    public int getIdTipoDespesa() {
        return idTipoDespesa;
    }

    public String getDescricao() {
        return descricao;
    }

    // Setter (usado pela View para edição)
    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}