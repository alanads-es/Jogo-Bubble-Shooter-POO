package bubbleShooter;

import bolhas.Bolha;
import bolhas.CriarBolhas;
import bolhas.PaletaCores;
import fases.EstadoPartida;
import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Tabuleiro {

    private final int numeroLinhas = 24;
    private final int numeroColunas = 26;
    private final Bolha[][] grade = new Bolha[numeroLinhas][numeroColunas];
    private final List<Bolha> bolhasCaindo = new ArrayList<>();
    private final Pontuacao pontuacao = new Pontuacao();

    private double origemX, inicioY, raioPadrao, passoX, passoY;
    private int deslocamentoParidade = 0;

    public void configurarGrade(int larguraTela, int raio, double inicioY) {
        this.raioPadrao = raio;
        this.inicioY = inicioY;
        this.deslocamentoParidade = 0;
        this.passoX = raio * 2;
        this.passoY = Math.sqrt(3) * raio;
        this.origemX = (larguraTela - (numeroColunas * passoX + raio)) / 2.0;
    }

    private double calcularX(int linha, int coluna) {
        return origemX + coluna * passoX + ((linha + deslocamentoParidade) % 2) * raioPadrao;
    }

    private double calcularY(int linha) {
        return inicioY + linha * passoY;
    }

    public void adicionarBolha(int linha, int coluna, Bolha bolha) {
        if (!posicaoValida(linha, coluna) || grade[linha][coluna] != null) {
            throw new IllegalArgumentException("Posição inválida ou já ocupada no tabuleiro.");
        }
        bolha.setX(calcularX(linha, coluna));
        bolha.setY(calcularY(linha));
        bolha.setVelX(0);
        bolha.setVelY(0);
        grade[linha][coluna] = bolha;
    }

    public void soltarBolha(int linha, int coluna) {
        if (posicaoValida(linha, coluna) && grade[linha][coluna] != null) {
            Bolha bolha = grade[linha][coluna];
            grade[linha][coluna] = null;
            bolha.setVelY(2.0);
            bolhasCaindo.add(bolha);
            pontuacao.registrarQueda(1);
            pontuacao.registrarBonus(bolha.getBonusPontos());
        }
    }

    public boolean posicaoValida(int linha, int coluna) {
        return linha >= 0 && linha < numeroLinhas && coluna >= 0 && coluna < numeroColunas;
    }

    public Bolha getBolha(int linha, int coluna) {
        return posicaoValida(linha, coluna) ? grade[linha][coluna] : null;
    }

    public int getNumeroLinhas() { return numeroLinhas; }
    public int getNumeroColunas() { return numeroColunas; }

    public void desenhar(GraphicsContext gc) {
        for (int l = 0; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                if (grade[l][c] != null) grade[l][c].desenhar(gc);
            }
        }
        for (Bolha bolha : bolhasCaindo) {
            bolha.desenhar(gc);
        }
    }

    public void atualizar() {
        // Anima a queda das bolhas desconectadas até saírem da tela
        bolhasCaindo.removeIf(b -> {
            b.setVelY(b.getVelY() + 0.35);
            b.setY(b.getY() + b.getVelY());
            return b.getY() > 650;
        });

        boolean algumaRemovida = false;
        for (int l = 0; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                if (grade[l][c] != null && grade[l][c].isMorta()) {
                    grade[l][c] = null;
                    algumaRemovida = true;
                }
            }
        }

        // Só verifica bolhas sem sustentação após toda a cascata terminar de estourar
        if (algumaRemovida && !temBolhaEstourando()) {
            BuscadorConexoes.removerDesconectadasDoTopo(this);
        }
    }

    private boolean temBolhaEstourando() {
        for (int l = 0; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                if (grade[l][c] != null && grade[l][c].isEstourando()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean encaixarProjetil(Bolha projetil) {
        double centroX = projetil.getX() + projetil.getRaio();
        double centroY = projetil.getY() + projetil.getRaio();

        if (projetil.getY() <= inicioY) {
            int col = encontrarColunaMaisProxima(centroX);
            if (grade[0][col] == null) {
                encaixarNaPosicao(projetil, 0, col);
                return true;
            }
        }

        int[] posAtingida = encontrarCelulaAtingida(projetil, centroX, centroY);
        if (posAtingida == null) return false;

        int[] vizinhoLivre = encontrarVizinhoLivre(posAtingida[0], posAtingida[1], centroX, centroY);
        if (vizinhoLivre == null) return false;

        encaixarNaPosicao(projetil, vizinhoLivre[0], vizinhoLivre[1]);
        return true;
    }

    private int[] encontrarCelulaAtingida(Bolha projetil, double centroX, double centroY) {
        int[] melhorPos = null;
        double menorDist = Double.MAX_VALUE;

        for (int l = 0; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                Bolha b = grade[l][c];
                if (b == null || b.isEstourando()) continue;

                double dist = Math.hypot(centroX - (b.getX() + b.getRaio()), centroY - (b.getY() + b.getRaio()));
                if (dist <= projetil.getRaio() + b.getRaio() && dist < menorDist) {
                    menorDist = dist;
                    melhorPos = new int[]{l, c};
                }
            }
        }
        return melhorPos;
    }

    private int encontrarColunaMaisProxima(double x) {
        int melhorCol = 0;
        double menorDist = Double.MAX_VALUE;
        for (int c = 0; c < numeroColunas; c++) {
            double dist = Math.abs(x - (calcularX(0, c) + raioPadrao));
            if (dist < menorDist) {
                menorDist = dist;
                melhorCol = c;
            }
        }
        return melhorCol;
    }

    private int[] encontrarVizinhoLivre(int linha, int coluna, double centroX, double centroY) {
        int[] melhorPos = null;
        double menorDist = Double.MAX_VALUE;

        for (int[] viz : obterVizinhos(linha, coluna)) {
            int l = viz[0], c = viz[1];
            if (!posicaoValida(l, c) || grade[l][c] != null) continue;

            double dist = Math.hypot((calcularX(l, c) + raioPadrao) - centroX, (calcularY(l) + raioPadrao) - centroY);
            if (dist < menorDist) {
                menorDist = dist;
                melhorPos = new int[]{l, c};
            }
        }
        return melhorPos;
    }

    private void encaixarNaPosicao(Bolha projetil, int linha, int coluna) {
        projetil.setX(calcularX(linha, coluna));
        projetil.setY(calcularY(linha));
        projetil.setVelX(0);
        projetil.setVelY(0);
        grade[linha][coluna] = projetil;

        List<Bolha> grupo = BuscadorConexoes.buscarGrupoMesmaCor(this, linha, coluna);
        if (grupo.size() >= 3) {
            pontuacao.registrarEstouro(grupo.size());
            int atraso = 0;
            for (Bolha b : grupo) {
                b.iniciarEstouro(atraso);
                atraso += 6;
            }
            aplicarEfeitos(grupo);
        }
    }

    private void aplicarEfeitos(List<Bolha> grupo) {
        List<Bolha> fila = new ArrayList<>(grupo);

        for (int i = 0; i < fila.size(); i++) {
            Bolha origem = fila.get(i);
            pontuacao.registrarBonus(origem.getBonusPontos());

            List<Bolha> afetadas = origem.aplicarEfeito(getBolhas(), obterVizinhas(origem));
            for (Bolha afetada : afetadas) {
                if (afetada == null || afetada.isEstourando()) continue;

                afetada.iniciarEstouro(0);
                pontuacao.registrarEstouro(1);
                fila.add(afetada);
            }
        }
    }

    public List<Bolha> obterVizinhas(Bolha bolha) {
        List<Bolha> vizinhas = new ArrayList<>();
        int[] posicao = encontrarPosicao(bolha);
        if (posicao == null) return vizinhas;

        for (int[] vizinho : obterVizinhos(posicao[0], posicao[1])) {
            if (!posicaoValida(vizinho[0], vizinho[1])) continue;
            Bolha encontrada = grade[vizinho[0]][vizinho[1]];
            if (encontrada != null) vizinhas.add(encontrada);
        }
        return vizinhas;
    }

    private int[] encontrarPosicao(Bolha procurada) {
        for (int l = 0; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                if (grade[l][c] == procurada) return new int[]{l, c};
            }
        }
        return null;
    }

    public int getDeslocamentoParidade() {
        return deslocamentoParidade;
    }

    public String[] exportarGrade() {
        String[] linhas = new String[numeroLinhas];
        for (int l = 0; l < numeroLinhas; l++) {
            StringBuilder sb = new StringBuilder(numeroColunas * 2);
            for (int c = 0; c < numeroColunas; c++) {
                Bolha b = grade[l][c];
                if (b == null || b.isEstourando()) {
                    sb.append("..");
                } else {
                    sb.append(b.getCodigoTipo()).append(PaletaCores.codificarCor(b.getCor()));
                }
            }
            linhas[l] = sb.toString();
        }
        return linhas;
    }

    public void restaurarEstado(EstadoPartida estado, int larguraTela, int raio, double inicioY) {
        configurarGrade(larguraTela, raio, inicioY);
        this.deslocamentoParidade = estado.getDeslocamentoParidade();
        this.pontuacao.setPontos(estado.getPontuacao());

        String[] linhas = estado.getLinhasGrade();
        for (int l = 0; l < numeroLinhas && l < linhas.length; l++) {
            String linha = linhas[l];
            for (int c = 0; c < numeroColunas && (c * 2 + 1) < linha.length(); c++) {
                char tipo = linha.charAt(c * 2);
                char corCodigo = linha.charAt(c * 2 + 1);
                if (tipo != '.') {
                    Bolha bolha = CriarBolhas.criarPorCodigo(
                            tipo,
                            PaletaCores.decodificarCor(String.valueOf(corCodigo)),
                            0, 0, raio
                    );
                    adicionarBolha(l, c, bolha);
                }
            }
        }
    }

    public int getPontuacao() {
        return pontuacao.getPontos();
    }

    public int[][] obterVizinhos(int linha, int coluna) {
        int offset = ((linha + deslocamentoParidade) % 2 == 0) ? -1 : 0;
        return new int[][]{
                {linha, coluna - 1}, {linha, coluna + 1},
                {linha - 1, coluna + offset}, {linha - 1, coluna + offset + 1},
                {linha + 1, coluna + offset}, {linha + 1, coluna + offset + 1}
        };
    }

    public boolean descerNovaLinha(double linhaDerrota) {
        for (int l = numeroLinhas - 1; l > 0; l--) {
            for (int c = 0; c < numeroColunas; c++) {
                grade[l][c] = grade[l - 1][c];
            }
        }

        deslocamentoParidade = (deslocamentoParidade + 1) % 2;

        for (int l = 1; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                if (grade[l][c] != null) {
                    grade[l][c].setX(calcularX(l, c));
                    grade[l][c].setY(calcularY(l));
                }
            }
        }

        for (int c = 0; c < numeroColunas; c++) {
            grade[0][c] = null;
            Bolha nova = CriarBolhas.criarAleatoria(0, 0, raioPadrao, 0, 0);
            adicionarBolha(0, c, nova);
        }

        return ultrapassouLinhaDerrota(linhaDerrota);
    }

    public boolean ultrapassouLinhaDerrota(double linhaDerrota) {
        for (int l = 0; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                Bolha b = grade[l][c];
                if (b != null && !b.isEstourando() && (b.getY() + b.getRaio() * 2) >= linhaDerrota) {
                    return true;
                }
            }
        }
        return false;
    }

    public LinkedList<Bolha> getBolhas() {
        LinkedList<Bolha> lista = new LinkedList<>();
        for (int l = 0; l < numeroLinhas; l++) {
            for (int c = 0; c < numeroColunas; c++) {
                if (grade[l][c] != null) lista.add(grade[l][c]);
            }
        }
        return lista;
    }
}