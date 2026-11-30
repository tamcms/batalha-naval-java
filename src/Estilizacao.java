import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class Estilizacao extends JPanel {

    private Image imagemFundo;
    public Estilizacao() {
        URL caminhoImagem = getClass().getResource("/imagens/imagem_fundo.png");

        if(caminhoImagem == null){
            System.out.println("ERRO: imagem de fundo não encontrada!");
        }else{
            imagemFundo = new ImageIcon(caminhoImagem).getImage();
            System.out.println("Imagem de fundo carregada!");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if(imagemFundo != null){
            g.drawImage(imagemFundo,0, 0,getWidth(),getHeight(),this);
        }
    }
}