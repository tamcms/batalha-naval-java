import javax.swing.*;
import java.awt.*;

public class TelaInicial extends JFrame{
    JLabel fundo;
    JButton jogar;
    JButton config;
    JButton sair;

    public TelaInicial(){
        setTitle("BATALHA NAVAL");
        setSize(700,620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        ImageIcon imagem = new ImageIcon(getClass().getResource("/imagens/telaInicial.png"));
        Image tam = imagem.getImage().getScaledInstance(900,600, Image.SCALE_SMOOTH);

        fundo = new JLabel(new ImageIcon(tam));
        fundo.setLayout(new GridBagLayout());

        jogar = new JButton("JOGAR");
        config = new JButton("CONFIGURAÇÕES");
        sair = new JButton("SAIR");

        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new GridLayout(3, 1, 10, 15));
        painelBotoes.setOpaque(false);

        painelBotoes.add(jogar);
        painelBotoes.add(config);
        painelBotoes.add(sair);

        GridBagConstraints grid = new GridBagConstraints();
        grid.gridx = 0;
        grid.gridy = 0;
        grid.anchor = GridBagConstraints.CENTER;
        grid.insets = new Insets(320, 0,0,0);
        fundo.add(painelBotoes, grid);

        Font fonte = new Font("Arial", Font.BOLD, 18);
        jogar.setFont(fonte);
        config.setFont(fonte);
        sair.setFont(fonte);

        jogar.setPreferredSize(new Dimension(220,50));
        config.setPreferredSize(new Dimension(220, 50));
        sair.setPreferredSize(new Dimension(220, 50));

        jogar.setBackground(new Color(15,45,80));
        config.setBackground(new Color(15,45,80));
        sair.setBackground(new Color(15,45,80));

        jogar.setForeground(Color.WHITE);
        config.setForeground(Color.WHITE);
        sair.setForeground(Color.WHITE);

        add(fundo);
        setVisible(true);


        jogar.addActionListener(e -> {
            dificuldade();
        });

        config.addActionListener(e -> {
            JDialog janelaRegras = new JDialog(this, "REGRAS DO JOGO", true);
            janelaRegras.setSize(650, 650);
            janelaRegras.setLocationRelativeTo(this);
            janelaRegras.setLayout(new BorderLayout());
            janelaRegras.getContentPane().setBackground(new Color(8, 25, 48));

            JEditorPane areaTexto = new JEditorPane();
            areaTexto.setContentType("text/html");
            areaTexto.setEditable(false);
            areaTexto.setBackground(new Color(8, 25, 48));

            areaTexto.setText("""
            <html>
            <body style='font-family: Arial; color: white; padding: 15px;'>
            
            <h1 style='color: #FFD54F; text-align: center;'>REGRAS DO JOGO</h1>
                    
            <h2 style='color: #4FC3F7; margin-bottom: 3px;'>OBJETIVO</h2>
            <p style='margin-top: 0px;'>Encontre todas as embarcações antes de acabar seus tiros.</p>
        
            <h2 style='color: #4FC3F7; margin-bottom: 3px;'>PONTUAÇÃO</h2>
            <p style='margin-top: 0px;'>Cada acerto vale <b>10 pontos</b>.</p>
        
            <h2 style='color: #4FC3F7;margin-bottom: 3px;'>NÍVEIS DE DIFICULDADE</h2>
        
            <h3 style='color: #FFD54F; margin-bottom: 3px;'>FÁCIL</h3>
            <p style='margin-top: 0px;'>
            • Tabuleiro de 6 × 6 casas.<br>
            • 4 submarinos, 2 destroieres, 1 cruzador, 1 encouraçado e 1 porta-aviões.<br>
            • Total de 30 tiros.
            </p>
        
            <h3 style='color: #FF8A65;margin-bottom: 3px;'>DIFÍCIL</h3>
            <p style='margin-top: 0px;'>
            • Tabuleiro de 8 × 8 casas.<br>
            • 6 submarinos, 2 destroieres, 2 cruzadores,2 encouraçados e 1 porta-aviões.<br>
            • Total de 40 tiros.
            </p>
        
            <h2 style='color: #4FC3F7;margin-bottom: 3px;'>COMO JOGAR</h2>
            <p style='margin-top: 0px;'>
            <b>1.</b> Escolha uma casa do tabuleiro para realizar seu tiro.<br>
            <b>2.</b> Cada casa só pode ser selecionada uma vez.<br>
            <b>3.</b> Se acertar uma embarcação, será exibida uma mensagem informando o acerto e o tipo de embarcação atingida.<br>
            <b>4.</b> Se atingir uma casa livre, será exibida a mensagem "Água!".<br>
            <b>5.</b> Uma imagem será exibida na posição selecionada, indicando o resultado do tiro.<br>
            <b>6.</b> A cada tentativa, a quantidade de tiros restantes será atualizada.
            </p>        
            </body>
            </html>
            """);

            areaTexto.setBackground(new Color(8, 25, 48));
            areaTexto.setEditable(false);
            areaTexto.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

            JButton voltarRegras = new JButton("VOLTAR");
            voltarRegras.setFont(new Font("Arial", Font.BOLD, 15));
            voltarRegras.setBackground(new Color(15, 45, 80));
            voltarRegras.setForeground(Color.WHITE);
            voltarRegras.setFocusPainted(false);

            JPanel painelInferiorRegras = new JPanel();
            painelInferiorRegras.setOpaque(false);
            painelInferiorRegras.add(voltarRegras);

            janelaRegras.add(areaTexto, BorderLayout.NORTH);
            janelaRegras.add(painelInferiorRegras, BorderLayout.SOUTH);

            voltarRegras.addActionListener(ev -> janelaRegras.dispose());

            janelaRegras.setVisible(true);
        });
        sair.addActionListener(e -> {
            System.exit(0);
        });
    }
    /*Tela de escolha de dificuldade*/
    public void dificuldade() {
        JDialog dialog = new JDialog(this, "NOVA PARTIDA", true);
        dialog.setSize(450, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());
        dialog.getContentPane().setBackground(new Color(8, 25, 48));

        JLabel titulo = new JLabel("ESCOLHA A DIFICULDADE", SwingConstants.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 20));
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(25, 10, 25, 10));

        JButton facil = criarBotao("FÁCIL",new Color(37, 99, 166),new Color(59, 130, 210));
        JButton dificil = criarBotao("DIFÍCIL",new Color(37, 99, 166),new Color(59, 130, 210));
        JButton voltar = criarBotao("VOLTAR",new Color(24, 59, 92),new Color(45, 85, 125));

        Font fonteBotoes = new Font("Arial", Font.BOLD, 18);
        facil.setFont(fonteBotoes);
        dificil.setFont(fonteBotoes);
        facil.setBackground(new Color(15, 45, 80));
        dificil.setBackground(new Color(15, 45, 80));
        facil.setForeground(Color.WHITE);
        dificil.setForeground(Color.WHITE);
        facil.setFocusPainted(false);
        dificil.setFocusPainted(false);

        JPanel painelBotoes = new JPanel(new GridLayout(2, 1, 10, 10));
        painelBotoes.add(facil);
        painelBotoes.add(dificil);

        facil.setPreferredSize(new Dimension(130, 40));
        dificil.setPreferredSize(new Dimension(130, 40));
        voltar.setPreferredSize(new Dimension(100, 35));
        painelBotoes.setLayout(new GridLayout(1, 2, 15, 15));

        JPanel painelInferior = new JPanel();
        painelInferior.add(voltar);
        voltar.setFont(new Font("Arial", Font.BOLD, 14));
        voltar.setBackground(new Color(30, 60, 90));
        voltar.setForeground(Color.WHITE);
        voltar.setFocusPainted(false);

        painelBotoes.setBackground(new Color(8, 25, 48));
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        painelInferior.setBackground(new Color(8, 25, 48));

        dialog.add(titulo, BorderLayout.NORTH);
        dialog.add(painelBotoes, BorderLayout.CENTER);
        dialog.add(painelInferior, BorderLayout.SOUTH);

        facil.addActionListener(e -> {
            iniciarJogo(false, dialog);
        });

        dificil.addActionListener(e -> {
            iniciarJogo(true, dialog);
        });

        voltar.addActionListener(e -> {
            dialog.dispose();
        });

        dialog.setVisible(true);
    }
    public void iniciarJogo(boolean dificil, JDialog dialog) {

        Funcionalidades partida = new Funcionalidades(dificil);

        if (partida.iniciarMatriz()){
            dialog.dispose();
            dispose();
            new Interface(partida);
        } else {
            JOptionPane.showMessageDialog(
                    dialog,
                    "Erro ao posicionar os navios. Tente novamente."
            );
        }
    }
    public JButton criarBotao(String texto, Color cor, Color corHover) {

        JButton botao = new JButton(texto);
        botao.setFont(new Font("Arial", Font.BOLD, 14));
        botao.setForeground(Color.WHITE);
        botao.setBackground(cor);

        botao.setFocusPainted(false);
        botao.setBorderPainted(false);
        botao.setOpaque(true);

        botao.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botao.setBorder(BorderFactory.createEmptyBorder(12, 15, 12, 15));
        botao.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                botao.setBackground(corHover);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                botao.setBackground(cor);
            }
        });

        return botao;
    }

}
