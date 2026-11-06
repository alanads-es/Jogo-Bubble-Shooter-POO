package bubbleShooter;

import java.awt.Graphics2D;

public class Tabuleiro {

    private Bolha[][] grade;

    private int linhas;
    private int colunas;
    private int raio;
    private int inicioX;
    private int inicioY;

    public Tabuleiro(int linhas, int colunas, int raio, int inicioX, int inicioY) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.raio = raio;
        this.inicioX = inicioX;
        this.inicioY = inicioY;

        grade = new Bolha[linhas][colunas];
    }

    public double calcularX(int linha, int coluna) {
        return inicioX + coluna * (raio * 2) + (linha % 2) * raio;
    }

    public double calcularY(int linha) {
        return inicioY + linha * (raio * Math.sqrt(3));
    }

    public boolean adicionarBolha(int linha, int coluna, Bolha bolha) {

        if (linha < 0 || linha >= linhas || coluna < 0 || coluna >= colunas) {
            return false;
        }

        if (grade[linha][coluna] != null) {
            return false;
        }

        bolha.setX(calcularX(linha, coluna));
        bolha.setY(calcularY(linha));

        grade[linha][coluna] = bolha;

        return true;
    }

    public void desenhar(Graphics2D g) {

        for (int linha = 0; linha < linhas; linha++) {
            for (int coluna = 0; coluna < colunas; coluna++) {

                if (grade[linha][coluna] != null) {
                    grade[linha][coluna].desenhar(g);
                }
            }
        }
    }

    public Bolha getBolha(int linha, int coluna) {
        return grade[linha][coluna];
    }

    public boolean verificarColisao(Bolha projetil) {

        for (int linha = 0; linha < linhas; linha++) {
            for (int coluna = 0; coluna < colunas; coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null) {

                    double dx = (projetil.getX() + projetil.getRaio()) - (bolha.getX() + bolha.getRaio());
                    double dy = (projetil.getY() + projetil.getRaio()) - (bolha.getY() + bolha.getRaio());
                    double distancia = Math.sqrt(dx * dx + dy * dy);
                    double distanciaMinima = projetil.getRaio() + bolha.getRaio();

                    if (distancia <= distanciaMinima) {
                        return true;
                    }
                }
            }
        }

        return false;
    }

    public boolean encaixarProjetil(Bolha projetil) {

        for (int linha = 0; linha < linhas; linha++) {
            for (int coluna = 0; coluna < colunas; coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null) {

                    double dx = (projetil.getX() + projetil.getRaio()) - (bolha.getX() + bolha.getRaio());
                    double dy = (projetil.getY() + projetil.getRaio()) - (bolha.getY() + bolha.getRaio());
                    double distancia = Math.sqrt(dx * dx + dy * dy);
                    double distanciaMinima = projetil.getRaio() + bolha.getRaio();

                    if (distancia <= distanciaMinima) {

                        int[][] vizinhos;

                        if (linha % 2 == 0) {

                            vizinhos = new int[][]{
                                    {0, -1}, {0, 1},
                                    {-1, -1}, {-1, 0},
                                    {1, -1}, {1, 0}
                            };

                        } else {

                            vizinhos = new int[][]{
                                    {0, -1}, {0, 1},
                                    {-1, 0}, {-1, 1},
                                    {1, 0}, {1, 1}
                            };
                        }

                        int melhorLinha = -1;
                        int melhorColuna = -1;

                        double menorDistancia = Double.MAX_VALUE;

                        for (int[] vizinho : vizinhos) {

                            int novaLinha = linha + vizinho[0];
                            int novaColuna = coluna + vizinho[1];

                            if (novaLinha >= 0 && novaLinha < linhas && novaColuna >= 0 && novaColuna < colunas && grade[novaLinha][novaColuna] == null) {

                                double novoX = calcularX(novaLinha, novaColuna);
                                double novoY = calcularY(novaLinha);
                                double diferencaX = (projetil.getX() + projetil.getRaio()) - (novoX + projetil.getRaio());
                                double diferencaY = (projetil.getY() + projetil.getRaio()) - (novoY + projetil.getRaio());
                                double distanciaPosicao = Math.sqrt(diferencaX * diferencaX + diferencaY * diferencaY);

                                if (distanciaPosicao < menorDistancia) {

                                    menorDistancia = distanciaPosicao;
                                    melhorLinha = novaLinha;
                                    melhorColuna = novaColuna;
                                }
                            }
                        }

                        if (melhorLinha != -1) {
                            adicionarBolha(melhorLinha, melhorColuna, projetil);
                        }

                        return true;
                    }
                }
            }
        }

        return false;
    }
}