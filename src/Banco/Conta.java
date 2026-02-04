package Banco;

public class Conta extends cadastro {
    private int saldo1; // Removi o valor fixo 2000 daqui

    public Conta(String nome, String banco, int numero_da_conta, int saldoInicial) {
        super(nome, banco, numero_da_conta);
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial não pode ser negativo");
        }
        this.saldo1 = saldoInicial;
    }

    // Método para DEPOSITAR
    public void depositar(int valor) {
        if (valor > 0) {
            this.saldo1 += valor;
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }

    // Método para SACAR
    public void sacar(int valor) {
        if (valor > 0 && valor <= this.saldo1) {
            this.saldo1 -= valor;
        } else {
            System.out.println("Saldo insuficiente ou valor inválido!");
        }
    }

    public int getSaldo() {
        return saldo1;
    }
}