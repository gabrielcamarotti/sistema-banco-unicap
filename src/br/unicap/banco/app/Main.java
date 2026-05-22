package br.unicap.banco.app; // Define a pasta principal onde o programa roda

import br.unicap.banco.modelo.ContaCorrente; // Importa a classe ContaCorrente
import br.unicap.banco.modelo.ContaPoupanca; // Importa a classe ContaPoupanca
import br.unicap.banco.modelo.Funcionario; // Importa a classe Funcionario
import br.unicap.banco.servico.Banco; // Importa a classe Banco

public class Main { // Cria a classe principal que o Java procura para executar o projeto
    public static void main(String[] args) { // Método obrigatório de partida de qualquer programa Java
        Banco banco = new Banco(); // Cria a instância (objeto) principal do banco na memória do computador

        Funcionario func1 = new Funcionario("Heitor Morais", "111.111.111-11", "senha123", "TI"); // Cria um funcionário de teste
        Funcionario func2 = new Funcionario("Gabriel Camarotti", "222.222.222-22", "senha456", "TI"); // Cria outro funcionário de teste

        banco.cadastrarFuncionario(func1); // Salva o primeiro funcionário no banco
        banco.cadastrarFuncionario(func2); // Salva o segundo funcionário no banco

        ContaCorrente cc = new ContaCorrente("1001", func1, 500.0); // Cria uma conta corrente pro Heitor com 500 de limite
        ContaPoupanca cp = new ContaPoupanca("2001", func2, 0.05); // Cria uma conta poupança pra Gabriel com 5% de rendimento

        cc.depositar(1000.0); // Coloca 1000 reais na conta do Heitor para podermos testar o sistema depois
        cp.depositar(500.0); // Coloca 500 reais na conta do Gabriel para testes

        banco.adicionarConta(cc); // Registra a conta do Heitor dentro do sistema do banco
        banco.adicionarConta(cp); // Registra a conta do Gabriel dentro do sistema do banco

        Menu menu = new Menu(banco); // Cria o menu da interface passando o banco que acabamos de configurar pra ele
        menu.iniciar(); // Dá o comando para o menu aparecer no terminal e iniciar a interação com o usuário
    } // Fecha o método main
} // Fecha a classe Main