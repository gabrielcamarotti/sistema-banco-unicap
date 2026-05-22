package br.unicap.banco.app; // Informa que este arquivo pertence ao pacote app

import br.unicap.banco.modelo.ContaCorrente; // Importa a classe ContaCorrente
import br.unicap.banco.modelo.ContaPoupanca; // Importa a classe ContaPoupanca
import br.unicap.banco.modelo.Funcionario; // Importa a classe Funcionario
import br.unicap.banco.servico.Banco; // Importa a classe Banco que gerencia tudo
import br.unicap.banco.excecoes.ContaInvalidaException; // Importa o erro de conta não encontrada
import br.unicap.banco.excecoes.SaldoInsuficienteException; // Importa o erro de falta de dinheiro

import java.util.Scanner; // Importa a ferramenta do Java para ler o que o usuário digita

public class Menu { // Declara a classe Menu
    private Banco banco; // Atributo privado para guardar o sistema do banco
    private Scanner scanner; // Atributo privado para guardar o leitor de teclado

    public Menu(Banco banco) { // Construtor que exige um banco para o menu funcionar
        this.banco = banco; // Vincula o banco recebido ao atributo da classe
        this.scanner = new Scanner(System.in); // Prepara o leitor para ler o terminal (System.in)
    } // Fecha o construtor

    public void iniciar() { // Método principal que mantém o menu rodando em loop
        int opcao = 0; // Variável para guardar o número da opção que o usuário vai escolher
        do { // Inicia um laço de repetição "faça-enquanto"
            System.out.println("\n=== Sistema Banco UNICAP ==="); // Imprime o título
            System.out.println("1. Cadastrar Funcionario"); // Imprime opção 1
            System.out.println("2. Criar Conta Bancaria"); // Imprime opção 2
            System.out.println("3. Consultar Saldo"); // Imprime opção 3
            System.out.println("4. Realizar Deposito"); // Imprime opção 4
            System.out.println("5. Realizar Saque"); // Imprime opção 5
            System.out.println("6. Realizar Transferencia"); // Imprime opção 6
            System.out.println("7. Exibir Extrato"); // Imprime opção 7
            System.out.println("8. Listar Funcionarios e Contas"); // Imprime opção 8
            System.out.println("9. Encerrar Conta"); // Imprime opção 9
            System.out.println("10. Realizar Autenticacao (Login)"); // Imprime opção 10
            System.out.println("11. Render Juros (Exclusivo Poupanca)"); // Imprime opção 11
            System.out.println("0. Sair"); // Imprime opção 0
            System.out.print("Escolha uma opcao: "); // Pede para o usuário digitar
            
            opcao = scanner.nextInt(); // Lê o número digitado e salva na variável
            scanner.nextLine(); // Limpa o "Enter" fantasma da memória do teclado para não bugar o próximo texto

            try { // Tenta executar as ações abaixo, capturando qualquer erro que estourar
                switch (opcao) { // Avalia a opção escolhida pelo usuário
                    case 1: cadastrarFuncionario(); break; // Se for 1, chama o método de cadastro e para
                    case 2: criarConta(); break; // Se for 2, chama o método de criar conta e para
                    case 3: consultarSaldo(); break; // Se for 3, chama o método de ver saldo e para
                    case 4: realizarDeposito(); break; // Se for 4, chama o método de depositar e para
                    case 5: realizarSaque(); break; // Se for 5, chama o método de sacar e para
                    case 6: realizarTransferencia(); break; // Se for 6, chama o método de transferir e para
                    case 7: exibirExtrato(); break; // Se for 7, chama o método de extrato e para
                    case 8: banco.listarFuncionariosEContas(); break; // Se for 8, puxa a lista do banco e para
                    case 9: encerrarConta(); break; // Se for 9, chama o método de exclusão e para
                    case 10: realizarAutenticacao(); break; // Se for 10, chama o método de login e para
                    case 11: aplicarRendimentoPoupanca(); break; // Se for 11, chama o método de juros e para
                    case 0: System.out.println("Saindo do sistema. Ate logo!"); break; // Se for 0, dá tchau
                    default: System.out.println("Opcao invalida. Tente novamente."); // Se for um número que não existe no menu
                } // Fecha o switch
            } catch (Exception e) { // Se acontecer alguma de nossas Exceptions durante os métodos...
                System.out.println(e.getMessage()); // Imprime a mensagem de erro formatada na tela
            } // Fecha o catch
        } while (opcao != 0); // Repete tudo isso se a opção for diferente de zero
    } // Fecha o método iniciar

