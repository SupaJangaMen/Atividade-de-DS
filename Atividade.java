Questão 1

public class Pessoa {
    private long id;
    private String nome;

    // Construtor sem argumentos
    public Pessoa() {
        this.id = System.currentTimeMillis();
    }

    // Construtor que recebe o valor inicial do nome
    public Pessoa(String nome) {
        this.id = System.currentTimeMillis();
        this.nome = nome;
    }

    // Getters e Setters
    public long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}

Questão 2

import java.util.Objects;

public class ContaBancaria {
    private float saldo;
    private String agencia;
    private String numero;
    private Pessoa titular;

    // Construtor sem argumentos
    public ContaBancaria() {
    }

    // Construtor completo
    public ContaBancaria(float saldo, String agencia, String numero, Pessoa titular) {
        this.saldo = saldo;
        this.agencia = agencia;
        this.numero = numero;
        this.titular = titular;
    }

    // Sobrescrita do toString
    @Override
    public String toString() {
        String nomeTitular = (titular != null) ? titular.getNome() : "Sem titular";
        return "Titular: " + nomeTitular + ", Saldo: R$ " + saldo;
    }

    // Sobrescrita do equals (mesma agência e mesmo número)
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContaBancaria outra = (ContaBancaria) obj;
        return Objects.equals(agencia, outra.agencia) && Objects.equals(numero, outra.numero);
    }

    // Método sacar
    public boolean sacar(float valor) {
        if (valor <= 0 || valor > saldo) {
            return false;
        }
        saldo -= valor;
        return true;
    }

    // Método depositar
    public boolean depositar(float valor) {
        if (valor <= 0) {
            return false;
        }
        saldo += valor;
        return true;
    }

    // Getters e Setters
    public float getSaldo() {
        return saldo;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getNumero() {
        return numero;
    }

    public Pessoa getTitular() {
        return titular;
    }

    public void setAgencia(String agencia) {
        this.agencia = agencia;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public void setTitular(Pessoa titular) {
        this.titular = titular;
    }
}

Questão 3

public class Banco {
    private ContaBancaria[] contas;
    private int quantidadeContas;

    // Construtor que recebe o tamanho da coleção
    public Banco(int tamanhoInicial) {
        this.contas = new ContaBancaria[tamanhoInicial];
        this.quantidadeContas = 0;
    }

    // Adiciona uma conta caso não seja repetida e haja espaço
    public boolean adicionar(ContaBancaria novaConta) {
        if (novaConta == null || quantidadeContas >= contas.length) {
            return false;
        }

        // Verifica se a conta já existe na coleção
        for (int i = 0; i < quantidadeContas; i++) {
            if (contas[i].equals(novaConta)) {
                return false; // Repetida
            }
        }

        contas[quantidadeContas] = novaConta;
        quantidadeContas++;
        return true;
    }

    // Recupera uma conta por Agência e Número
    public ContaBancaria recuperar(String agencia, String numero) {
        for (int i = 0; i < quantidadeContas; i++) {
            if (contas[i].getAgencia().equals(agencia) && contas[i].getNumero().equals(numero)) {
                return contas[i];
            }
        }
        return null;
    }

    // Apenas getters conforme exigido no enunciado
    public ContaBancaria[] getContas() {
        return contas;
    }

    public int getQuantidadeContas() {
        return quantidadeContas;
    }
}
Questão 5

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco(10);

        System.out.println("=== CADASTRO DE 10 CONTAS BANCÁRIAS ===");
        for (int i = 1; i <= 10; i++) {
            System.out.println("\n--- Conta " + i + " ---");
            System.out.print("Nome do titular: ");
            String nome = scanner.nextLine();
            
            System.out.print("Agência: ");
            String agencia = scanner.nextLine();
            
            System.out.print("Número da conta: ");
            String numero = scanner.nextLine();
            
            System.out.print("Saldo inicial: ");
            float saldo = Float.parseFloat(scanner.nextLine());

            Pessoa titular = new Pessoa(nome);
            ContaBancaria conta = new ContaBancaria(saldo, agencia, numero, titular);

            if (!banco.adicionar(conta)) {
                System.out.println("Erro ao adicionar a conta (agência/número duplicados ou sem espaço). Tente novamente.");
                i--; // Repete o passo caso haja duplicidade
            }
        }

        int opcao = 0;
        do {
            System.out.println("\n=== MENU DO BANCO ===");
            System.out.println("1. Fazer um depósito");
            System.out.println("2. Fazer um saque");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Listar dados de todos os clientes");
            System.out.println("5. Informar total de contas cadastradas");
            System.out.println("6. Sair");
            System.out.print("Escolha uma opção: ");
            
            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcao = 0;
            }

            switch (opcao) {
                case 1:
                    System.out.print("Informe a agência: ");
                    String agDep = scanner.nextLine();
                    System.out.print("Informe o número: ");
                    String numDep = scanner.nextLine();
                    ContaBancaria contaDep = banco.recuperar(agDep, numDep);

                    if (contaDep != null) {
                        System.out.print("Valor do depósito: ");
                        float valDep = Float.parseFloat(scanner.nextLine());
                        if (contaDep.depositar(valDep)) {
                            System.out.println("Depósito realizado com sucesso!");
                        } else {
                            System.out.println("Valor inválido para depósito.");
                        }
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 2:
                    System.out.print("Informe a agência: ");
                    String agSaq = scanner.nextLine();
                    System.out.print("Informe o número: ");
                    String numSaq = scanner.nextLine();
                    ContaBancaria contaSaq = banco.recuperar(agSaq, numSaq);

                    if (contaSaq != null) {
                        System.out.print("Valor do saque: ");
                        float valSaq = Float.parseFloat(scanner.nextLine());
                        if (contaSaq.sacar(valSaq)) {
                            System.out.println("Saque realizado com sucesso!");
                        } else {
                            System.out.println("Saque não permitido (saldo insuficiente ou valor inválido).");
                        }
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 3:
                    System.out.print("Informe a agência: ");
                    String agCons = scanner.nextLine();
                    System.out.print("Informe o número: ");
                    String numCons = scanner.nextLine();
                    ContaBancaria contaCons = banco.recuperar(agCons, numCons);

                    if (contaCons != null) {
                        System.out.println("Saldo atual: R$ " + contaCons.getSaldo());
                    } else {
                        System.out.println("Conta não encontrada.");
                    }
                    break;

                case 4:
                    System.out.println("\n--- Clientes Cadastrados ---");
                    for (int i = 0; i < banco.getQuantidadeContas(); i++) {
                        System.out.println(banco.getContas()[i]);
                    }
                    break;

                case 5:
                    System.out.println("Total de contas cadastradas: " + banco.getQuantidadeContas());
                    break;

                case 6:
                    System.out.println("\n=== TITULARES DAS CONTAS SALVAS ===");
                    for (int i = 0; i < banco.getQuantidadeContas(); i++) {
                        System.out.println("- " + banco.getContas()[i].getTitular().getNome());
                    }
                    System.out.println("Encerrando o programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }

        } while (opcao != 6);

        scanner.close();
    }
}

Aqui está o texto das Questões 6 e 7 em formato editável e copiável:

Questão 6
A Conta Bancária utilizada na questão 1, serve para representar a Conta Bancária de uma Pessoa Física. Se você quisesse guardar os dados também de uma Conta Bancária de uma Pessoa Jurídica (de uma empresa), o que você alteraria no projeto das classes?

Questão 7
Considerando a classe Operacoes da imagem abaixo, identifique o que será impresso no console em cada uma das opções abaixo:

Java
public class Operacoes {

    public int dobro(int x) {
        x = x * 2;
        return x;
    }

    public void dobro(int[] v) {
        for (int i = 0; i < v.length; i++) {
            v[i] = v[i] * 2;
        }
    }

    public String dobro(String s) {
        s = s + s;
        return s;
    }
}
Opções:
a)

Java
public static void main(String[] args) {
    Operacoes op = new Operacoes();
    int x = 2;
    op.dobro(x);
    System.out.println(x);
}
b)

Java
public static void main(String[] args) {
    Operacoes op = new Operacoes();
    System.out.println(op.dobro("ba"));
}
c)

Java
public static void main(String[] args) {
    Operacoes op = new Operacoes();
    int x[] = {1, 3, 9};
    op.dobro(x);
    for (int i : x) {
        System.out.println(i);
    }
}
d)

Java
public static void main(String[] args) {
    Operacoes op = new Operacoes();
    int x = 2;
    int y = 3;
    System.out.println(op.dobro(x) * op.dobro(y));
}
e)

Java
public static void main(String[] args) {
    Operacoes op = new Operacoes();
    int y = 3;
    int z = op.dobro(y);
    System.out.println(op.dobro(z) + y);
}
f)

Java
public static void main(String[] args) {
    Operacoes op = new Operacoes();
    int y = 3;
    int z = op.dobro(y);
    System.out.println(2 * op.dobro(z) + z * 3 * y);
}
g)

Java
public static void main(String[] args) {
    Operacoes op = new Operacoes();
    int y = 3;
    int z = op.dobro(y);
    y = op.dobro(z);
    System.out.println(2 * op.dobro(z) + z * 3 * y);
}
