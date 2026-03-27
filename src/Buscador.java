import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Buscador {
    public List<Path> buscaArquivo(String raiz){

        List<Path> arquivos = new ArrayList<>();
        Queue<Path> fila = new LinkedList<>();

        fila.add(Paths.get(raiz));

        while(!fila.isEmpty()){
            Path atual = fila.poll();

            try (DirectoryStream<Path> stream = Files.newDirectoryStream(atual)){
                for(Path p : stream){
                    if(Files.isDirectory(p)){
                        fila.add(p);
                    } else if (Files.isRegularFile(p)) {
                        arquivos.add(p);
                    }
                }
            } catch (IOException e) {
                System.out.println("Erro ao acessar: " + atual);
            }
        }
        return arquivos;
    }
}
