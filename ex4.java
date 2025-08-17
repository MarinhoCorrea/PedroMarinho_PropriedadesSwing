import javax.swing.*;
import java.awt.*;
public class ex4 {
    public static void main(String[] args) {
        // Cria Frame
        JFrame frame = new JFrame("Exercício 4 - JFormattedTextField");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);

        // Cria Painel
        JPanel painel = new JPanel();
        painel.setBackground(Color.CYAN);

        // Cria Label
        JLabel label = new JLabel("Data de nascimento:");

        // Cria JFormattedTextField com máscara para data, é necessário utilizar try-catch para tratar a exceção ParseException.
        JFormattedTextField formattedTextField = new JFormattedTextField();
        try {
            
            javax.swing.text.MaskFormatter mask = new javax.swing.text.MaskFormatter("##/##/####"); // Define a máscara para o formato de data (dd/MM/yyyy)
            mask.setPlaceholderCharacter('_'); // Define o caractere de espaço reservado
            formattedTextField = new JFormattedTextField(mask);
            formattedTextField.setColumns(7);
        } catch (java.text.ParseException e) {
            e.printStackTrace(); // Trata a exceção, se ocorrer, exibindo o rastreamento do erro
        }

        // Adiciona a Label e o JFormattedTextField ao Painel
        painel.add(label);
        painel.add(formattedTextField);

        // Adiciona o Painel ao Frame
        frame.add(painel);

        frame.setVisible(true);
    }
}
