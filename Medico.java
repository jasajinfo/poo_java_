public class Medico extends Pessoa{ 
    //Atributos
    private String crm;

    public String getCrm() {
        return crm;
    }
@Override
    //método Ação, que pode ser implementado pelas classes filhas (Medico e Paciente) para realizar ações específicas relacionadas a cada tipo de pessoa.
    public void verConsulta();   
     System.out.println("Visualizando consultas do médicos");


    
}

        
        
   