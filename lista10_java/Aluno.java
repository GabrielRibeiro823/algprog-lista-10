package lista10_java;

public class Aluno {
    String nome;
    String matricula;
    String curso;
    double nota;

    public Aluno(String nome, String matricula, String curso, double nota) {
        this.nome = nome;
        this.matricula = matricula;
        this.curso = curso;
        this.nota = nota;
    }

    public void estudar() {
        System.out.println(nome + " está estudando.");
    }

    public void fazerProva() {
        System.out.println(nome + " está fazendo uma prova.");
    }

    public void assistirAula() {
        System.out.println(nome + " está assistindo aula.");
    }

    public void entregarTrabalho() {
        System.out.println(nome + " entregou um trabalho.");
    }
}
