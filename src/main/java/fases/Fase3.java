package fases;

import bubbleShooter.Tabuleiro;

public class Fase3 implements Fase {

    @Override
    public String getNome() {
        return "Fase 3 - Pirâmide Colorida";
    }

    @Override
    public String getCaminhoImagemFundo() {
        return "/imagens/bg_fase3.png";
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "0000000001000000000",
                "0000000011100000000",
                "0000000111110000000",
                "0000001111111000000",
                "0000011111111100000",
                "0000111111111110000",
                "0001111111111111000",
                "0011111111111111100"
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
