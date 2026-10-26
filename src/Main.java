import base.Jogo;
import base.Janela;
import bubbleShooter.JogoBubbleShooter;

public class Main {
    public static void main(String[] args) {
        Janela janela = new Janela(new JogoBubbleShooter(), "Bubble Shooter", 800, 600);
        janela.exibir();
    }
}