    private void cadastrarFuncionario() { // Método exclusivo (privado) para cadastrar no menu
        System.out.print("Digite o nome: "); // Pede o nome
        String nome = scanner.nextLine(); // Lê e salva o nome
        
        System.out.print("Digite o CPF (apenas os 11 numeros): "); // Pede o CPF com alerta
        String cpf = scanner.nextLine(); // Lê o CPF
        if (cpf.length() != 11 || !cpf.matches("\\d+")) { // Verifica se tem tamanho diferente de 11 OU se tem letras
            System.out.println("Erro: O CPF deve conter exatamente 11 numeros. Cadastro cancelado."); // Informa o erro
            return; // Encerra este método imediatamente, abortando o cadastro
        } // Fecha o if do CPF

        System.out.print("Digite a senha: "); // Pede a senha
        String senha = scanner.nextLine(); // Lê a senha
        System.out.print("Digite o departamento: "); // Pede o departamento
        String depto = scanner.nextLine(); // Lê o departamento

        Funcionario f = new Funcionario(nome, cpf, senha, depto); // Cria um objeto Funcionario real
        banco.cadastrarFuncionario(f); // Envia o funcionário pro banco salvar na lista
        System.out.println("Funcionario cadastrado com sucesso!"); // Imprime sucesso
    } // Fecha o método

    private void criarConta() { // Método para criar a conta
        System.out.print("Digite o CPF do titular: "); // Pede o CPF para buscar o dono
        String cpf = scanner.nextLine(); // Lê o CPF
        Funcionario titular = banco.buscarFuncionarioPorCpf(cpf); // Pede pro banco procurar o CPF
        
        if (titular == null) { // Se o banco não achar ninguém (retornar nulo)
            System.out.println("Erro: Funcionario nao encontrado. Cadastre-o primeiro."); // Avisa do erro
            return; // Aborta a criação da conta
        } // Fecha o if

        System.out.println("\n--- Escolha o tipo de conta ---"); // Imprime cabeçalho das opções
        System.out.println("1. Conta Corrente"); // Mostra opção 1
        System.out.println("2. Conta Poupanca"); // Mostra opção 2
        System.out.print("Digite a opcao (1 ou 2): "); // Pede a escolha
        int tipo = scanner.nextInt(); // Lê a escolha do tipo
        scanner.nextLine(); // Limpa o buffer do teclado
        
        if (tipo != 1 && tipo != 2) { // Se o usuário digitar algo diferente de 1 ou 2
            System.out.println("Opcao invalida. Operacao cancelada."); // Avisa do erro
            return; // Aborta a criação
        } // Fecha o if

        System.out.print("Digite o numero da nova conta: "); // Pede o número da conta
        String numero = scanner.nextLine(); // Lê e salva o número

        if (tipo == 1) { // Se escolheu criar Conta Corrente
            System.out.print("Digite o limite do cheque especial: "); // Pede o limite extra
            double limite = scanner.nextDouble(); // Lê o limite
            banco.adicionarConta(new ContaCorrente(numero, titular, limite)); // Instancia e salva a Conta Corrente no banco
            System.out.println("Conta Corrente criada com sucesso!"); // Imprime sucesso
        } else if (tipo == 2) { // Se escolheu criar Conta Poupança
            System.out.print("Digite a porcentagem de rendimento (ex: 5 para 5%): "); // CORREÇÃO DO BUG: Pede o valor real (inteiro)
            double taxaDigitada = scanner.nextDouble(); // Lê o valor digitado (ex: 5)
            double taxa = taxaDigitada / 100.0; // Divide por 100 (5 vira 0.05), garantindo o cálculo perfeito de juros
            banco.adicionarConta(new ContaPoupanca(numero, titular, taxa)); // Instancia e salva a Conta Poupança
            System.out.println("Conta Poupanca criada com sucesso com taxa de " + taxaDigitada + "%!"); // Imprime sucesso
        } // Fecha else if
    } // Fecha método

