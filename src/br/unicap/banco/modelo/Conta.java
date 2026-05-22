package br.unicap.banco.modelo;

import java.util.ArrayList;
import java.util.List;

public abstract class Conta {
    private String numero;
    protected double saldo;
    private Funcionario titular;
    protected List<Transacao> extrato;

    public Conta(String numero, Funcionario titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0.0;
        this.extrato = new ArrayList<>();
    }

    public String getNumero() { return numero; }
    public double getSaldo() { return saldo; }
    public Funcionario getTitular() { return titular; }

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            // MUDANÇA 2: Palavra "Deposito" sem acento para evitar erros no terminal
            this.extrato.add(new Transacao("Deposito", valor));
        }
    }

    public void exibirExtrato() {
        System.out.println("\n=== Extrato da Conta " + this.numero + " ===");
        for (Transacao t : extrato) {
            System.out.println(t.toString());
        }
        System.out.println("Saldo atual: R$ " + this.saldo);
    }

    // MUDANÇA 2: Métodos adicionados para registrar transferências detalhadas no extrato
    public void removerUltimaTransacao() {
        if (!this.extrato.isEmpty()) {
            this.extrato.remove(this.extrato.size() - 1);
        }
    }

    public void adicionarTransacao(String descricao, double valor) {
        this.extrato.add(new Transacao(descricao, valor));
    }

    public abstract boolean sacar(double valor);
}