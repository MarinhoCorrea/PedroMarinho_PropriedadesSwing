import javax.swing.*;
import java.awt.*;
public class ex2 extends JFrame {
    public ex2 () {
        super("Exercício 2 - JTabbedPane");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        // Cria JTabbedPane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Cria Label
        JLabel label = new JLabel("Bem-vindo as Configurações");
        // Adiciona a Label no JTabbedPane
        tabbedPane.addTab("Configurações", label);

        // Cria Painel Perfil
        JPanel painel = new JPanel();
        painel.setBackground(Color.BLUE);
        JLabel Insira = new JLabel("Insira seu nome:");
        JTextField textField = new JTextField(40);
        Icon icon = UIManager.getIcon("OptionPane.informationIcon");
        // Adiciona o JTextField e JLabel no Painel Perfil
        painel.add(Insira);
        painel.add(textField);
        // Adiciona o Painel Perfil no JTabbedPane
        tabbedPane.addTab("Perfil",icon, painel);

        // Cria Painel Ajuda
        JPanel painelAjuda = new JPanel();
        JLabel InsiraText =new JLabel("Esta é a seção de ajuda.\nAqui você pode encontrar informações úteis.");
        JTextArea textArea = new JTextArea(10, 30);
        // Adiciona o JTextArea e JLabel no Painel Ajuda
        painelAjuda.add(InsiraText);
        painelAjuda.add(textArea);
        // Adiciona o Painel Ajuda no JTabbedPane
        tabbedPane.addTab("Ajuda", painelAjuda);

        // Adiciona o tabbedPane na Janela
        add(tabbedPane);

        setVisible(true);
    }

    public static void main(String[] args) {
       javax.swing.SwingUtilities.invokeLater(() -> new ex2());
    }
}