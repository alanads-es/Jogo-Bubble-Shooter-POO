package fases;

import bubbleShooter.Tabuleiro;

public class Fase1 implements Fase {

    @Override
    public String getNome() {
        return "Fase 1 - O Início";
    }

    @Override
    public String getCaminhoImagemFundo() {
        return "/imagens/bg_fase1.png";
    }

    @Override
    public int getTirosParaDescer() {
        return 50;
    }

    @Override
    public void montarTabuleiro(
            Tabuleiro tabuleiro,
            int larguraTela) {

        String[] desenho = {
                "11111111111111111111111111",
                "11111111111111111111111111",
                "11111111111111111111111111",
                "11111111111111111111111111"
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
