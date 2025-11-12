package empresa;

public class Empresa {
    private Cliente[] clientes;
    private Funcionario[] funcionarios;
    private int qtdClientes;
    private int qtdFuncionarios;

    public Empresa() {
        clientes = new Cliente[5];
        funcionarios = new Funcionario[10];
        qtdClientes = 0;
        qtdFuncionarios = 0;
    }

    // --- Parte 1: Associação ---
    public void adicionarCliente(String nome, String email) {
        if (qtdClientes < clientes.length) {
            clientes[qtdClientes++] = new Cliente(nome, email);
        } else {
            System.out.println("Limite de clientes atingido!");
        }
    }

    public String exibirClientes() {
        StringBuilder sb = new StringBuilder("=== Clientes Cadastrados ===\n");
        for (int i = 0; i < qtdClientes; i++) {
            sb.append(clientes[i].toString()).append("\n");
        }
        return sb.toString();
    }

    // --- Parte 2: Composição ---
    public void adicionarFuncionario(String nome, String cargo, double salario) {
        if (qtdFuncionarios < funcionarios.length) {
            funcionarios[qtdFuncionarios++] = new Funcionario(nome, cargo, salario);
        } else {
            System.out.println("Limite de funcionários atingido!");
        }
    }

    public String exibirFuncionarios() {
        StringBuilder sb = new StringBuilder("=== Funcionários Cadastrados ===\n");
        for (int i = 0; i < qtdFuncionarios; i++) {
            sb.append(funcionarios[i].toString()).append("\n");
        }
        return sb.toString();
    }

    public double calcularFolhaSalarial() {
        double total = 0;
        for (int i = 0; i < qtdFuncionarios; i++) {
            total += funcionarios[i].getSalario();
        }
        return total;
    }

    // --- Parte 3: Dependência ---
    public double calcularMediaSalarial() {
        if (qtdFuncionarios == 0) return 0;

        Calculadora calc = new Calculadora(); // Dependência temporária
        double soma = 0;
        for (int i = 0; i < qtdFuncionarios; i++) {
            soma = calc.somar(soma, funcionarios[i].getSalario());
        }

        return calc.dividir(soma, qtdFuncionarios);
    }

    public String exibirMediaSalarial() {
        return "Média salarial: R$ " + calcularMediaSalarial();
    }
}
