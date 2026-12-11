package fases;

import base.AlertaErro;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProgressoFases {

    private static final Path ARQUIVO_JSON = Paths.get("progresso.json");
    private static final int TOTAL_FASES = 5;

    private static int faseMaximaDesbloqueada = 1;
    private static final int[] recordes = new int[TOTAL_FASES + 1];

    static {
        carregar();
    }

    public static boolean isDesbloqueada(int numeroFase) {
        return numeroFase >= 1 && numeroFase <= faseMaximaDesbloqueada;
    }

    public static int getRecordeFase(int numeroFase) {
        if (numeroFase >= 1 && numeroFase <= TOTAL_FASES) {
            return recordes[numeroFase];
        }
        return 0;
    }

    public static int getPontuacaoTotal() {
        int total = 0;
        for (int i = 1; i <= TOTAL_FASES; i++) {
            total += recordes[i];
        }
        return total;
    }

    public static void registrarPontuacao(int numeroFase, int pontuacao) {
        if (numeroFase >= 1 && numeroFase <= TOTAL_FASES && pontuacao > recordes[numeroFase]) {
            recordes[numeroFase] = pontuacao;
            salvar();
        }
    }

    public static void concluirFase(int numeroFase, int pontuacao) {
        boolean alterou = false;

        if (numeroFase >= faseMaximaDesbloqueada && numeroFase < TOTAL_FASES) {
            faseMaximaDesbloqueada = numeroFase + 1;
            alterou = true;
        }

        if (numeroFase >= 1 && numeroFase <= TOTAL_FASES && pontuacao > recordes[numeroFase]) {
            recordes[numeroFase] = pontuacao;
            alterou = true;
        }

        if (alterou) {
            salvar();
        }
    }

    public static void resetarProgresso() {
        faseMaximaDesbloqueada = 1;
        for (int i = 1; i <= TOTAL_FASES; i++) {
            recordes[i] = 0;
        }
        salvar();
    }

    private static void carregar() {
        if (!Files.exists(ARQUIVO_JSON)) {
            salvar();
            return;
        }

        try {
            String conteudo = Files.readString(ARQUIVO_JSON, StandardCharsets.UTF_8);

            if (!conteudo.contains("\"faseMaximaDesbloqueada\"")) {
                faseMaximaDesbloqueada = 1;
                salvar();
                AlertaErro.exibir(
                        "Aviso de Progresso",
                        "O arquivo de progresso estava corrompido e foi restaurado para o início."
                );
                return;
            }

            faseMaximaDesbloqueada = extrairValor(conteudo, "faseMaximaDesbloqueada", 1);

            if (faseMaximaDesbloqueada < 1) faseMaximaDesbloqueada = 1;
            if (faseMaximaDesbloqueada > TOTAL_FASES) faseMaximaDesbloqueada = TOTAL_FASES;

            for (int i = 1; i <= TOTAL_FASES; i++) {
                recordes[i] = extrairValor(conteudo, "fase" + i, 0);
            }
        } catch (IOException e) {
            faseMaximaDesbloqueada = 1;
            AlertaErro.exibir(
                    "Erro ao Carregar Progresso",
                    "Não foi possível ler o arquivo progresso.json. O jogo iniciará com o progresso padrão."
            );
        }
    }

    private static int extrairValor(String json, String chave, int padrao) {
        Pattern pattern = Pattern.compile("\"" + chave + "\"\\s*:\\s*(\\d+)");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return padrao;
    }

    private static void salvar() {
        String json = "{\n" +
                "  \"faseMaximaDesbloqueada\": " + faseMaximaDesbloqueada + ",\n" +
                "  \"pontuacaoTotal\": " + getPontuacaoTotal() + ",\n" +
                "  \"recordes\": {\n" +
                "    \"fase1\": " + recordes[1] + ",\n" +
                "    \"fase2\": " + recordes[2] + ",\n" +
                "    \"fase3\": " + recordes[3] + ",\n" +
                "    \"fase4\": " + recordes[4] + ",\n" +
                "    \"fase5\": " + recordes[5] + "\n" +
                "  }\n" +
                "}";

        try {
            Files.writeString(ARQUIVO_JSON, json, StandardCharsets.UTF_8);
        } catch (IOException e) {
            AlertaErro.exibir(
                    "Erro ao Salvar Progresso",
                    "Não foi possível salvar seu progresso no arquivo progresso.json."
            );
        }
    }
}