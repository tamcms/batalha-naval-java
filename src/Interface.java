import javax.swing.*;
import java.awt.*;


public class Interface extends JFrame{

    Funcionalidades partida;

    JPanel painelPrincipal;
    JPanel painelInformacoes;
    JPanel painelMatriz;
    JPanel painelInferior;
    JPanel painelCentral;
    JLabel labelTiros;
    JLabel labelPontos;
    JLabel labelAcertos;

    JButton[][] casas;
    ImageIcon imgAgua;
    ImageIcon imgSubmarino;
    ImageIcon imgDestroier;
    ImageIcon imgCruzador;
    ImageIcon imgEncouracado;
    ImageIcon imgPortaAvioes;
    ImageIcon imgFrota;

    public Interface(Funcionalidades partida) {
        this.partida = partida;
        imgAgua = carregarImagem("/imagens/agua.png");
        imgSubmarino = carregarImagem("/imagens/submarino.png");
        imgDestroier = carregarImagem("/imagens/destroier.png");
        imgCruzador = carregarImagem("/imagens/cruzador.png");
        imgEncouracado = carregarImagem("/imagens/encouracado.png");
        imgPortaAvioes = carregarImagem("/imagens/portaAvioes.png");
        imgFrota = new ImageIcon(getClass().getResource("/imagens/frota.png"));

        setTitle("BATALHA NAVAL");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        painelPrincipal = new Estilizacao();
        painelPrincipal.setLayout(new BorderLayout());

        painelInformacoes = new JPanel();
        painelMatriz = new JPanel();
        painelInferior = new JPanel();
        painelCentral = new JPanel(new GridBagLayout());

        painelInformacoes.setLayout(new GridLayout(1, 4, 10, 5));
        painelInformacoes.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        labelTiros = new JLabel();
        labelPontos = new JLabel();
        labelAcertos = new JLabel();

        painelInformacoes.add(labelTiros);
        painelInformacoes.add(labelPontos);
        painelInformacoes.add(labelAcertos);

        painelInformacoes.setOpaque(false);
        painelMatriz.setOpaque(false);
        painelInferior.setOpaque(false);
        painelCentral.setOpaque(false);

        labelTiros.setForeground(Color.WHITE);
        labelPontos.setForeground(Color.WHITE);
        labelAcertos.setForeground(Color.WHITE);
        Font fonte = new Font("Arial", Font.BOLD, 15);
        labelTiros.setFont(fonte);
        labelPontos.setFont(fonte);
        labelAcertos.setFont(fonte);

        labelTiros.setHorizontalAlignment(SwingConstants.CENTER);
        labelPontos.setHorizontalAlignment(SwingConstants.CENTER);
        labelAcertos.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel labelFrota = new JLabel();
        Image imagem = imgFrota.getImage().getScaledInstance(350, 300, Image.SCALE_SMOOTH);
        labelFrota.setIcon(new ImageIcon(imagem));
        JPanel painelFrota = new JPanel();
        painelFrota.setOpaque(false);
        painelFrota.add(labelFrota);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.anchor = GridBagConstraints.CENTER;

        gbc.gridx = 0;
        painelCentral.add(painelMatriz, gbc);

        gbc.gridx = 1;
        painelCentral.add(painelFrota, gbc);
        painelPrincipal.add(painelInformacoes, BorderLayout.NORTH);
        painelPrincipal.add(painelCentral, BorderLayout.CENTER);
        painelPrincipal.add(painelInferior, BorderLayout.SOUTH);


        add(painelPrincipal);
        criarMatriz(partida.tamanho);
        atualizarInformacoes();
        setVisible(true);

    }
    public void atualizarInformacoes() {
        labelTiros.setText("Tiros: " + partida.obterTirosRestantes());
        labelPontos.setText("Pontos: " + partida.obterPontuacao());
        labelAcertos.setText("Acertos: " + partida.obterAcertos());
    }

    public ImageIcon carregarImagem(String caminho) {
        java.net.URL url = getClass().getResource(caminho);

        if(url == null){
            System.out.print("ERRO: Imagem não encontrada: " + caminho);
            return null;
        }
        System.out.print("Imagem carregada: " + caminho);
        ImageIcon imagem = new ImageIcon(url);
        Image redimensionada = imagem.getImage().getScaledInstance(55, 55, Image.SCALE_SMOOTH);
        return new ImageIcon(redimensionada);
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
                casa.setBorderPainted(false);

                casas[linha][coluna] = casa;

                final int l = linha;
                final int c  = coluna;
                casa.addActionListener(e -> {
                    if (partida.vitoria() || partida.derrota()) {
                        return;
                    }
                    if (casa.getClientProperty("jogada") != null) {
                        return;
                    }
                    casa.putClientProperty("jogada", true);

                    int tamanhoNavio = partida.obterTamanhoNavio(l, c);
                    ResultadoTiro resultado = partida.atirar(l, c);

                    atualizarCasa(casa, resultado, tamanhoNavio);
                    atualizarInformacoes();

                    if (partida.vitoria()) {
                        desativarMatriz();
                        JOptionPane.showMessageDialog(this, "Parabéns! Você venceu!");
                    } else if (partida.derrota()) {
                        desativarMatriz();
                        JOptionPane.showMessageDialog(this, "Fim de jogo! Você perdeu!");
                    }
                });
                painelMatriz.add(casa);
                casa.setRolloverEnabled(false);
            }
        }
        painelMatriz.revalidate();
        painelMatriz.repaint();

    }
    public void atualizarCasa(JButton casa, ResultadoTiro resultado, int tamanhoNavio) {
        switch (resultado) {
            case AGUA:
                casa.setIcon(imgAgua);
                break;

            case ACERTO:
                casa.setIcon(imagemNavio(tamanhoNavio));
                break;

            case INVALIDO:
                return;
        }
        switch (resultado) {
            case AGUA:
                casa.setText("<html>ÁGUA<</html>");
                break;

            case ACERTO:
                casa.setText("<html>ACERTOU!</html>");
                break;

            case INVALIDO:
                return;
        }
        casa.setHorizontalTextPosition(SwingConstants.CENTER);
        casa.setVerticalTextPosition(SwingConstants.CENTER);
        casa.setForeground(Color.YELLOW);
        casa.setFont(new Font("Arial", Font.BOLD, 10));

        casa.setDisabledIcon(casa.getIcon());
        casa.setEnabled(true);
        casa.setFocusable(false);
        casa.revalidate();
        casa.repaint();
        Timer temporizador = new Timer(1200, e -> {
            casa.setText("");
        });
        temporizador.setRepeats(false);
        temporizador.start();
    }

    public ImageIcon imagemNavio(int tamanhoNavio){

        switch(tamanhoNavio){
            case 1:
                return imgSubmarino;
            case 2:
                return imgDestroier;
            case 3:
                return imgCruzador;
            case 4:
                return imgEncouracado;
            case 5:
                return imgPortaAvioes;
            default:
                return null;
        }
    }
    public void desativarMatriz() {
        for (int linha = 0; linha < casas.length; linha++) {
            for (int coluna = 0; coluna < casas[linha].length; coluna++) {
                casas[linha][coluna].setEnabled(false);
            }
        }
    }
}
