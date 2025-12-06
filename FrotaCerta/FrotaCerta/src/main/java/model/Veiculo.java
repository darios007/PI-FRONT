package model;

import java.io.Serializable;

// Define a classe Veiculo, que agora pode ser salva em arquivo
public class Veiculo implements Serializable {

    private static final long serialVersionUID = 1L;

    // --- CAMPOS (ATRIBUTOS) ---
    private String placa;
    private String marca;
    private String modelo;
    private int anoFabricacao;
    private boolean status;

    // --- CONSTRUTOR ---
    public Veiculo(String placa, String marca, String modelo, int anoFabricacao, boolean status) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.status = status;
    }

    // --- MÉTODOS GETTERS E SETTERS ---

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    // LINHA 49 CORRIGIDA: Removido o 'void' extra.
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public void setAnoFabricacao(int anoFabricacao) {
        this.anoFabricacao = anoFabricacao;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }
}