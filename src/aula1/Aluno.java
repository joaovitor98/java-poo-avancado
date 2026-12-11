package aula1;

public class Aluno extends Pessoa{
    private long matricula;
    private String curso;

    public Aluno(String nome, int idade, char sexo) {
        super(nome, idade, sexo);
    }

    public Aluno(String nome, int idade, char sexo, long matricula, String curso) {
        super(nome, idade, sexo);
        this.matricula = matricula;
        this.curso = curso;
    }

    public long getMatricula() {
        return matricula;
    }

    public void setMatricula(long matricula) {
        this.matricula = matricula;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    @Override
    public void fazerAniv() {
        super.fazerAniv();
    }

    public void cancelarMatr(){

    }
}
