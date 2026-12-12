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
    public int getTirosParaDescer() {
        return 30;
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "11111111111111111111111111",
                "01111111111111111111111110",
                "00111111111111111111111100",
                "00011111111111111111111000",
                "00001111111111111111110000",
                "00000111111111111111100000",
                "00000011111111111111000000"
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
