package app;

public class Aluno{
    String nome;
    int idade;

    public String getDados() {
        return this.nome + " ( " + this.idade + " ) ";
    }

    public Aluno(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public Aluno() {}
}
