package fases;

import bubbleShooter.Tabuleiro;

public interface Fase {
    void montarTabuleiro(Tabuleiro tabuleiro, int larguraTela);
    String getNome();
}