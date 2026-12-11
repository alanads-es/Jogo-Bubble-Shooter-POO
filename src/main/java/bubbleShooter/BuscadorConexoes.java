package bubbleShooter;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class BuscadorConexoes {

    // Busca em largura (BFS) para encontrar bolhas conectadas da mesma cor
    public static List<Bolha> buscarGrupoMesmaCor(Tabuleiro tab, int linhaInicial, int colunaInicial) {
        List<Bolha> grupo = new ArrayList<>();
        Bolha origem = tab.getBolha(linhaInicial, colunaInicial);
        if (origem == null) return grupo;

        boolean[][] visitadas = new boolean[tab.getNumeroLinhas()][tab.getNumeroColunas()];
        Queue<int[]> fila = new LinkedList<>();

        fila.add(new int[]{linhaInicial, colunaInicial});
        visitadas[linhaInicial][colunaInicial] = true;

        while (!fila.isEmpty()) {
            int[] pos = fila.poll();
            Bolha atual = tab.getBolha(pos[0], pos[1]);
            if (atual == null || atual.isEstourando()) continue;

            grupo.add(atual);

            for (int[] viz : tab.obterVizinhos(pos[0], pos[1])) {
                int l = viz[0], c = viz[1];
                if (!tab.posicaoValida(l, c) || visitadas[l][c]) continue;

                Bolha candidata = tab.getBolha(l, c);
                if (candidata != null && !candidata.isEstourando() && candidata.getCor().equals(origem.getCor())) {
                    visitadas[l][c] = true;
                    fila.add(new int[]{l, c});
                }
            }
        }
        return grupo;
    }

    // Identifica e remove bolhas que perderam a ligação com a primeira linha (teto)
    public static void removerDesconectadasDoTopo(Tabuleiro tab) {
        int linhas = tab.getNumeroLinhas();
        int colunas = tab.getNumeroColunas();
        boolean[][] conectadas = new boolean[linhas][colunas];
        Queue<int[]> fila = new LinkedList<>();

        for (int c = 0; c < colunas; c++) {
            Bolha topo = tab.getBolha(0, c);
            if (topo != null && !topo.isEstourando()) {
                conectadas[0][c] = true;
                fila.add(new int[]{0, c});
            }
        }

        while (!fila.isEmpty()) {
            int[] pos = fila.poll();
            for (int[] viz : tab.obterVizinhos(pos[0], pos[1])) {
                int l = viz[0], c = viz[1];
                if (!tab.posicaoValida(l, c) || conectadas[l][c]) continue;

                Bolha candidata = tab.getBolha(l, c);
                if (candidata != null && !candidata.isEstourando()) {
                    conectadas[l][c] = true;
                    fila.add(new int[]{l, c});
                }
            }
        }

        for (int l = 0; l < linhas; l++) {
            for (int c = 0; c < colunas; c++) {
                Bolha b = tab.getBolha(l, c);
                if (b != null && !b.isEstourando() && !conectadas[l][c]) {
                    tab.removerBolha(l, c);
                }
            }
        }
    }
}