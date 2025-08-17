import javax.swing.*;
import java.awt.*;
public class ex7 {
    public static void main(String[] args) {
        JFrame frame = new JFrame ("Exercício 7 - JComboBox");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        

        // Cria Painel
        JPanel painel = new JPanel();
        painel.setBackground(Color.LIGHT_GRAY);

        // Cria JComboBox com as opções Brasil, Argentina e Chile, sendo Argentina a opção selecionada por padrão e utilizando um JLabel para exibir o país selecionado e o ItemListener para atualizar o JLabel quando uma nova opção for selecionada.
        String[] paises = {"Brasil", "Argentina", "Chile"};
        JComboBox<String> comboBox = new JComboBox<>(paises);
        comboBox.setSelectedItem("Argentina"); // Define "Argentina" como a opção selecionada por padrão
        JLabel label = new JLabel("País selecionado: Argentina");
        comboBox.addItemListener(e -> {
            if (e.getStateChange() == java.awt.event.ItemEvent.SELECTED) { // Verifica se o item foi selecionado
                String paisSelecionado = (String) e.getItem(); // Obtém o item selecionado
                label.setText("País selecionado: " + paisSelecionado); // Atualiza o texto do JLabel
            }
        });
        painel.add(comboBox);
        painel.add(label);
        frame.add(painel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
