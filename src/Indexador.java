import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class Indexador {
    private ConcurrentHashMap<String, Set<String>> index = new ConcurrentHashMap<>();

    public ConcurrentHashMap<String, Set<String>> getIndex() {
        return index;
    }

    public void adicionarTermo(String termo, String diretorio) {
        termo = termo.toLowerCase();

        index.compute(termo, (k, v) -> {
            if (v == null) {
                Set<String> set = ConcurrentHashMap.newKeySet();
                set.add(diretorio);
                return set;
            } else {
                v.add(diretorio);
                return v;
            }
        });
    }
    public void processar(Path caminho) {
        try {
            String conteudo = Files.readString(caminho);

            conteudo = conteudo.replaceAll("[^a-zA-Z0-9\\s]", "");

            String[] palavras = conteudo.split("\\s+");

           String diretorio;
           if (caminho.getParent() != null) {
               diretorio = caminho.getParent().toString();
           } else {
               diretorio = "";
           }

           for (String palavra : palavras) {
               if (!palavra.isBlank()) {
                   adicionarTermo(palavra, diretorio);
               }
           }

        } catch (IOException e) {
            System.out.println("Erro ao processar arquivo: " + caminho);
        }
    }
}
