import javax.swing.*;
import java.awt.*;


public class Interface extends JFrame{

    JPanel painelPrincipal;
    JPanel painelInformacoes;
    JPanel painelMatriz;
    JPanel painelInferior;
    JPanel painelCentral;


    JButton[][] casas;

    public Interface() {
        setTitle("BATALHA NAVAL");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        painelPrincipal = new Estilizacao("src/imagens/imagem_fundo.png");
        painelPrincipal.setLayout(new BorderLayout());

        painelInformacoes = new JPanel();
        painelMatriz = new JPanel();
        painelInferior = new JPanel();
        painelCentral = new JPanel(new GridBagLayout());

        painelInformacoes.setOpaque(false);
        painelMatriz.setOpaque(false);
        painelInferior.setOpaque(false);
        painelCentral.setOpaque(false);

        painelCentral.add(painelMatriz);
        painelPrincipal.add(painelInformacoes, BorderLayout.NORTH);
        painelPrincipal.add(painelCentral, BorderLayout.CENTER);
        painelPrincipal.add(painelInferior, BorderLayout.SOUTH);

        add(painelPrincipal);
        setVisible(true);
        criarMatriz(6);

    }
    public void criarMatriz(int tamanho){
        painelMatriz.removeAll();
        painelMatriz.setLayout(new GridLayout(tamanho, tamanho, 5, 5));
        painelMatriz.setPreferredSize(new Dimension(450,450));

        casas = new JButton[tamanho][tamanho];
        for (int linha = 0; linha < tamanho; linha++) {
            for (int coluna = 0; coluna < tamanho; coluna++) {
                JButton casa = new JButton();

                casa.setBackground(new Color(30, 64, 120));
                casa.setFocusPainted(false);

                casas[linha][coluna] = casa;
                painelMatriz.add(casa);
            }
        }
        painelMatriz.revalidate();
        painelMatriz.repaint();
    }
    public static void main(String[] args) {
        new Interface();
    }
}
