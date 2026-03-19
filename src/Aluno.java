//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by Fernflower decompiler)
//

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Aluno {
    private String nome;
    private LocalDate dataNascimento;
    private Turma turma;
    private boolean alunoAtivo;

    public Aluno(String nome, LocalDate dataNascimento, Turma turma, boolean alunoAtivo) {
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.turma = turma;
        this.alunoAtivo = alunoAtivo;
    }

    public Aluno(String nome, LocalDate dataNascimentoAluno) {
        this.nome = nome;
        this.dataNascimento = dataNascimentoAluno;
        this.turma = null;
        this.alunoAtivo = true;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return this.dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Turma getTurma() {
        return this.turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public boolean isAlunoAtivo() {
        return this.alunoAtivo;
    }

    public void setAlunoAtivo(boolean alunoAtivo) {
        this.alunoAtivo = alunoAtivo;
    }

    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String var10000 = this.nome;
        return "Aluno { Nome = " + var10000 + ", Data de Nascimento = " + (this.dataNascimento != null ? this.dataNascimento.format(formatter) : "Não informado") + ", Turma = " + (this.turma != null ? this.turma.getSigla() : "Sem turma") + " }";
    }
}
