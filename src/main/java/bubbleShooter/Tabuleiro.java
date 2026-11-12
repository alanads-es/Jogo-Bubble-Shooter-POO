
package bubbleShooter;

import javafx.scene.canvas.GraphicsContext;

import java.awt.Graphics2D;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class Tabuleiro {

    private LinkedList<Bolha> bolhas;

    public Tabuleiro() {
        bolhas = new LinkedList<>();
    }

    public void adicionarBolha(Bolha bolha) {
        bolhas.add(bolha);
    }

    public void removerBolha(Bolha bolha) {
        bolhas.remove(bolha);
    }

    public void desenhar(GraphicsContext gc) {
        for (Bolha bolha : bolhas) {
            bolha.desenhar(gc);
        }
    }

    public void atualizar() {
        boolean algumaBolhaEstourou = false;

        for (int i = bolhas.size() - 1; i >= 0; i--) {
            if (bolhas.get(i).isMorta()) {
                bolhas.remove(i);
                algumaBolhaEstourou = true;
            }
        }

        if (algumaBolhaEstourou) {
            removerBolhasDesconectadasDoTopo();
        }
    }

    public boolean encaixarProjetil(Bolha projetil) {

        double centroX = projetil.getX() + projetil.getRaio();
        double centroY = projetil.getY() + projetil.getRaio();

        double menorDistancia = Double.MAX_VALUE;

        double melhorX = 0;
        double melhorY = 0;

        boolean encontrouPosicao = false;

        for (Bolha bolha : bolhas) {

            if (bolha.isEstourando()) continue;

            double bolhaX = bolha.getX() + bolha.getRaio();
            double bolhaY = bolha.getY() + bolha.getRaio();

            double dx = centroX - bolhaX;
            double dy = centroY - bolhaY;

            double distancia = Math.sqrt(dx * dx + dy * dy);

            double distanciaMinima =
                    projetil.getRaio() + bolha.getRaio();

            if (distancia <= distanciaMinima) {

                for (int i = 0; i < 72; i++) {

                    double angulo = 2 * Math.PI * i / 72;

                    double novoCentroX = bolhaX
                            + distanciaMinima * Math.cos(angulo);

                    double novoCentroY = bolhaY
                            + distanciaMinima * Math.sin(angulo);

                    boolean posicaoLivre = true;

                    for (Bolha outra : bolhas) {

                        if (outra.isEstourando()) continue;

                        double outraX = outra.getX() + outra.getRaio();
                        double outraY = outra.getY() + outra.getRaio();

                        double diferencaX = novoCentroX - outraX;
                        double diferencaY = novoCentroY - outraY;

                        double distanciaEntre = Math.sqrt(
                                diferencaX * diferencaX
                                        + diferencaY * diferencaY
                        );

                        double limite =
                                projetil.getRaio() + outra.getRaio();

                        if (distanciaEntre < limite - 0.001) {
                            posicaoLivre = false;
                            break;
                        }
                    }

                    if (posicaoLivre) {

                        double distanciaCandidato = Math.sqrt(
                                Math.pow(novoCentroX - centroX, 2)
                                        + Math.pow(novoCentroY - centroY, 2)
                        );

                        if (distanciaCandidato < menorDistancia) {

                            menorDistancia = distanciaCandidato;

                            melhorX = novoCentroX - projetil.getRaio();
                            melhorY = novoCentroY - projetil.getRaio();

                            encontrouPosicao = true;
                        }
                    }
                }
            }
        }

        if (encontrouPosicao) {

            projetil.setX(melhorX);
            projetil.setY(melhorY);

            projetil.setVelX(0);
            projetil.setVelY(0);

            bolhas.add(projetil);

            List<Bolha> grupo = encontrarGrupoMesmaCor(projetil);

            if (grupo.size() >= 3) {
                int delayCascata = 0;
                for (Bolha b : grupo) {
                    b.iniciarEstouro(delayCascata);
                    delayCascata += 6;
                }
            }

            return true;
        }

        return false;
    }

    private boolean saoVizinhas(Bolha b1, Bolha b2) {

        double centroX1 = b1.getX() + b1.getRaio();
        double centroY1 = b1.getY() + b1.getRaio();

        double centroX2 = b2.getX() + b2.getRaio();
        double centroY2 = b2.getY() + b2.getRaio();

        double dx = centroX2 - centroX1;
        double dy = centroY2 - centroY1;

        double distancia = Math.sqrt(dx * dx + dy * dy);

        double limite = b1.getRaio() + b2.getRaio();

        return distancia <= limite + 0.5;
    }

    public void testarVizinhos() {

        for (int i = 0; i < bolhas.size(); i++) {

            for (int j = i + 1; j < bolhas.size(); j++) {

                Bolha b1 = bolhas.get(i);
                Bolha b2 = bolhas.get(j);
            }
        }
    }

    private boolean mesmaCor(Bolha b1, Bolha b2) {
        return b1.getCor().equals(b2.getCor());
    }

    private List<Bolha> encontrarGrupoMesmaCor(Bolha origem) {

        List<Bolha> grupo = new ArrayList<>();

        Queue<Bolha> fila = new LinkedList<>();

        Set<Bolha> visitadas = new HashSet<>();

        fila.add(origem);
        visitadas.add(origem);

        while (!fila.isEmpty()) {

            Bolha atual = fila.poll();

            grupo.add(atual);

            for (Bolha candidata : bolhas) {

                if (!visitadas.contains(candidata)
                        && saoVizinhas(atual, candidata)
                        && mesmaCor(atual, candidata)) {

                    visitadas.add(candidata);

                    fila.add(candidata);
                }
            }
        }

        return grupo;
    }

    private void removerBolhasDesconectadasDoTopo() {

        Set<Bolha> conectadas = new HashSet<>();

        Queue<Bolha> fila = new LinkedList<>();

        for (Bolha bolha : bolhas) {

            if (bolha.getY() <= 0.5) {

                fila.add(bolha);
                conectadas.add(bolha);
            }
        }

        while (!fila.isEmpty()) {

            Bolha atual = fila.poll();

            for (Bolha candidata : bolhas) {

                if (!conectadas.contains(candidata)
                        && saoVizinhas(atual, candidata)) {

                    conectadas.add(candidata);
                    fila.add(candidata);
                }
            }
        }

        List<Bolha> desconectadas = new ArrayList<>();

        for (Bolha bolha : bolhas) {

            if (!conectadas.contains(bolha)) {
                desconectadas.add(bolha);
            }
        }

        bolhas.removeAll(desconectadas);

    }

    public LinkedList<Bolha> getBolhas() {
        return bolhas;
    }
}
