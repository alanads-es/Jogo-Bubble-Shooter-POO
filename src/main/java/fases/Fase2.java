package fases;

import bubbleShooter.Tabuleiro;

public class Fase2 implements Fase {

    @Override
    public String getNome() {
        return "Fase 2 - Desafio Geométrico";
    }

    @Override
    public String getCaminhoImagemFundo() {
        return "/imagens/bg_fase2.png";
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "0000011111111000000",
                "0001111111111110000",
                "0011111111111111000",
                "0111111111111111100",
                "1111111111111111110",
                "0111111111111111100",
                "0011111111111111000"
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