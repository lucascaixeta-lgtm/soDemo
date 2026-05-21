import javax.swing.*;
import java.awt.*;

public class Mapa {

        //  atribui o mapa como privado para que só seja acessado dentro da classe
        private JFrame tela;

        // construtor da classe Mapa, onde é criado a janela e o painel com o mapa de fundo
        public Mapa(){
            // Cria a janela principal
            tela = new JFrame("Painel");
            // Define as configurações da janela
            tela.setExtendedState(JFrame.MAXIMIZED_BOTH); 
            // Remove as bordas e a barra de título da janela
            tela.setUndecorated(true);
            // Define a operação de fechamento da janela
            tela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

            // Cria um painel personalizado para exibir a imagem de fundo
             JPanel painel = new JPanel(){
                private Image bg = new ImageIcon("img/Mapa.jpeg").getImage();

                @Override
                protected void paintComponent(Graphics g) {
                    super.paintComponent(g);
                    if (bg != null) {
                        g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
                    }
                }
             };

            //painel.setBackground(Color.CYAN); // Define a cor de fundo do painel como ciano
            painel.setLayout(new FlowLayout()); // Define o layout do painel como FlowLayout
            painel.setPreferredSize(new Dimension(200, 150)); // Define o tamanho preferido do painel

            tela.add(painel); // Adiciona o painel à janela

        }

        

    public void exibir(){
        tela.setVisible(true); // Exibe a janela
    }

}