public class Paciente extends Pessoa{
    //Atributos
     private String telefone;

    //Métodos
    public String getTelefone() {
        return telefone;
    }
    public void agendarConsulta() {
        System.out.println ("Consulta agendada!");
    }
@Override
    //método Ação, que pode ser implementado pelas classes filhas (Medico e Paciente) para realizar ações específicas relacionadas a cada tipo de pessoa.
    public void verConsulta();   
     System.out.println("Visualizando consultas do pacientes!");


    
}
