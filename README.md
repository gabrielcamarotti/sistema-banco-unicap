# Sistema Banco UNICAP

Projeto final desenvolvido em Java para a disciplina de Programação Orientada a Objetos (POO), compondo 40% da nota do 2GQ.

## Objetivo
Implementar uma aplicação orientada a objetos que represente um banco digital fictício destinado exclusivamente aos funcionários da UNICAP. O sistema roda via terminal e gerencia o cadastro de usuários e movimentações bancárias.

## Conceitos de POO Aplicados
* **Classes e Objetos:** Estrutura base de todos os modelos do banco (Conta, Funcionario, etc).
* **Encapsulamento:** Proteção dos atributos (ex: `saldo` modificado apenas por métodos).
* **Herança:** `ContaCorrente` e `ContaPoupanca` herdando características da classe `Conta`.
* **Polimorfismo:** Sobrescrita (`@Override`) do método `sacar()` para comportamentos diferentes em cada tipo de conta.
* **Interfaces:** Contrato `Usuario` assinado pela classe `Funcionario`.
* **Classes Abstratas:** A classe `Conta` serve como molde e não pode ser instanciada diretamente.
* **Coleções Java:** Uso de `ArrayList` na classe `Banco` para armazenar as listas de contas e funcionários.
* **Tratamento de Exceções:** Criação e uso de `SaldoInsuficienteException` e `ContaInvalidaException`.

## Como Executar
1. Certifique-se de ter o JDK instalado.
2. Navegue até a pasta `src` do projeto.
3. Compile o código com: `javac br/unicap/banco/app/Main.java`
4. Execute o sistema com: `java br.unicap.banco.app.Main`

## Desenvolvido por
* Heitor Lins de Morais Rabelo e Gabriel Vasconcelos Camarotti