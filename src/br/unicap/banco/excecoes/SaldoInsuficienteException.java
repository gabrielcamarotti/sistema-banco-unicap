package br.unicap.banco.excecoes; // Define a pasta (pacote) de erros do sistema

public class SaldoInsuficienteException extends Exception { // Cria nossa exceção herdando as regras de erro do Java
    public SaldoInsuficienteException(String mensagem) { // Construtor que recebe a mensagem de erro que queremos mostrar
        super(mensagem); // Repassa a nossa mensagem para a classe mãe Exception cuidar de exibi-la
    } // Fecha o construtor
} // Fecha a classe