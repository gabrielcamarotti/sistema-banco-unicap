package br.unicap.banco.modelo; // Define que o arquivo pertence ao pacote modelo

public class ContaPoupanca extends Conta { // Cria a ContaPoupanca herdando (extends) todas as características da mãe Conta
    private double taxaRendimento; // Atributo exclusivo para guardar a porcentagem de rendimento

    public ContaPoupanca(String numero, Funcionario titular, double taxaRendimento) { // Construtor da poupança
        super(numero, titular); // Repassa os dados básicos para a classe mãe
        this.taxaRendimento = taxaRendimento; // Salva a taxa de rendimento
    }

    @Override // Anotação que avisa ao Java que estamos criando a nossa versão do método sacar
    public boolean sacar(double valor) { // Implementação da regra de saque específica da poupança
        if (valor > 0 && this.saldo >= valor) { // Checa se o saldo puro (sem limites extras) é suficiente
            this.saldo -= valor; // Retira o dinheiro do saldo
            this.extrato.add(new Transacao("Saque", valor)); // Guarda no histórico de transações que um saque ocorreu
            return true; // Avisa que o saque foi liberado
        }
        return false; // Avisa que o saque foi negado por falta de fundos
    }

    public void renderJuros() { // Método extra que só a poupança tem
        double rendimento = this.saldo * taxaRendimento; // Calcula quanto dinheiro rendeu multiplicando saldo pela taxa
        this.saldo += rendimento; // Soma o lucro gerado ao saldo da conta
        this.extrato.add(new Transacao("Rendimento", rendimento)); // Registra no extrato que houve entrada por juros
    }
}