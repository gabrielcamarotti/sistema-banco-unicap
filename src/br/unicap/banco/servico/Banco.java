package br.unicap.banco.servico; // Informa que este código é a classe de serviço do projeto

import br.unicap.banco.modelo.Conta; // Importa as regras da classe mãe Conta
import br.unicap.banco.modelo.ContaPoupanca; // Importa as regras específicas da Poupança
import br.unicap.banco.modelo.Funcionario; // Importa as regras de Funcionário
import br.unicap.banco.excecoes.ContaInvalidaException; // Importa exceção de conta que não existe
import br.unicap.banco.excecoes.SaldoInsuficienteException; // Importa exceção de transação negada

import java.util.ArrayList; // Importa a estrutura de lista dinâmica
import java.util.List; // Importa a interface da lista

public class Banco { // Declara a classe Banco, que vai gerenciar o coração do sistema
    private List<Funcionario> funcionarios; // Atributo privado criando uma lista para salvar funcionários
    private List<Conta> contas; // Atributo privado criando uma lista para salvar contas

    public Banco() { // Construtor do Banco (o que acontece quando o banco é iniciado)
        this.funcionarios = new ArrayList<>(); // Inicializa a lista de funcionários vazia, pronta para uso
        this.contas = new ArrayList<>(); // Inicializa a lista de contas vazia, pronta para uso
    } // Fecha o construtor

    public void cadastrarFuncionario(Funcionario funcionario) { // Método para registrar alguém no sistema
        this.funcionarios.add(funcionario); // Adiciona o objeto funcionário recebido dentro da lista
    } // Fecha o método

    public void adicionarConta(Conta conta) { // Método para registrar uma conta
        this.contas.add(conta); // Adiciona o objeto conta (Corrente ou Poupança) dentro da lista
    } // Fecha o método

    public Funcionario buscarFuncionarioPorCpf(String cpf) { // Método que varre o banco atrás de um CPF
        for (Funcionario f : funcionarios) { // Laço que passa de um em um funcionário cadastrado
            if (f.getCpf().equals(cpf)) { // Verifica se o CPF do funcionário atual bate com o procurado
                return f; // Se bater, devolve o objeto inteiro e encerra a busca
            } // Fecha o if
        } // Fecha o for
        return null; // Se terminar o laço todo e não achar, retorna vazio
    } // Fecha o método

    public boolean autenticar(String cpf, String senha) { // Método para verificar o login
        Funcionario f = buscarFuncionarioPorCpf(cpf); // Tenta buscar quem é o dono do CPF digitado
        if (f != null && f.autenticar(senha)) { // Se o funcionário existir E a senha que ele digitou bater com a original
            return true; // Retorna login validado
        } // Fecha o if
        return false; // Retorna login inválido (CPF não existe ou senha está errada)
    } // Fecha o método

    public Conta buscarConta(String numero) throws ContaInvalidaException { // Método de achar conta que pode gerar erro
        for (Conta conta : contas) { // Varre a lista de contas de uma por uma
            if (conta.getNumero().equals(numero)) { // Se o número atual for o que eu estou buscando
                return conta; // Devolve o objeto da conta completa
            } // Fecha o if
        } // Fecha o for
        throw new ContaInvalidaException("Erro: Conta " + numero + " nao encontrada."); // Dispara propositalmente uma exceção se não achar
    } // Fecha o método

    public void listarFuncionariosEContas() { // Método para listar tudo no sistema
        System.out.println("\n--- Lista de Funcionarios ---"); // Imprime o topo
        for (Funcionario f : funcionarios) { // Loop pela lista de funcionários
            System.out.println("Nome: " + f.getNome() + " | CPF: " + f.getCpf() + " | Depto: " + f.getDepartamento()); // Imprime detalhes
        } // Fecha o for

        System.out.println("\n--- Lista de Contas ---"); // Imprime o topo
        for (Conta c : contas) { // Loop pela lista de contas
            String tipoConta = c.getClass().getSimpleName(); // Funcionalidade Java que lê automaticamente se o arquivo é ContaCorrente ou ContaPoupanca
            System.out.println(tipoConta + " | Numero: " + c.getNumero() + " | Titular: " + c.getTitular().getNome() + " | Saldo: R$ " + c.getSaldo()); // Imprime detalhes
        } // Fecha o for
    } // Fecha o método

    public void encerrarConta(String numero) throws ContaInvalidaException { // Método de deleção
        Conta conta = buscarConta(numero); // Usa o método buscarConta, que estoura erro sozinho se ela não existir
        contas.remove(conta); // Pede pra lista do Java apagar aquele objeto permanentemente
        System.out.println("Conta " + numero + " encerrada com sucesso."); // Confirmação
    } // Fecha o método

    public void transferir(String numOrigem, String numDestino, double valor) throws ContaInvalidaException, SaldoInsuficienteException { // Lógica complexa de transferência
        Conta origem = buscarConta(numOrigem); // Pega o objeto da conta de quem vai pagar
        Conta destino = buscarConta(numDestino); // Pega o objeto da conta de quem vai receber

        if (!origem.sacar(valor)) { // Tenta retirar o dinheiro da conta de origem. O "!" inverte: se der false, entra no if
            throw new SaldoInsuficienteException("Erro: Saldo insuficiente na conta " + numOrigem); // Aborta dizendo que não tem dinheiro
        } // Fecha o if
        
        origem.removerUltimaTransacao(); // Remove o texto genérico "Saque" que a função sacar registrou no extrato
        origem.adicionarTransacao("Transferencia para conta " + destino.getNumero(), valor); // Insere o texto correto e explicativo

        destino.depositar(valor); // Agora que o dinheiro saiu da origem com segurança, injeta no destino
        
        destino.removerUltimaTransacao(); // Remove o texto genérico "Deposito" que a função depositar registrou
        destino.adicionarTransacao("Transferencia recebida da conta " + origem.getNumero(), valor); // Insere o texto detalhado no destino
        
        System.out.println("Transferencia de R$ " + valor + " realizada com sucesso!"); // Imprime sucesso
    } // Fecha o método

    public void renderJurosNaPoupanca(String numero) throws ContaInvalidaException { // Método específico de rendimento
        Conta conta = buscarConta(numero); // Acha a conta pelo número
        
        if (conta instanceof ContaPoupanca) { // O 'instanceof' testa se essa conta genérica é na verdade uma Conta Poupança
            ContaPoupanca poupanca = (ContaPoupanca) conta; // Se for, o Java transforma o formato dela (Casting)
            poupanca.renderJuros(); // Só agora podemos chamar o método que só existe na Poupança
            System.out.println("Juros aplicados com sucesso! Novo saldo: R$ " + poupanca.getSaldo()); // Informa o novo valor
        } else { // Se a conta for uma Conta Corrente...
            System.out.println("Erro: A conta " + numero + " nao e uma Conta Poupanca. Operacao cancelada."); // Trava o processo
        } // Fecha o else
    } // Fecha o método
} // Fecha a classe