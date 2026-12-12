package fases;

import bubbleShooter.Tabuleiro;

public interface Fase {
    void montarTabuleiro(Tabuleiro tabuleiro, int larguraTela);
    String getNome();

    default String getCaminhoImagemFundo() {
        return "/imagens/bg_jogo.png";
    }

    default int getTirosParaDescer() {
        return 6;
    }
}