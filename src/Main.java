import javax.swing.*;

public class Main{
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Funcionalidades partida = new Funcionalidades(false);

            if (partida.iniciarMatriz()) {
                Interface jogo = new Interface(partida);
            } else {
                System.out.println("Erro ao posicionar os navios.");
            }
        });
    }
}
