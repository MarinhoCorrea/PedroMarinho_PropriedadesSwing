import javax.swing.*;
import java.awt.*;
public class ex5 {
    public static void main(String[] args) {
        // Cria Frame
        JFrame frame = new JFrame("Exercício 5 - JRadioButton e ButtonGroup");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);

        // Cria Painel
        JPanel painel = new JPanel();
        painel.setBackground(Color.PINK);

        // Cria Label
        JLabel label = new JLabel("Escolha seu gênero:");

        // Cria JRadioButtons
        JRadioButton masculino = new JRadioButton("Masculino");
        JRadioButton feminino = new JRadioButton("Feminino");
        JRadioButton outro = new JRadioButton("Outro");

        // Adiciona os JRadioButtons a um ButtonGroup para garantir que apenas um possa ser selecionado por vez
        ButtonGroup group = new ButtonGroup();
        group.add(masculino);
        group.add(feminino);
        group.add(outro);

        // Criação do Jbutton e JLabel que exibe, o gênero selecionado
        JButton button = new JButton("Confirmar");
        button.addActionListener(e -> {
            String generoSelecionado = null;
            if (masculino.isSelected()) {
                generoSelecionado = "Masculino";
            } else if (feminino.isSelected()) {
                generoSelecionado = "Feminino";
            } else if (outro.isSelected()) {
                generoSelecionado = "Outro";
            }
            if (generoSelecionado != null) {
                JLabel resultado = new JLabel("Gênero selecionado: " + generoSelecionado);
                painel.add(resultado);
            } else {
                JLabel resultado = new JLabel("Nenhum gênero selecionado.");
                painel.add(resultado);
            }
            painel.revalidate(); // Atualiza o layout do painel para exibir o novo JLabel
        });

        // Adiciona a Label e os JRadioButtons ao Painel
        painel.add(label);
        painel.add(masculino);
        painel.add(feminino);
        painel.add(outro);
        painel.add(button);

        // Adiciona o Painel ao Frame
        frame.add(painel);

        frame.setVisible(true);
    }
}
