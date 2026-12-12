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
    public int getTirosParaDescer() {
        return 10;
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "11111111111111111111111111",
                "11111111111111111111111111",
                "11111001111111111110011111",
                "11110000111111111100001111",
                "11111001111111111110011111",
                "11111111111111111111111111",
                "11100111001111110011100111"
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
