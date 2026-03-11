public class Aluno {
        String nome;
        Integer idade;          
        String cpf;
        Boolean matriculado = true;

        public void trancarMatricula() {
            matriculado = false;

        }
        public void ativarMatricula() {
            matriculado = true;
}
//String, int, float, double, boolean -> tipos primitivos   
//Classs Wrapper -> Integer, Float, Double, Boolean -> tipos de referência  
//String = String, int = Interger, float = Float, double = Double, boolean = Boolean, char = Character
//Arq/Classe -> Pascalcase
//Variáveis -> camelCase
//funções -> cammelCase