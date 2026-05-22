package br.unicap.banco.modelo; // Define que o arquivo pertence ao pacote modelo

public class ContaCorrente extends Conta { // Cria a ContaCorrente herdando (extends) todas as características da mãe Conta
    private double limiteChequeEspecial; // Atributo exclusivo desta classe para o limite extra

    public ContaCorrente(String numero, Funcionario titular, double limiteChequeEspecial) { // Construtor da classe
        super(numero, titular); // Repassa o número e o titular para a classe mãe inicializar
        this.limiteChequeEspecial = limiteChequeEspecial; // Guarda o valor do limite
    }

    @Override // Anotação que avisa ao Java que estamos sobrescrevendo o método abstrato da classe mãe
    public boolean sacar(double valor) { // Implementação da regra de saque específica da conta corrente
        if (valor > 0 && (this.saldo + this.limiteChequeEspecial) >= valor) { // Checa se o saldo somado ao limite é suficiente
            this.saldo -= valor; // Subtrai o valor sacado do saldo atual
            this.extrato.add(new Transacao("Saque", valor)); // Registra a operação de saque na lista de extrato
            return true; // Retorna verdadeiro indicando que o saque foi um sucesso
        }
        return false; // Retorna falso se a conta não tiver dinheiro suficiente
    }
}