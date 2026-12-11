package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class Tabuleiro {

    // Dimensões da grade
    private final int numeroLinhas = 24;
    private final int numeroColunas = 26;

    // Matriz que armazena as bolhas
    private final Bolha[][] grade;

    // Configurações visuais
    private double origemX;
    private double inicioY;
    private double raioPadrao;
    private double passoX;
    private double passoY;

    // Controla a alternância das fileiras hexagonais
    private int deslocamentoParidade = 0;

    public Tabuleiro() {
        grade = new Bolha[numeroLinhas][numeroColunas];
    }

    // Configura o posicionamento das bolhas na tela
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

    // Calcula a posição horizontal de uma célula
    private double calcularX(int linha, int coluna) {

        return origemX
                + coluna * passoX
                + ((linha + deslocamentoParidade) % 2) * raioPadrao;
    }

    // Calcula a posição vertical de uma célula
    private double calcularY(int linha) {
        return inicioY + linha * passoY;
    }

    // Adiciona uma bolha em uma posição específica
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

    // Recupera uma bolha da matriz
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

    // Desenha todas as bolhas
    public void desenhar(GraphicsContext gc) {

        for (int linha = 0; linha < numeroLinhas; linha++) {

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

    // Atualiza as bolhas e remove as que terminaram de estourar
    public void atualizar() {

        boolean algumaBolhaFoiRemovida = false;

        // Remove bolhas que terminaram de estourar
        for (int linha = 0; linha < numeroLinhas; linha++) {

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

        // Verifica bolhas desconectadas do topo
        if (algumaBolhaFoiRemovida) {
            removerBolhasDesconectadasDoTopo();
        }
    }

    // Verifica se o projétil atingiu alguma bolha ou o teto
    public boolean encaixarProjetil(Bolha projetil) {

        double centroX = projetil.getX() + projetil.getRaio();
        double centroY = projetil.getY() + projetil.getRaio();

        // Verifica se o projétil alcançou o teto
        if (projetil.getY() <= inicioY) {

            int melhorColuna = encontrarColunaMaisProxima(centroX);

            if (grade[0][melhorColuna] == null) {
                encaixarNaPosicao(projetil, 0, melhorColuna);
                return true;
            }
        }

        Bolha atingida = null;
        double menorDistancia = Double.MAX_VALUE;

        // Procura a bolha atingida pelo projétil
        for (int linha = 0; linha < numeroLinhas; linha++) {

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

        // Descobre a posição da bolha atingida
        int[] posicaoAtingida = encontrarPosicao(atingida);

        if (posicaoAtingida == null) {
            return false;
        }

        // Procura a célula vazia mais próxima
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

    // Encontra a posição de uma bolha dentro da matriz
    private int[] encontrarPosicao(Bolha bolha) {

        for (int linha = 0; linha < numeroLinhas; linha++) {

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

    // Encontra a coluna mais próxima do centro do projétil
    private int encontrarColunaMaisProxima(double x) {

        int melhorColuna = 0;
        double menorDistancia = Double.MAX_VALUE;

        for (int coluna = 0;
             coluna < numeroColunas;
             coluna++) {

            double centroCelula =
                    calcularX(0, coluna) + raioPadrao;

            double distancia =
                    Math.abs(x - centroCelula);

            if (distancia < menorDistancia) {
                menorDistancia = distancia;
                melhorColuna = coluna;
            }
        }

        return melhorColuna;
    }

    // Encontra o espaço vazio mais próximo da colisão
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

                melhorPosicao = new int[]{
                        novaLinha,
                        novaColuna
                };
            }
        }

        return melhorPosicao;
    }

    // Posiciona o projétil na célula escolhida
    private void encaixarNaPosicao(
            Bolha projetil,
            int linha,
            int coluna) {

        projetil.setX(calcularX(linha, coluna));
        projetil.setY(calcularY(linha));

        projetil.setVelX(0);
        projetil.setVelY(0);

        grade[linha][coluna] = projetil;

        // Procura grupos da mesma cor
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

    // Retorna as seis posições vizinhas de uma célula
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

    // Busca em largura para encontrar bolhas da mesma cor
    private List<Bolha> encontrarGrupoMesmaCor(
            int linhaInicial,
            int colunaInicial) {

        List<Bolha> grupo = new ArrayList<>();

        boolean[][] visitadas =
                new boolean[numeroLinhas][numeroColunas];

        Queue<int[]> fila = new LinkedList<>();

        Bolha origem = grade[linhaInicial][colunaInicial];

        fila.add(new int[]{
                linhaInicial,
                colunaInicial
        });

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

                Bolha candidata =
                        grade[novaLinha][novaColuna];

                if (candidata != null
                        && !candidata.isEstourando()
                        && candidata.getCor().equals(origem.getCor())) {

                    visitadas[novaLinha][novaColuna] = true;

                    fila.add(new int[]{
                            novaLinha,
                            novaColuna
                    });
                }
            }
        }

        return grupo;
    }

    // Remove as bolhas que não estão conectadas ao topo
    private void removerBolhasDesconectadasDoTopo() {

        boolean[][] conectadas =
                new boolean[numeroLinhas][numeroColunas];

        Queue<int[]> fila = new LinkedList<>();

        // Todas as bolhas da primeira linha são pontos de conexão
        for (int coluna = 0;
             coluna < numeroColunas;
             coluna++) {

            Bolha bolha = grade[0][coluna];

            if (bolha != null && !bolha.isEstourando()) {

                conectadas[0][coluna] = true;

                fila.add(new int[]{0, coluna});
            }
        }

        // Percorre todas as bolhas conectadas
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

                Bolha candidata =
                        grade[novaLinha][novaColuna];

                if (candidata != null
                        && !candidata.isEstourando()) {

                    conectadas[novaLinha][novaColuna] = true;

                    fila.add(new int[]{
                            novaLinha,
                            novaColuna
                    });
                }
            }
        }

        // Remove as bolhas que não possuem conexão com o topo
        for (int linha = 0; linha < numeroLinhas; linha++) {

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

    // Retorna uma lista com todas as bolhas existentes
    // Mantém compatibilidade com as outras classes do projeto
    public LinkedList<Bolha> getBolhas() {

        LinkedList<Bolha> lista = new LinkedList<>();

        for (int linha = 0; linha < numeroLinhas; linha++) {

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