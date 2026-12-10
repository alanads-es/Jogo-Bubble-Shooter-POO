package fases;

import bubbleShooter.Tabuleiro;

public class MontadorFase {

    public static void montar(
            Tabuleiro tabuleiro,
            int larguraTela,
            String[] desenho,
            int raio,
            double inicioY) {

        if (desenho == null || desenho.length < 4) {
            throw new IllegalArgumentException(
                    "O desenho precisa possuir pelo menos 4 linhas."
            );
        }

        for (String linha : desenho) {
            if (linha == null) {
                throw new IllegalArgumentException(
                        "O desenho não pode possuir linhas nulas."
                );
            }
        }

        tabuleiro.configurarDesenhoProgressivo(
                desenho,
                larguraTela,
                raio,
                inicioY
        );
    }
}