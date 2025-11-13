package model;

// Esta é a classe 'Model' ou entidade
// Ela é altamente coesa, pois sua única responsabilidade é
// representar os dados de um Aluno.
public class Aluno {
    private String nome;
    private String matricula;

    // Construtor
    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
    }

    // Getters e Setters
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public String toString() {
        return "Aluno [Nome=" + nome + ", Matrícula=" + matricula + "]";
    }
}