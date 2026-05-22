package br.unicap.banco.modelo; // Define a pasta (pacote) onde o arquivo está guardado

public interface Usuario { // Cria a interface Usuario (um contrato que outras classes vão assinar)
    String getNome(); // Exige que quem assinar o contrato tenha um método para devolver o nome
    String getCpf(); // Exige que quem assinar o contrato tenha um método para devolver o CPF
    boolean autenticar(String senha); // Exige um método de login que recebe uma senha e devolve verdadeiro ou falso
} // Fecha a interface