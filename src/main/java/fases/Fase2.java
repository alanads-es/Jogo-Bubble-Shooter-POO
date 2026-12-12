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
    public int getTirosParaDescer() {
        return 40;
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "11110011111000011111001111",
                "11100111111100111111100111",
                "11001111111111111111110011",
                "10011111110000001111111001",
                "00111111100000000111111100",
                "00011111000000000011111000"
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