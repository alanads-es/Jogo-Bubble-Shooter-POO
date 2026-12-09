package fases;

import bubbleShooter.Bolha;
import bubbleShooter.PaletaCores;
import bubbleShooter.Tabuleiro;

public class MontadorFase {

    public static void montar(
            Tabuleiro tabuleiro,
            int larguraTela,
            String[] desenho,
            int raio,
            double inicioY) {

        // Verifica se o desenho cabe na grade
        if (desenho.length > tabuleiro.getNumeroLinhas()) {
            throw new IllegalArgumentException(
                    "O desenho possui linhas demais."
            );
        }

        // Configura a geometria do tabuleiro
        tabuleiro.configurarGrade(
                larguraTela,
                raio,
                inicioY
        );

        // Descobre a maior largura do desenho
        int larguraDesenho = 0;

        for (String linha : desenho) {
            larguraDesenho = Math.max(
                    larguraDesenho,
                    linha.length()
            );
        }

        // Centraliza o desenho na grade
        int colunaInicial =
                (tabuleiro.getNumeroColunas() - larguraDesenho) / 2;

        // Percorre as linhas do desenho
        for (int linha = 0;
             linha < desenho.length;
             linha++) {

            // Percorre as colunas
            for (int coluna = 0;
                 coluna < desenho[linha].length();
                 coluna++) {

                char caractere =
                        desenho[linha].charAt(coluna);

                // 1 representa uma posição ocupada
                if (caractere == '1') {

                    Bolha bolha = new Bolha(
                            0,
                            0,
                            raio,
                            0,
                            0
                    );

                    bolha.setCor(
                            PaletaCores.sortearCor()
                    );

                    // Insere a bolha na posição centralizada
                    tabuleiro.adicionarBolha(
                            linha,
                            coluna + colunaInicial,
                            bolha
                    );
                }
            }
        }
    }
}
