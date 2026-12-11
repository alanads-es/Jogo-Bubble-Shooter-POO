package fases;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ProgressoFases {

    private static final Path ARQUIVO = Path.of("progresso.txt");

    // A primeira fase sempre começa desbloqueada.
    public static boolean isDesbloqueada(int numeroFase) {

        if (numeroFase == 1) {
            return true;
        }

        if (numeroFase < 1 || numeroFase > 5) {
            return false;
        }

        return numeroFase <= obterMaiorFaseDesbloqueada();
    }

    // Lê o arquivo e descobre a maior fase desbloqueada.
    private static int obterMaiorFaseDesbloqueada() {

        if (!Files.exists(ARQUIVO)) {
            return 1;
        }

        try {
            String conteudo = Files.readString(ARQUIVO).trim();

            int fase = Integer.parseInt(conteudo);

            return Math.max(1, Math.min(fase, 5));

        } catch (IOException | NumberFormatException e) {
            System.err.println("Erro ao ler o progresso: " + e.getMessage());
            return 1;
        }
    }

    // Libera a próxima fase depois de uma vitória.
    public static void concluirFase(int numeroFase) {

        if (numeroFase < 1 || numeroFase > 5) {
            return;
        }

        int faseAtual = obterMaiorFaseDesbloqueada();

        int proximaFase = Math.max(faseAtual, Math.min(numeroFase + 1, 5));

        try {
            Files.writeString(ARQUIVO,String.valueOf(proximaFase));

        } catch (IOException e) {
            System.err.println("Erro ao salvar o progresso: " + e.getMessage());
        }
    }

    public static void resetarProgresso() {
        try {
            Files.writeString(ARQUIVO, "1");
        } catch (IOException e) {
            System.err.println("Erro ao resetar o progresso: " + e.getMessage());
        }
    }
}
