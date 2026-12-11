package bubbleShooter;

public class Pontuacao {

    private static final int PONTOS_BOLHA_ESTOURADA = 10;
    private static final int PONTOS_BOLHA_DERRUBADA = 20;

    private int pontos = 0;

    public void registrarEstouro(int quantidadeBolhas) {
        pontos += quantidadeBolhas * PONTOS_BOLHA_ESTOURADA;
    }

    public void registrarQueda(int quantidadeBolhas) {
        pontos += quantidadeBolhas * PONTOS_BOLHA_DERRUBADA;
    }

    public int getPontos() {
        return pontos;
    }
}