package br.unicap.banco.modelo; // Define a pasta (pacote) onde o arquivo está guardado

public class Funcionario implements Usuario { // Cria a classe Funcionario assinando (implements) o contrato de Usuario
    private String nome; // Atributo privado para guardar o nome do funcionário
    private String cpf; // Atributo privado para guardar o CPF do funcionário
    private String senha; // Atributo privado para guardar a senha de acesso
    private String departamento; // Atributo privado para guardar o setor da universidade

    public Funcionario(String nome, String cpf, String senha, String departamento) { // Construtor que recebe os dados ao criar o objeto
        this.nome = nome; // Salva o nome recebido no atributo da classe
        this.cpf = cpf; // Salva o CPF recebido no atributo da classe
        this.senha = senha; // Salva a senha recebida no atributo da classe
        this.departamento = departamento; // Salva o departamento recebido no atributo da classe
    } // Fecha o construtor

    @Override // Avisa ao Java que estamos cumprindo uma regra exigida pela interface Usuario
    public String getNome() { // Método para permitir a leitura do nome
        return this.nome; // Devolve o nome salvo no objeto
    } // Fecha o método

    @Override // Avisa ao Java que estamos cumprindo uma regra da interface
    public String getCpf() { // Método para permitir a leitura do CPF
        return this.cpf; // Devolve o CPF salvo no objeto
    } // Fecha o método

    @Override // Avisa ao Java que estamos cumprindo a regra de login da interface
    public boolean autenticar(String senhaDigitada) { // Método de login que recebe a tentativa de senha
        return this.senha.equals(senhaDigitada); // Compara a senha do objeto com a digitada e devolve true se forem iguais
    } // Fecha o método

    public String getDepartamento() { // Método específico desta classe para ler o departamento
        return this.departamento; // Devolve o departamento do funcionário
    } // Fecha o método
} // Fecha a classe