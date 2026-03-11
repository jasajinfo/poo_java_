//abstract class Pessoa, .que representa uma pessoa genérica, com atributos comuns como nome, cpf e email.
//não pode ser copiada(instanciada)

public abstract class Pessoa {      
    //privatte: só pode ser acessada dentro da classe
    private String nome;
    private String cpf;
    private String email;

    
/// metodos get e set para acessar os atributos privados da classe Pessoa, permitindo que outras classes possam ler e modificar esses atributos de forma controlada.
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
       //método Ação, que pode ser implementado pelas classes filhas (Medico e Paciente) para realizar ações específicas relacionadas a cada tipo de pessoa.
    public void verConsulta();   
        System.out.println("Visualizando consultas!");


}               