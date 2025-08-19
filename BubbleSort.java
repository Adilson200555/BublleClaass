import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

// Importante: Mude o nome da classe para BubbleSort para que corresponda ao nome do seu arquivo BubbleSort.java
public class BubbleSort {

    /**
     * Implementação do algoritmo Bubble Sort com otimização.
     * Utiliza uma flag 'troca' para interromper a execução se nenhuma
     * troca ocorrer em uma fase, indicando que o array já está ordenado.
     * @param arr O array de inteiros a ser ordenado.
     * @return Um array contendo as contagens de fases, comparações e trocas.
     */
    public static int[] bubbleSortOtimizado(Integer[] arr) {
        int fases = 0;
        int comparacoes = 0;
        int trocas = 0;
        int n = arr.length;
        boolean troca;
        for (int i = 0; i < n - 1; i++) {
            fases++;
            troca = false;
            for (int j = 0; j < n - 1 - i; j++) {
                comparacoes++;
                if (arr[j] > arr[j + 1]) {
                    // Realiza a troca
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    trocas++;
                    troca = true;
                }
            }
            // Se nenhuma troca ocorreu nesta fase, o array já está ordenado.
            if (!troca) {
                break;
            }
        }
        return new int[]{fases, comparacoes, trocas};
    }

    /**
     * Implementação do algoritmo Bubble Sort padrão sem otimizações.
     * @param arr O array de inteiros a ser ordenado.
     * @return Um array contendo as contagens de fases, comparações e trocas.
     */
    public static int[] bubbleSortPadrao(Integer[] arr) {
        int fases = 0;
        int comparacoes = 0;
        int trocas = 0;
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            fases++;
            for (int j = 0; j < n - 1 - i; j++) {
                comparacoes++;
                if (arr[j] > arr[j + 1]) {
                    // Realiza a troca
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    trocas++;
                }
            }
        }
        return new int[]{fases, comparacoes, trocas};
    }
    
    /**
     * Carrega números inteiros de um arquivo de texto.
     * @param nomeArquivo O nome do arquivo a ser carregado.
     * @return Um array de inteiros.
     * @throws IOException Se ocorrer um erro ao ler o arquivo.
     */
    public static Integer[] carregarArquivo(String nomeArquivo) throws IOException {
        List<String> linhas = Files.readAllLines(Paths.get(nomeArquivo));
        Integer[] numeros = new Integer[linhas.size()];
        for (int i = 0; i < linhas.size(); i++) {
            numeros[i] = Integer.parseInt(linhas.get(i).trim());
        }
        return numeros;
    }

    public static void main(String[] args) {
        // Exemplo com um array já ordenado para demonstrar a otimização
        Integer[] arrOrdenado = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        
        System.out.println("--- Executando com array já ordenado ---");
        System.out.println("Array original: " + Arrays.toString(arrOrdenado));
        
        Integer[] arrParaOtimizado = Arrays.copyOf(arrOrdenado, arrOrdenado.length);
        int[] resultadoOtimizado = bubbleSortOtimizado(arrParaOtimizado);
        System.out.println("Resultado com Bubble Sort Otimizado:");
        System.out.println("  - Fases: " + resultadoOtimizado[0]);
        System.out.println("  - Comparações: " + resultadoOtimizado[1]);
        System.out.println("  - Trocas: " + resultadoOtimizado[2]);
        System.out.println("  - Array ordenado: " + Arrays.toString(arrParaOtimizado));
        
        System.out.println("\n--- Exemplo de uso com arquivo de dados ---");
        // Substitua "dados.txt" pelo nome do seu arquivo
        String nomeArquivo = "dados.txt"; 
        
        try {
            Integer[] dadosOriginais = carregarArquivo(nomeArquivo);
            System.out.println("Array carregado do arquivo '" + nomeArquivo + "': " + Arrays.toString(dadosOriginais));

            // Teste com o Bubble Sort Padrão
            Integer[] arrParaPadrao = Arrays.copyOf(dadosOriginais, dadosOriginais.length);
            System.out.println("\nExecutando Bubble Sort Padrão...");
            int[] resultadoPadrao = bubbleSortPadrao(arrParaPadrao);
            System.out.println("Fases: " + resultadoPadrao[0]);
            System.out.println("Comparações: " + resultadoPadrao[1]);
            System.out.println("Trocas: " + resultadoPadrao[2]);

            // Teste com o Bubble Sort Otimizado
            Integer[] arrParaOtimizado2 = Arrays.copyOf(dadosOriginais, dadosOriginais.length);
            System.out.println("\nExecutando Bubble Sort Otimizado...");
            int[] resultadoOtimizado2 = bubbleSortOtimizado(arrParaOtimizado2);
            System.out.println("Fases: " + resultadoOtimizado2[0]);
            System.out.println("Comparações: " + resultadoOtimizado2[1]);
            System.out.println("Trocas: " + resultadoOtimizado2[2]);

        } catch (IOException e) {
            System.out.println("Erro ao carregar o arquivo: " + e.getMessage());
        }
    }
}