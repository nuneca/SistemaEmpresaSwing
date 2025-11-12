package empresa;

import javax.swing.*;
import javax.swing.SwingUtilities;
import java.awt.*;

public class EmpresaGUI extends JFrame {
    private Empresa empresa;
    private JTextArea areaTexto;

    public EmpresaGUI() {
        super("Sistema Empresa - Associação, Composição e Dependência");
        empresa = new Empresa();

        setLayout(new BorderLayout());
        setSize(600, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        areaTexto = new JTextArea();
        areaTexto.setEditable(false);
        JScrollPane scroll = new JScrollPane(areaTexto);
        add(scroll, BorderLayout.CENTER);

        JPanel painelBotoes = new JPanel(new GridLayout(3, 2, 10, 10));

        JButton btnAddCliente = new JButton("Adicionar Cliente");
        JButton btnVerClientes = new JButton("Exibir Clientes");
        JButton btnAddFunc = new JButton("Adicionar Funcionário");
        JButton btnVerFunc = new JButton("Exibir Funcionários");
        JButton btnFolha = new JButton("Folha Salarial Total");
        JButton btnMedia = new JButton("Média Salarial");

        painelBotoes.add(btnAddCliente);
        painelBotoes.add(btnVerClientes);
        painelBotoes.add(btnAddFunc);
        painelBotoes.add(btnVerFunc);
        painelBotoes.add(btnFolha);
        painelBotoes.add(btnMedia);

        add(painelBotoes, BorderLayout.NORTH);

        // --- Ações dos botões ---
        btnAddCliente.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog("Nome do cliente:");
            String email = JOptionPane.showInputDialog("Email do cliente:");
            empresa.adicionarCliente(nome, email);
        });

        btnVerClientes.addActionListener(e -> areaTexto.setText(empresa.exibirClientes()));

        btnAddFunc.addActionListener(e -> {
            String nome = JOptionPane.showInputDialog("Nome do funcionário:");
            String cargo = JOptionPane.showInputDialog("Cargo do funcionário:");
            double salario = Double.parseDouble(JOptionPane.showInputDialog("Salário do funcionário:"));
            empresa.adicionarFuncionario(nome, cargo, salario);
        });

        btnVerFunc.addActionListener(e -> areaTexto.setText(empresa.exibirFuncionarios()));

        btnFolha.addActionListener(e -> {
            double total = empresa.calcularFolhaSalarial();
            areaTexto.setText("Total da folha salarial: R$ " + total);
        });

        btnMedia.addActionListener(e -> areaTexto.setText(empresa.exibirMediaSalarial()));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmpresaGUI().setVisible(true));
    }
}
