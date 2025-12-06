package DataAccessObject;

import java.io.*;
import java.util.List;

public class ArquivoDAO {

    // --- 1. MÉTODO SALVAR (CORRIGIDO: Aceita nome do arquivo) ---
    public static void salvarDados(Object dados, String nomeArquivo) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(nomeArquivo))) {
            oos.writeObject(dados);
            System.out.println("✅ Dados salvos em disco: " + nomeArquivo);
        } catch (IOException e) {
            System.err.println("❌ Erro ao salvar dados no disco.");
            e.printStackTrace();
        }
    }

    // --- 2. MÉTODO LER (CORRIGIDO: Aceita nome do arquivo) ---
    @SuppressWarnings("unchecked")
    public static Object lerDados(String nomeArquivo) {
        File arquivo = new File(nomeArquivo);
        if (arquivo.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(arquivo))) {
                System.out.println("🔄 Dados carregados do disco: " + nomeArquivo);
                return ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("❌ Erro ao carregar dados. Iniciando com lista vazia.");
                e.printStackTrace();
            }
        }
        return null;
    }
}