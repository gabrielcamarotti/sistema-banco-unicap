package br.unicap.banco.excecoes; // Define a pasta (pacote) de erros do sistema

public class ContaInvalidaException extends Exception { // Cria nossa exceção herdando as regras de erro do Java
    public ContaInvalidaException(String mensagem) { // Construtor que recebe a mensagem personalizada
        super(mensagem); // Repassa a mensagem para a classe mãe do Java
    } // Fecha o construtor
} // Fecha a classe