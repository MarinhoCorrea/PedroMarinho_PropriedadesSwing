import javax.swing.*;
import java.awt.*;
public class ex3 {
    public static void main(String[] args) {
        //cria frame
        JFrame frame = new JFrame("Exercício 3 - JScrollPane");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);
        //cria JTextArea
        JTextArea textArea = new JTextArea(10, 30);
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setBackground(Color.LIGHT_GRAY);
        textArea.setFont(new Font("Arial", Font.PLAIN, 12));
        //cria JScrollPane e adiciona o JTextArea
        JScrollPane scrollPane = new JScrollPane(textArea);
        // O JScrollPane é necessario para adicionar barras de rolagem ao JTextArea conforme o texto excede o tamanho visível.
        //adiciona o JScrollPane ao JFrame
        frame.add(scrollPane);
        frame.setVisible(true);

    }

}
