import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o caminho da pasta: ");
        String raiz = sc.nextLine();

        Path caminhoRaiz = Paths.get(raiz);
        if(!Files.isDirectory(caminhoRaiz)){
            System.out.println("Erro: " + raiz + " não é um diretório válido!");
            return;
        }

        Indexador indexador = new Indexador();
        Armazenar armazenar = new Armazenar();

        armazenar.carregarArquivo(indexador);

        Buscador buscador = new Buscador();
        List<Path> arquivos = buscador.buscaArquivo(raiz);

        ExecutorService executor = Executors.newFixedThreadPool(
                Runtime.getRuntime().availableProcessors()
        );

        for (Path arquivo : arquivos) {
            executor.execute(()->indexador.processar(arquivo));
        }
        executor.shutdown();

        try{
           executor.awaitTermination(1, TimeUnit.HOURS);
        } catch (InterruptedException e){
            e.printStackTrace();
        }

        armazenar.salvarArquivo(indexador);
        System.out.println("Indexação concluída");

        while(true){
            System.out.println("\nDigite uma palavra para buscar ou 'sair' para encerrar:");

            String palavraBusca = sc.nextLine().toLowerCase();
            if(palavraBusca.equals("sair")){
                break;
            }

            if (indexador.getIndex().containsKey(palavraBusca)) {
                System.out.println("Encontrado em: " + indexador.getIndex().get(palavraBusca));
            } else {
                System.out.println("Termo não encontrado.");
                System.out.println("Digite 's' caso queira adicionar manualmente ou qualquer outra tecla para cancelar:");

                String resposta = sc.nextLine().toLowerCase();
                if(resposta.equals("s")){
                    System.out.println("Digite o caminho para este termo:");
                    String novoDir = sc.nextLine();

                    indexador.adicionarTermo(palavraBusca, novoDir);
                    armazenar.salvarArquivo(indexador);

                    System.out.println("Termo "+ palavraBusca +" salvo no arquivo!");
                } else {
                    System.out.println("Operação cancelada.");
                }

            }
        }
    }
}