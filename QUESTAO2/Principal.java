package QUESTAO2;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Escolha o tipo de conta:");
        System.out.println("1 - Conta Poupança");
        System.out.println("2 - Conta Corrente");
        int opcao = sc.nextInt();

        System.out.print("Informe o saldo inicial: ");
        double saldoInicial = sc.nextDouble();

        Conta conta;

        if (opcao == 1) {
            conta = new ContaPoupanca(saldoInicial);
        } else {
            conta = new ContaCorrente(saldoInicial);
        }

        int escolha = 0;

        while (escolha != 3) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Sair");
            System.out.print("Escolha: ");
            escolha = sc.nextInt();

            switch (escolha) {
                case 1:
                    System.out.print("Valor para depositar: ");
                    double dep = sc.nextDouble();
                    conta.depositar(dep);
                    break;

                case 2:
                    System.out.print("Valor para sacar: ");
                    double saq = sc.nextDouble();
                    conta.sacar(saq);
                    break;

                case 3:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

            System.out.println("Saldo atual: R$" + conta.getSaldo());
        }

        sc.close();
    }
}
