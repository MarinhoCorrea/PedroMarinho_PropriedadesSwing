import javax.swing.*;
import java.awt.*;
import javax.swing.border.Border;
public class ex1 {
    public static void main(String[] args) {
        // Cria Frame
        JFrame frame = new JFrame("Exercício 1 - JButton e Border");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        // Cria Painel 
        JPanel painel = new JPanel();
        painel.setBackground(Color.GREEN);

        // Cria Borda
        Border borda = BorderFactory.createTitledBorder("Painel de controle");

        // Cria Botão
        JButton button = new JButton("Clique aqui");
        button.setBackground(Color.YELLOW);

        // Adiciona Borda ao Painel
        painel.setBorder(borda);

        // Adiciona Botão ao Painel 
        painel.add(button);

        // Adiciona Painel ao Frame
        frame.add(painel);

        frame.setVisible(true);
    }
}