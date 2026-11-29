import javax.swing.*;
import java.awt.*;

public class Estilizacao extends JPanel{
    private Image imagemFundo;

    public Estilizacao(String local){
        imagemFundo = new ImageIcon(local).getImage();
    }
    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);

        g.drawImage(imagemFundo, 0, 0, getWidth(), getHeight(), this);
    }
}
