import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Pagina de inicio");

        //encera o programa quando a janela for fechada cliando no "X"
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        //retira o topo da tela e a aréa de minimizar, ampliar e fechar
        frame.setUndecorated(true);

        // Define o frame para ocupar toda a tela
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); 

        // -------------------Background-------------------
        JPanel painel = new JPanel() {
            private Image bg = new ImageIcon("img/35043703345142600.jpg").getImage();

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (bg != null) {
                    g.drawImage(bg, 0, 0, getWidth(), getHeight(), this);
                }
            }
        };
        
        // Define o layout do painel para centralizar o botão
        painel.setLayout(new BorderLayout());

        //------------------Botão-------------------
        JButton botao = new JButton("Entrar");

        // Personaliza o botão (opcional)
        // Customização visual do botão
        botao.setForeground(Color.WHITE);          // Deixa o texto branco
        botao.setContentAreaFilled(false);          // Remove o fundo padrão do botão
        botao.setBorderPainted(false);             // Remove a borda padrão do botão
        botao.setFocusPainted(false);              // Remove o quadrado de foco ao clicar
        botao.setFont(new Font("Arial", Font.BOLD, 24)); // Aumenta o texto para dar destaque



        botao.setPreferredSize(new Dimension(150, 50)); // Define um tamanho para o botão
        botao.addActionListener(e -> {
           frame.dispose();
           new Mapa().exibir();
    });

        // Adiciona o botão DENTRO do painel com fundo
        painel.add(botao, BorderLayout.SOUTH);

        // Adiciona apenas o painel principal ao frame
        frame.add(painel);

        frame.setVisible(true); 
    }
}
