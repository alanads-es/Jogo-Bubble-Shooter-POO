package fases;

import bubbleShooter.Tabuleiro;

public class Fase5 implements Fase {

    @Override
    public String getNome() {
        return "Fase 5 - Desafio Final";
    }

    @Override
    public String getCaminhoImagemFundo() {
        return "/imagens/bg_fase5.png";
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "0000111111111110000",
                "0001111111111111000",
                "0011110000011111100",
                "0111100000000111110",
                "1111000000000011111",
                "0111100000000111110",
                "0011110000011111100",
                "0001111111111111000",
                "0000111111111110000"
        };

        MontadorFase.montar(
                tabuleiro,
                larguraTela,
                desenho,
                15,
                0
        );
    }
}
