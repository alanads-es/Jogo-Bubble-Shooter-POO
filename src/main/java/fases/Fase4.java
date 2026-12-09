package fases;

import bubbleShooter.Tabuleiro;

public class Fase4 implements Fase {

    @Override
    public String getNome() {
        return "Fase 4 - Caminho das Bolhas";
    }

    @Override
    public String getCaminhoImagemFundo() {
        return "/imagens/bg_fase4.png";
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "1111100000000000000",
                "0111111000000000000",
                "0011111110000000000",
                "0000011111100000000",
                "0000000111111000000",
                "0000000011111110000",
                "0000000000011111100",
                "0000000000001111110"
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
