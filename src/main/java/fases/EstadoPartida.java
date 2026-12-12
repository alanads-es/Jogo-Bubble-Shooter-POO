package fases;

public class EstadoPartida {

    private final int numeroFase;
    private final int pontuacao;
    private final int contadorTiros;
    private final int deslocamentoParidade;
    private final String corAtual;
    private final String corProxima;
    private final String[] linhasGrade;

    public EstadoPartida(
            int numeroFase,
            int pontuacao,
            int contadorTiros,
            int deslocamentoParidade,
            String corAtual,
            String corProxima,
            String[] linhasGrade) {
        this.numeroFase = numeroFase;
        this.pontuacao = pontuacao;
        this.contadorTiros = contadorTiros;
        this.deslocamentoParidade = deslocamentoParidade;
        this.corAtual = corAtual;
        this.corProxima = corProxima;
        this.linhasGrade = linhasGrade.clone();
    }

    public int getNumeroFase() { return numeroFase; }
    public int getPontuacao() { return pontuacao; }
    public int getContadorTiros() { return contadorTiros; }
    public int getDeslocamentoParidade() { return deslocamentoParidade; }
    public String getCorAtual() { return corAtual; }
    public String getCorProxima() { return corProxima; }
    public String[] getLinhasGrade() { return linhasGrade.clone(); }
}