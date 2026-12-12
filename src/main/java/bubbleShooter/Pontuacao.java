package bubbleShooter;

public class Pontuacao {

    private static final int PONTOS_POR_ESTOURO = 10;
    private static final int PONTOS_POR_QUEDA = 20;

    private int pontos = 0;

    public void registrarEstouro(int quantidade) {
        if (quantidade > 0) {
            pontos += quantidade * PONTOS_POR_ESTOURO;
        }
    }

    public void registrarQueda(int quantidade) {
        if (quantidade > 0) {
            pontos += quantidade * PONTOS_POR_QUEDA;
        }
    }

    public void registrarBonus(int bonus) {
        if (bonus > 0) {
            pontos += bonus;
        }
    }

    public void setPontos(int pontos) {
        this.pontos = Math.max(0, pontos);
    }

    public int getPontos() {
        return pontos;
    }
}