package QUESTAO2;

public class ContaCorrente implements Conta {

    private double saldo;

    public ContaCorrente(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    @Override
    public double getSaldo() {
        return this.saldo;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        double taxa = valor * 0.20;
        double total = valor + taxa;

        if (total > saldo) {
            System.out.println("Saldo insuficiente para saque + taxa.");
            return;
        }

        saldo -= total;
        System.out.println("Saque de R$" + valor + " realizado na Conta Corrente. Taxa: R$" + taxa);
    }

    @Override
    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        double taxa = valor * 0.20;
        double valorLiquido = valor - taxa;

        saldo += valorLiquido;
        System.out.println("Depósito de R$" + valor + " realizado na Conta Corrente. Taxa: R$" + taxa);
    }
}
