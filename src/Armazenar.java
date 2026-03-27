import java.io.*;
import java.util.Arrays;

public class Armazenar {
    private static final String ARQUIVO = "index.txt";

    public void salvarArquivo(Indexador indexador) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ARQUIVO))){

            for (String termo : indexador.getIndex().keySet()) {
                String linha = termo + "=" +
                        String.join(",", indexador.getIndex().get(termo));

                bw.write(linha);
                bw.newLine();
            }
            bw.flush();
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    public void carregarArquivo(Indexador indexador) {
        File arquivo = new File(ARQUIVO);
        if (!arquivo.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(arquivo))){
            String linha;

            while ((linha = br.readLine()) != null){
                String[] partes = linha.split("=");

                if (partes.length == 2) {
                    String termo = partes[0];
                    String[] dirs = partes[1].split(",");

                    for (String dir : dirs) {
                        indexador.adicionarTermo(termo, dir);
                    }
                }
            }

        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
