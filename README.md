# Sistema de Busca Indexada Multithread

## Descrição
Esta atividade é um sistema de busca em Java que varre diretórios, processa arquivos de texto e cria um ***Índice Invertido***. Ele utiliza ***Threads*** para que a indexação de múltiplos arquivos ocorra de forma paralela e eficiente.

O programa permite buscar palavras-chave e descobrir em quais pastas elas estão. Além de permitir a inserção manual de novos termos e diretórios.

## Tecnologias e Conceitos
- **Multithreading**: Processamento paralelo para leitura de arquivos.
- **Busca em Largura (BFS)**: Para percorrer pastas e subpastas de forma organizada.
- **Persistência**: O índice é salvo em um arquivo ***index.txt***, permitindo que os dados sejam mantidos mesmo após fechar o programa.
- **ConcurrentHashMap**: Para garantir que as threads não conflitem ao atualizar o índice.

---

## Como Executar
1. Execute a classe ***Main***.
2. Digite o nome da pasta (ex: ***arquivos*** ou ***"."***).
3. Após a "**Indexação concluída**", digite o termo desejado.
4. Caso o termo não exista, você poderá **adicioná-lo manualmente** ao índice.

## Funcionalidades
- **Busca de termos:** Localiza em quais diretórios a palavra aparece.
- **Inclusão Manual:** Se um termo não for encontrado, o usuário pode adicioná-lo manualmente ao banco de dados.
- **Persistência:** Tudo o que é indexado ou adicionado manualmente é salvo no arquivo 'index.txt' e carregado na próxima execução.

## Estrutura do Projeto
* ***src/:*** Códigos-fonte do sistema.
* ***arquivos/:*** Pasta contendo arquivos `.txt` para teste.
* ***index.txt:*** Arquivo gerado que funciona como nosso "Banco de Dados".

---
*Desenvolvido como Atividade da Lista de Exercícios I de Paradigmas da Programação.*