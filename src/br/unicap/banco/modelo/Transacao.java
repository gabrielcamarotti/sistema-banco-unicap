package br.unicap.banco.modelo; // Define a pasta (pacote) onde o arquivo está guardado

import java.time.LocalDateTime; // Importa a ferramenta do Java que lida com data e hora exatas
import java.time.format.DateTimeFormatter; // Importa a ferramenta que formata como a data vai aparecer no texto

public class Transacao { // Cria a classe que representa uma movimentação na conta
    private LocalDateTime dataHora; // Atributo para guardar o momento exato em que a transação ocorreu
    private String tipo; // Atributo para guardar o nome da operação (ex: "Saque", "Depósito")
    private double valor; // Atributo para guardar a quantidade de dinheiro envolvida

    public Transacao(String tipo, double valor) { // Construtor acionado sempre que uma transação é criada
        this.dataHora = LocalDateTime.now(); // Captura o relógio do sistema no momento exato e salva
        this.tipo = tipo; // Salva o tipo da operação repassado
        this.valor = valor; // Salva o valor em dinheiro repassado
    } // Fecha o construtor

    @Override // Sobrescreve o método padrão do Java que transforma o objeto em um texto legível
    public String toString() { // Método que define como a transação vai ser impressa na tela
        DateTimeFormatter formatador = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"); // Cria um molde definindo dia, mês, ano, hora, minuto e segundo
        return dataHora.format(formatador) + " - " + tipo + ": R$ " + valor; // Junta a data formatada, o tipo e o valor em uma frase só e devolve
    } // Fecha o método
} // Fecha a classe