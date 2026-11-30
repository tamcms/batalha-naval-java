import javax.swing.*;
import java.awt.*;

public class TelaCarregamento extends JFrame {
    JProgressBar progresso;
    Timer timer;
    int valor = 0;

    public TelaCarregamento() {
        setTitle("BATALHA NAVAL");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setUndecorated(true);

        Estilizacao fundo = new Estilizacao();
        fundo.setLayout(new GridBagLayout());


        JPanel painelCarregamento = new JPanel();
        painelCarregamento.setLayout(new BoxLayout(painelCarregamento, BoxLayout.Y_AXIS));
        painelCarregamento.setOpaque(false);

        JLabel titulo = new JLabel("BATALHA NAVAL");
        titulo.setFont(new Font("Arial", Font.BOLD, 44));
        titulo.setForeground(Color.WHITE);
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);


        JLabel carregando = new JLabel("CARREGANDO...");
        carregando.setFont(new Font("Arial", Font.BOLD, 20));
        carregando.setForeground(Color.WHITE);
        carregando.setAlignmentX(Component.CENTER_ALIGNMENT);

        progresso = new JProgressBar(0, 100);
        progresso.setPreferredSize(new Dimension(280, 18));
        progresso.setMaximumSize(new Dimension(280, 18));
        progresso.setForeground(new Color(30, 160, 220));
        progresso.setBackground(new Color(15, 45, 80));
        progresso.setBorderPainted(false);
        progresso.setStringPainted(false);

        painelCarregamento.add(titulo);
        painelCarregamento.add(Box.createVerticalStrut(15));
        painelCarregamento.add(carregando);
        painelCarregamento.add(Box.createVerticalStrut(12));
        painelCarregamento.add(progresso);

        GridBagConstraints grid = new GridBagConstraints();
        grid.gridx = 0;
        grid.gridy = 0;
        grid.insets = new Insets(350, 0, 0, 0);

        fundo.add(painelCarregamento, grid);
        setContentPane(fundo);
        setVisible(true);

        // Animação da barra
        timer = new Timer(30, e -> {
            valor += 2;
            progresso.setValue(valor);
            if (valor >= 100) {
                timer.stop();
                dispose();
                new TelaInicial();
            }
        });
        timer.start();
    }
}