    private void consultarSaldo() throws ContaInvalidaException { // Método de ver saldo
        System.out.print("Digite o numero da conta: "); // Pede a conta
        String numero = scanner.nextLine(); // Lê a conta
        System.out.println("Saldo atual: R$ " + banco.buscarConta(numero).getSaldo()); // Busca a conta e imprime o saldo dela
    } // Fecha método

    private void realizarDeposito() throws ContaInvalidaException { // Método de depositar
        System.out.print("Digite o numero da conta: "); // Pede a conta
        String numero = scanner.nextLine(); // Lê a conta
        System.out.print("Digite o valor do deposito: "); // Pede o valor
        double valor = scanner.nextDouble(); // Lê o valor
        
        banco.buscarConta(numero).depositar(valor); // Localiza a conta e aplica o depósito
        System.out.println("Deposito realizado com sucesso!"); // Avisa do sucesso
    } // Fecha método

    private void realizarSaque() throws ContaInvalidaException, SaldoInsuficienteException { // Método de saque
        System.out.print("Digite o numero da conta: "); // Pede o número
        String numero = scanner.nextLine(); // Lê
        System.out.print("Digite o valor do saque: "); // Pede o valor
        double valor = scanner.nextDouble(); // Lê
        
        if (banco.buscarConta(numero).sacar(valor)) { // Verifica se a conta consegue concluir o método de saque
            System.out.println("Saque realizado com sucesso!"); // Se conseguir, avisa
        } else { // Se o saque retornar false (bater no limite/saldo)
            throw new SaldoInsuficienteException("Erro: Saldo insuficiente para o saque."); // Dispara a nossa exceção de erro
        } // Fecha else
    } // Fecha método

    private void realizarTransferencia() throws ContaInvalidaException, SaldoInsuficienteException { // Método de transferir
        System.out.print("Digite a conta de ORIGEM: "); // Pede conta 1
        String origem = scanner.nextLine(); // Lê
        System.out.print("Digite a conta de DESTINO: "); // Pede conta 2
        String destino = scanner.nextLine(); // Lê
        System.out.print("Digite o valor: "); // Pede o dinheiro
        double valor = scanner.nextDouble(); // Lê

        banco.transferir(origem, destino, valor); // Envia os três dados para o Banco realizar a operação complexa
    } // Fecha método

    private void exibirExtrato() throws ContaInvalidaException { // Método de ver histórico
        System.out.print("Digite o numero da conta: "); // Pede a conta
        String numero = scanner.nextLine(); // Lê
        banco.buscarConta(numero).exibirExtrato(); // Acha a conta e chama a função de imprimir os detalhes
    } // Fecha método

    private void encerrarConta() throws ContaInvalidaException { // Método de fechar conta
        System.out.print("Digite o numero da conta que deseja encerrar: "); // Pede a conta
        String numero = scanner.nextLine(); // Lê
        banco.encerrarConta(numero); // Envia o pedido para o banco destruir a conta
    } // Fecha método

    private void realizarAutenticacao() { // Método de verificar login
        System.out.print("Digite o seu CPF: "); // Pede o CPF
        String cpf = scanner.nextLine(); // Lê
        System.out.print("Digite a sua senha: "); // Pede a senha
        String senha = scanner.nextLine(); // Lê
        
        if (banco.autenticar(cpf, senha)) { // Pergunta ao banco se a combinação está certa
            System.out.println("Autenticacao realizada com sucesso! Acesso concedido."); // Se sim, libera
        } else { // Se não
            System.out.println("Falha na autenticacao: CPF ou senha incorretos."); // Bloqueia
        } // Fecha else
    } // Fecha método

    private void aplicarRendimentoPoupanca() throws ContaInvalidaException { // Método exclusivo da poupança
        System.out.print("Digite o numero da conta poupanca: "); // Pede a conta alvo
        String numero = scanner.nextLine(); // Lê
        banco.renderJurosNaPoupanca(numero); // Manda o banco aplicar os juros apenas nela
    } // Fecha método
} // Fecha a classe