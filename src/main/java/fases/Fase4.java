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
    public int getTirosParaDescer() {
        return 20;
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "11111111111111111111111111",
                "11001100110011001100110011",
                "01100110011001100110011001",
                "00110011001100110011001100",
                "01100110011001100110011001",
                "11001100110011001100110011",
                "11110011110011110011110011"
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
