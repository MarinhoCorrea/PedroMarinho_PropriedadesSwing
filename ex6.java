import javax.swing.*;
import java.awt.*;
public class ex6 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Exercício 6 - JSplitPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setLayout(new BorderLayout());

        // Cria os dois painéis
        JPanel painelEsquerdo = new JPanel();
        painelEsquerdo.setBackground(Color.RED);
        JPanel painelDireito = new JPanel();
        painelDireito.setBackground(Color.BLUE);


        // Adiciona um JLabel ao painel esquerdo
        JLabel label = new JLabel("Esquerda");
        painelEsquerdo.add(label);

        // Adiciona um JLabel ao painel direito
        JLabel label2 = new JLabel("Direita");
        painelDireito.add(label2);

        // Cria o JSplitPane
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, painelEsquerdo, painelDireito);
        // Define a posição inicial do divisor (dividir a tela em 40% e 60%)
        splitPane.setDividerLocation(160); // O metodo setDividerLocation define a posição inicial do divisor, sendo que 160 é 40% de 400 (largura total do frame)

        // Adiciona o JSplitPane ao frame
        frame.add(splitPane, BorderLayout.CENTER); // Usa BorderLayout para que o JSplitPane ocupe todo o espaço disponível
        frame.setVisible(true);

    }
}
