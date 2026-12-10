package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Tabuleiro {

    private final int numeroLinhas = 24;
    private final int numeroColunas = 26;

    private final Bolha[][] grade;

    private double origemX;
    private double inicioY;
    private double raioPadrao;
    private double passoX;
    private double passoY;

    private int deslocamentoParidade = 0;

    // Dados do desenho original da fase.
    private String[] desenhoCompleto;
    private int colunaInicial;

    // Controle das três etapas de entrada.
    private int descidasProgressivas = 0;

    public Tabuleiro() {
        grade = new Bolha[numeroLinhas][numeroColunas];
    }

    public void configurarGrade(
            int larguraTela,
            int raio,
            double inicioY) {

        this.raioPadrao = raio;
        this.inicioY = inicioY;

        deslocamentoParidade = 0;

        passoX = raio * 2;
        passoY = Math.sqrt(3) * raio;

        double larguraDesenho = numeroColunas * passoX + raio;

        origemX = (larguraTela - larguraDesenho) / 2.0;
    }

    private double calcularX(int linha, int coluna) {
        return origemX
                + coluna * passoX
                + ((linha + deslocamentoParidade) % 2) * raioPadrao;
    }

    private double calcularY(int linha) {
        return inicioY + linha * passoY;
    }

    public void adicionarBolha(
            int linha,
            int coluna,
            Bolha bolha) {

        if (!posicaoValida(linha, coluna)) {
            throw new IllegalArgumentException(
                    "Posição inválida no tabuleiro."
            );
        }

        if (grade[linha][coluna] != null) {
            throw new IllegalArgumentException(
                    "Essa posição já está ocupada."
            );
        }

        bolha.setX(calcularX(linha, coluna));
        bolha.setY(calcularY(linha));
        bolha.setVelX(0);
        bolha.setVelY(0);

        grade[linha][coluna] = bolha;
    }

    private boolean posicaoValida(int linha, int coluna) {
        return linha >= 0
                && linha < numeroLinhas
                && coluna >= 0
                && coluna < numeroColunas;
    }

    public Bolha getBolha(int linha, int coluna) {
        if (!posicaoValida(linha, coluna)) {
            return null;
        }

        return grade[linha][coluna];
    }

    public int getNumeroLinhas() {
        return numeroLinhas;
    }

    public int getNumeroColunas() {
        return numeroColunas;
    }

    // configuração do desenho para ser exibido
    public void configurarDesenhoProgressivo(
            String[] desenho,
            int larguraTela,
            int raio,
            double inicioY) {

        configurarGrade(larguraTela, raio, inicioY);

        desenhoCompleto = desenho.clone();
        descidasProgressivas = 0;

        int larguraDesenho = 0;

        for (String linha : desenhoCompleto) {
            larguraDesenho = Math.max(
                    larguraDesenho,
                    linha.length()
            );
        }

        colunaInicial =
                (numeroColunas - larguraDesenho) / 2;

        //divide o desenho

        int limiteInicial = limiteEtapa(3);

        int linhaDestino = 0;

        for (int i = limiteInicial;
             i < desenhoCompleto.length;
             i++) {

            adicionarLinhaDoDesenho(
                    desenhoCompleto[i],
                    linhaDestino
            );

            linhaDestino++;
        }
    }

    private int limiteEtapa(int etapa) {
        return (desenhoCompleto.length * etapa) / 4;
    }

    private void adicionarLinhaDoDesenho(
            String desenho,
            int linhaDestino) {

        if (linhaDestino < 0 || linhaDestino >= numeroLinhas) {
            return;
        }

        for (int coluna = 0;
             coluna < desenho.length();
             coluna++) {

            if (desenho.charAt(coluna) == '1') {

                int colunaDestino = coluna + colunaInicial;

                if (!posicaoValida(linhaDestino, colunaDestino)) {
                    continue;
                }

                if (grade[linhaDestino][colunaDestino] != null) {
                    continue;
                }

                Bolha bolha = new Bolha(
                        0,
                        0,
                        (int) raioPadrao,
                        0,
                        0
                );

                bolha.setCor(PaletaCores.sortearCor());

                adicionarBolha(
                        linhaDestino,
                        colunaDestino,
                        bolha
                );
            }
        }
    }

    //descida
    public boolean descerBolhas() {

        if (desenhoCompleto == null
                || descidasProgressivas >= 3) {
            return false;
        }

        // descobre qual parte do desenho entra

        int limiteSuperior =
                limiteEtapa(2 - descidasProgressivas);

        int limiteInferior =
                limiteEtapa(3 - descidasProgressivas);

        int quantidadeLinhasNovas =
                limiteInferior - limiteSuperior;

        if (quantidadeLinhasNovas <= 0) {
            return false;
        }

        // Verifica se há espaço para deslocar a formação.
        for (int linha = numeroLinhas - quantidadeLinhasNovas;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                if (grade[linha][coluna] != null) {
                    return false;
                }
            }
        }

        // Desloca as bolhas existentes para baixo.
        for (int linha = numeroLinhas - 1;
             linha >= quantidadeLinhasNovas;
             linha--) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                grade[linha][coluna] =
                        grade[linha - quantidadeLinhasNovas][coluna];
            }
        }

        // Libera as linhas superiores.
        for (int linha = 0;
             linha < quantidadeLinhasNovas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                grade[linha][coluna] = null;
            }
        }

        // Atualiza a paridade da grade hexagonal.
        deslocamentoParidade =
                (deslocamentoParidade + quantidadeLinhasNovas) % 2;

        // Atualiza a posição visual das bolhas existentes.
        atualizarPosicoes();

        // Insere as novas linhas do desenho original.
        int linhaDestino = 0;

        for (int i = limiteSuperior;
             i < limiteInferior;
             i++) {

            adicionarLinhaDoDesenho(
                    desenhoCompleto[i],
                    linhaDestino
            );

            linhaDestino++;
        }

        descidasProgressivas++;

        return true;
    }

    private void atualizarPosicoes() {

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null) {

                    bolha.setX(calcularX(linha, coluna));
                    bolha.setY(calcularY(linha));

                    bolha.setVelX(0);
                    bolha.setVelY(0);
                }
            }
        }
    }

    public int getDescidasProgressivas() {
        return descidasProgressivas;
    }

    //desenho e atualização
    public void desenhar(GraphicsContext gc) {

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null) {
                    bolha.desenhar(gc);
                }
            }
        }
    }

    public void atualizar() {

        boolean algumaBolhaFoiRemovida = false;

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null && bolha.isMorta()) {
                    grade[linha][coluna] = null;
                    algumaBolhaFoiRemovida = true;
                }
            }
        }

        if (algumaBolhaFoiRemovida) {
            removerBolhasDesconectadasDoTopo();
        }
    }

    //encaixe do projetil
    public boolean encaixarProjetil(Bolha projetil) {

        double centroX = projetil.getX() + projetil.getRaio();
        double centroY = projetil.getY() + projetil.getRaio();

        // O teto não encaixa o projétil.
        if (projetil.getY() <= inicioY) {
            return false;
        }

        Bolha atingida = null;
        double menorDistancia = Double.MAX_VALUE;

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha == null || bolha.isEstourando()) {
                    continue;
                }

                double bolhaX = bolha.getX() + bolha.getRaio();
                double bolhaY = bolha.getY() + bolha.getRaio();

                double dx = centroX - bolhaX;
                double dy = centroY - bolhaY;

                double distancia = Math.hypot(dx, dy);

                double limite =
                        projetil.getRaio() + bolha.getRaio();

                if (distancia <= limite
                        && distancia < menorDistancia) {

                    menorDistancia = distancia;
                    atingida = bolha;
                }
            }
        }

        if (atingida == null) {
            return false;
        }

        int[] posicaoAtingida = encontrarPosicao(atingida);

        if (posicaoAtingida == null) {
            return false;
        }

        int[] melhorPosicao = encontrarVizinhoLivre(
                posicaoAtingida[0],
                posicaoAtingida[1],
                centroX,
                centroY
        );

        if (melhorPosicao == null) {
            return false;
        }

        encaixarNaPosicao(
                projetil,
                melhorPosicao[0],
                melhorPosicao[1]
        );

        return true;
    }

    private int[] encontrarPosicao(Bolha bolha) {

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                if (grade[linha][coluna] == bolha) {
                    return new int[]{linha, coluna};
                }
            }
        }

        return null;
    }

    private int[] encontrarVizinhoLivre(
            int linha,
            int coluna,
            double centroX,
            double centroY) {

        int[][] vizinhos = obterVizinhos(linha, coluna);

        int[] melhorPosicao = null;
        double menorDistancia = Double.MAX_VALUE;

        for (int[] vizinho : vizinhos) {

            int novaLinha = vizinho[0];
            int novaColuna = vizinho[1];

            if (!posicaoValida(novaLinha, novaColuna)) {
                continue;
            }

            if (grade[novaLinha][novaColuna] != null) {
                continue;
            }

            double novoX =
                    calcularX(novaLinha, novaColuna) + raioPadrao;

            double novoY =
                    calcularY(novaLinha) + raioPadrao;

            double distancia = Math.hypot(
                    novoX - centroX,
                    novoY - centroY
            );

            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                melhorPosicao = new int[]{novaLinha, novaColuna};
            }
        }

        return melhorPosicao;
    }

    private void encaixarNaPosicao(
            Bolha projetil,
            int linha,
            int coluna) {

        projetil.setX(calcularX(linha, coluna));
        projetil.setY(calcularY(linha));

        projetil.setVelX(0);
        projetil.setVelY(0);

        grade[linha][coluna] = projetil;

        List<Bolha> grupo =
                encontrarGrupoMesmaCor(linha, coluna);

        if (grupo.size() >= 3) {

            int atrasoCascata = 0;

            for (Bolha bolha : grupo) {
                bolha.iniciarEstouro(atrasoCascata);
                atrasoCascata += 6;
            }
        }
    }

    //vizinhos e combinações
    private int[][] obterVizinhos(int linha, int coluna) {

        if ((linha + deslocamentoParidade) % 2 == 0) {

            return new int[][]{
                    {linha, coluna - 1},
                    {linha, coluna + 1},
                    {linha - 1, coluna - 1},
                    {linha - 1, coluna},
                    {linha + 1, coluna - 1},
                    {linha + 1, coluna}
            };

        } else {

            return new int[][]{
                    {linha, coluna - 1},
                    {linha, coluna + 1},
                    {linha - 1, coluna},
                    {linha - 1, coluna + 1},
                    {linha + 1, coluna},
                    {linha + 1, coluna + 1}
            };
        }
    }

    private List<Bolha> encontrarGrupoMesmaCor(
            int linhaInicial,
            int colunaInicial) {

        List<Bolha> grupo = new ArrayList<>();

        boolean[][] visitadas =
                new boolean[numeroLinhas][numeroColunas];

        Queue<int[]> fila = new LinkedList<>();

        Bolha origem = grade[linhaInicial][colunaInicial];

        fila.add(new int[]{linhaInicial, colunaInicial});
        visitadas[linhaInicial][colunaInicial] = true;

        while (!fila.isEmpty()) {

            int[] posicao = fila.poll();

            int linha = posicao[0];
            int coluna = posicao[1];

            Bolha atual = grade[linha][coluna];

            if (atual == null || atual.isEstourando()) {
                continue;
            }

            grupo.add(atual);

            for (int[] vizinho : obterVizinhos(linha, coluna)) {

                int novaLinha = vizinho[0];
                int novaColuna = vizinho[1];

                if (!posicaoValida(novaLinha, novaColuna)) {
                    continue;
                }

                if (visitadas[novaLinha][novaColuna]) {
                    continue;
                }

                Bolha candidata = grade[novaLinha][novaColuna];

                if (candidata != null
                        && !candidata.isEstourando()
                        && candidata.getCor().equals(origem.getCor())) {

                    visitadas[novaLinha][novaColuna] = true;

                    fila.add(new int[]{novaLinha, novaColuna});
                }
            }
        }

        return grupo;
    }

    //remoção de bolhas desconectadas
    private void removerBolhasDesconectadasDoTopo() {

        boolean[][] conectadas =
                new boolean[numeroLinhas][numeroColunas];

        Queue<int[]> fila = new LinkedList<>();

        int primeiraLinhaOcupada = -1;

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null && !bolha.isEstourando()) {
                    primeiraLinhaOcupada = linha;
                    break;
                }
            }

            if (primeiraLinhaOcupada != -1) {
                break;
            }
        }

        if (primeiraLinhaOcupada == -1) {
            return;
        }

        for (int coluna = 0;
             coluna < numeroColunas;
             coluna++) {

            Bolha bolha = grade[primeiraLinhaOcupada][coluna];

            if (bolha != null && !bolha.isEstourando()) {

                conectadas[primeiraLinhaOcupada][coluna] = true;

                fila.add(new int[]{primeiraLinhaOcupada, coluna});
            }
        }

        while (!fila.isEmpty()) {

            int[] posicao = fila.poll();

            int linha = posicao[0];
            int coluna = posicao[1];

            for (int[] vizinho : obterVizinhos(linha, coluna)) {

                int novaLinha = vizinho[0];
                int novaColuna = vizinho[1];

                if (!posicaoValida(novaLinha, novaColuna)) {
                    continue;
                }

                if (conectadas[novaLinha][novaColuna]) {
                    continue;
                }

                Bolha candidata = grade[novaLinha][novaColuna];

                if (candidata != null && !candidata.isEstourando()) {

                    conectadas[novaLinha][novaColuna] = true;

                    fila.add(new int[]{novaLinha, novaColuna});
                }
            }
        }

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null
                        && !bolha.isEstourando()
                        && !conectadas[linha][coluna]) {

                    grade[linha][coluna] = null;
                }
            }
        }
    }

    //lista de bolhas
    public LinkedList<Bolha> getBolhas() {

        LinkedList<Bolha> lista = new LinkedList<>();

        for (int linha = 0;
             linha < numeroLinhas;
             linha++) {

            for (int coluna = 0;
                 coluna < numeroColunas;
                 coluna++) {

                Bolha bolha = grade[linha][coluna];

                if (bolha != null) {
                    lista.add(bolha);
                }
            }
        }

        return lista;
    }
}