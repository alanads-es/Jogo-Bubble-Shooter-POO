package fases;

import bubbleShooter.Bolha;
import bubbleShooter.PaletaCores;
import bubbleShooter.Tabuleiro;

public class MontadorFase {

    public static void montar(Tabuleiro tabuleiro, int larguraTela, String[] desenho, int raio, double inicioY) {
        if (desenho.length > tabuleiro.getNumeroLinhas()) {
            throw new IllegalArgumentException("O desenho possui linhas demais.");
        }

        tabuleiro.configurarGrade(larguraTela, raio, inicioY);

        int larguraDesenho = 0;
        for (String linha : desenho) {
            larguraDesenho = Math.max(larguraDesenho, linha.length());
        }

        int colunaInicial = (tabuleiro.getNumeroColunas() - larguraDesenho) / 2;

        for (int linha = 0; linha < desenho.length; linha++) {
            for (int coluna = 0; coluna < desenho[linha].length(); coluna++) {
                if (desenho[linha].charAt(coluna) == '1') {
                    tabuleiro.adicionarBolha(linha, coluna + colunaInicial, criarBolhaAleatoria(raio));
                }
            }
        }
    }

    private static Bolha criarBolhaAleatoria(int raio) {
        Bolha bolha = new Bolha(0, 0, raio, 0, 0);
        bolha.setCor(PaletaCores.sortearCor());
        return bolha;
    }
}