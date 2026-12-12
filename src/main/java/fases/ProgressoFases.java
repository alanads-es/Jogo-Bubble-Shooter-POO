package fases;

import base.AlertaErro;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProgressoFases {

    private static final Path ARQUIVO_JSON = Paths.get("progresso.json");
    private static final int TOTAL_FASES = 5;
    private static final int LINHAS_GRADE = 24;
    private static final int COLUNAS_GRADE = 26;

    private static int faseMaximaDesbloqueada = 1;
    private static final int[] recordes = new int[TOTAL_FASES + 1];
    private static EstadoPartida partidaEmAndamento = null;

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

    public static boolean temPartidaEmAndamento() {
        return partidaEmAndamento != null;
    }

    public static EstadoPartida getPartidaEmAndamento() {
        return partidaEmAndamento;
    }

    public static void salvarPartidaEmAndamento(EstadoPartida estado) {
        partidaEmAndamento = estado;
        salvar();
    }

    public static void limparPartidaEmAndamento() {
        if (partidaEmAndamento != null) {
            partidaEmAndamento = null;
            salvar();
        }
    }

    public static void registrarPontuacao(int numeroFase, int pontuacao) {
        boolean alterou = partidaEmAndamento != null;
        partidaEmAndamento = null;

        if (numeroFase >= 1 && numeroFase <= TOTAL_FASES && pontuacao > recordes[numeroFase]) {
            recordes[numeroFase] = pontuacao;
            alterou = true;
        }

        if (alterou) {
            salvar();
        }
    }

    public static void concluirFase(int numeroFase, int pontuacao) {
        boolean alterou = partidaEmAndamento != null;
        partidaEmAndamento = null;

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
        partidaEmAndamento = null;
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
                partidaEmAndamento = null;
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

            carregarPartidaEmAndamento(conteudo);
        } catch (IOException e) {
            faseMaximaDesbloqueada = 1;
            partidaEmAndamento = null;
            AlertaErro.exibir(
                    "Erro ao Carregar Progresso",
                    "Não foi possível ler o arquivo progresso.json. O jogo iniciará com o progresso padrão."
            );
        }
    }

    private static void carregarPartidaEmAndamento(String json) {
        if (!json.contains("\"partidaEmAndamento\"")
                || Pattern.compile("\"partidaEmAndamento\"\\s*:\\s*null").matcher(json).find()) {
            partidaEmAndamento = null;
            return;
        }

        Matcher blocoMatcher = Pattern.compile(
                "\"partidaEmAndamento\"\\s*:\\s*\\{(.*)\\}\\s*\\}\\s*$",
                Pattern.DOTALL
        ).matcher(json);

        if (!blocoMatcher.find()) {
            descartarPartidaCorrompida();
            return;
        }

        String bloco = blocoMatcher.group(1);
        int numeroFase = extrairValor(bloco, "numeroFase", -1);
        int pontuacao = extrairValor(bloco, "pontuacao", 0);
        int contadorTiros = extrairValor(bloco, "contadorTiros", 0);
        int deslocamentoParidade = extrairValor(bloco, "deslocamentoParidade", 0) % 2;
        String corAtual = extrairTexto(bloco, "corAtual", "B");
        String corProxima = extrairTexto(bloco, "corProxima", "R");

        Matcher gradeMatcher = Pattern.compile("\"grade\"\\s*:\\s*\\[(.*?)\\]", Pattern.DOTALL).matcher(bloco);
        if (!gradeMatcher.find() || !isDesbloqueada(numeroFase)) {
            descartarPartidaCorrompida();
            return;
        }

        List<String> linhas = new ArrayList<>();
        Matcher linhaMatcher = Pattern.compile("\"([CDXE\\.][RYBGM\\.]){" + COLUNAS_GRADE + "}\"")
                .matcher(gradeMatcher.group(1));
        while (linhaMatcher.find()) {
            String token = linhaMatcher.group();
            linhas.add(token.substring(1, token.length() - 1));
        }

        if (linhas.size() != LINHAS_GRADE) {
            descartarPartidaCorrompida();
            return;
        }

        partidaEmAndamento = new EstadoPartida(
                numeroFase,
                pontuacao,
                contadorTiros,
                deslocamentoParidade,
                corAtual,
                corProxima,
                linhas.toArray(new String[0])
        );
    }

    private static void descartarPartidaCorrompida() {
        partidaEmAndamento = null;
        salvar();
        AlertaErro.exibir(
                "Aviso de Salvamento",
                "Os dados da partida salva estavam inválidos e foram descartados."
        );
    }

    private static int extrairValor(String json, String chave, int padrao) {
        Pattern pattern = Pattern.compile("\"" + chave + "\"\\s*:\\s*(\\d+)");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return Integer.parseInt(matcher.group(1));
        }
        return padrao;
    }

    private static String extrairTexto(String json, String chave, String padrao) {
        Pattern pattern = Pattern.compile("\"" + chave + "\"\\s*:\\s*\"([^\"]+)\"");
        Matcher matcher = pattern.matcher(json);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return padrao;
    }

    private static void salvar() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n")
                .append("  \"faseMaximaDesbloqueada\": ").append(faseMaximaDesbloqueada).append(",\n")
                .append("  \"pontuacaoTotal\": ").append(getPontuacaoTotal()).append(",\n")
                .append("  \"recordes\": {\n")
                .append("    \"fase1\": ").append(recordes[1]).append(",\n")
                .append("    \"fase2\": ").append(recordes[2]).append(",\n")
                .append("    \"fase3\": ").append(recordes[3]).append(",\n")
                .append("    \"fase4\": ").append(recordes[4]).append(",\n")
                .append("    \"fase5\": ").append(recordes[5]).append("\n")
                .append("  },\n");

        if (partidaEmAndamento == null) {
            sb.append("  \"partidaEmAndamento\": null\n");
        } else {
            sb.append("  \"partidaEmAndamento\": {\n")
                    .append("    \"numeroFase\": ").append(partidaEmAndamento.getNumeroFase()).append(",\n")
                    .append("    \"pontuacao\": ").append(partidaEmAndamento.getPontuacao()).append(",\n")
                    .append("    \"contadorTiros\": ").append(partidaEmAndamento.getContadorTiros()).append(",\n")
                    .append("    \"deslocamentoParidade\": ").append(partidaEmAndamento.getDeslocamentoParidade()).append(",\n")
                    .append("    \"corAtual\": \"").append(partidaEmAndamento.getCorAtual()).append("\",\n")
                    .append("    \"corProxima\": \"").append(partidaEmAndamento.getCorProxima()).append("\",\n")
                    .append("    \"grade\": [\n");

            String[] linhas = partidaEmAndamento.getLinhasGrade();
            for (int i = 0; i < linhas.length; i++) {
                sb.append("      \"").append(linhas[i]).append("\"");
                if (i < linhas.length - 1) sb.append(",");
                sb.append("\n");
            }
            sb.append("    ]\n")
                    .append("  }\n");
        }

        sb.append("}");

        try {
            Files.writeString(ARQUIVO_JSON, sb.toString(), StandardCharsets.UTF_8);
        } catch (IOException e) {
            AlertaErro.exibir(
                    "Erro ao Salvar Progresso",
                    "Não foi possível salvar seu progresso no arquivo progresso.json."
            );
        }
    }
}