package Programa;

import java.util.ArrayList;
import java.util.Scanner;

public class AgenciaBancaria {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Conta> contasBancarias;

    public static void main(String[] args) {
        contasBancarias = new ArrayList<>();
        operacoes();

    }

    public static void operacoes() {
        System.out.println("------------------------------------------------------\n");
        System.out.println("------------- Bem vindos a nossa Agência -------------\n");
        System.out.println("------------------------------------------------------\n");
        System.out.println("***** Selecione uma operação que deseja realizar *****\n");
        System.out.println("""
                |\s\s\s[ 1 ] Opção 1 - Criar conta \s\s|
                |\s\s\s[ 2 ] Opção 2 - Depositar  \s\s\s|
                |\s\s\s[ 3 ] Opção 3 - Sacar      \s\s\s|
                |\s\s\s[ 4 ] Opção 4 - Transferir \s\s\s|
                |\s\s\s[ 5 ] Opção 5 - Listar     \s\s\s|
                |\s\s\s[ 6 ] Opção 6 - Sair       \s\s\s|
                """);

        int operacao = sc.nextInt();

        switch(operacao){
            case 1:
                criarConta();
                break;
            case 2:
                depositar();
                break;
            case 3:
                sacar();
                break;
            case 4:
                transferir();
                break;
            case 5:
                listarContas();
                break;
            case 6:
                System.out.println("Obrigado por usar nossa Agência, até logo!");
                System.exit(0);
            default:
                System.out.println("Opção inválida!");
                operacoes();
        }
    }

    public static void criarConta() {

        System.out.println("Insira os dados da conta");

        System.out.println("\nNome: ");
        String nome = sc.next();
        System.out.println("\nCPF: ");
        String cpf = sc.next();
        System.out.println("\nEmail: ");
        String email = sc.next();

        Pessoa cliente = new Pessoa(nome, cpf, email);

        Conta conta = new Conta(cliente);

        contasBancarias.add(conta);
        System.out.println("Sua conta foi criada com sucesso!");

        operacoes();
    }

    private static Conta encontrarConta(int numeroConta) {
        Conta conta = null;

        if (contasBancarias.size() > 0) {
            for (Conta c: contasBancarias) {
                if (c.getNumeroConta() == numeroConta) {
                    conta = c;
                }
            }
        }
        return conta;
    }

    public static void depositar() {
        System.out.println("Número da conta: ");
        int numeroConta = sc.nextInt();

        Conta conta = encontrarConta(numeroConta);

        if (conta != null) {
            System.out.println("Valor do deposito: ");
            Double deposito = sc.nextDouble();
            conta.depositar(deposito);
            System.out.println("Deposito realizado com sucesso!");
        } else {
            System.out.println("Conta não encontrada!");
        }

        operacoes();
    }

    public static void sacar() {
        System.out.println("Número da conta: ");
        int numeroConta = sc.nextInt();

        Conta conta = encontrarConta(numeroConta);

        if (conta != null) {
            System.out.println("Valor do saque: ");
            Double saque = sc.nextDouble();
            conta.sacar(saque);
            System.out.println("Saque realizado com sucesso!");
        } else {
            System.out.println("Conta não encontrada!");
        }

        operacoes();
    }

    public static void transferir() {
        System.out.println("Número da conta do remetente: ");
        int numeroContaRemetente = sc.nextInt();

        Conta contaRemetente = encontrarConta(numeroContaRemetente);

        if (contaRemetente != null) {
            System.out.println("Numero da conta do destinatário: ");
            int numeroContaDestinatario = sc.nextInt();

            Conta contaDestinatario = encontrarConta(numeroContaDestinatario);

            if (contaDestinatario != null) {
                System.out.println("Valor da transferência: ");
                Double valorTransferencia = sc.nextDouble();

                contaRemetente.transferir(contaDestinatario, valorTransferencia);
            } else {
                System.out.println("Não foi possível encontrar a conta do destinatário");
            }
        }else {
            System.out.println("Não foi possível encontrar a conta do destinatário");
        }
        operacoes();
    }

    public static void listarContas() {
        if (contasBancarias.size() > 0) {
            for (Conta conta : contasBancarias) {
                System.out.println(conta);
            }
        }else {
            System.out.println("Não há contas cadastradas!");
        }
        operacoes();
    }
}
