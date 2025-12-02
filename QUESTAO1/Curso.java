package QUESTAO1;

import java.util.ArrayList;

public class Curso {
    protected int codigo;
    protected int cargaHoraria;
    protected int sala;
    protected String nome;
    protected String nomeProfessor;
    protected double valorCurso;
    protected ArrayList<Aluno> alunos;

    public Curso(int codigo, int cargaHoraria, int sala, String nome, String nomeProfessor,
                 double valorCurso, ArrayList<Aluno> alunos) {
        this.codigo = codigo;
        this.cargaHoraria = cargaHoraria;
        this.sala = sala;
        this.nome = nome;
        this.nomeProfessor = nomeProfessor;
        this.valorCurso = valorCurso;
        this.alunos = alunos != null ? alunos : new ArrayList<>();
    }

    public int getCodigo() { return codigo; }
    public int getCargaHoraria() { return cargaHoraria; }
    public int getSala() { return sala; }
    public String getNome() { return nome; }
    public String getNomeProfessor() { return nomeProfessor; }
    public double getValorCurso() { return valorCurso; }
    public ArrayList<Aluno> getAlunos() { return alunos; }

    @Override
    public String toString() {
        return "Curso{" +
                "codigo=" + codigo +
                ", nome='" + nome + '\'' +
                ", professor='" + nomeProfessor + '\'' +
                ", cargaHoraria=" + cargaHoraria +
                ", sala=" + sala +
                ", valorCurso=" + String.format("%.2f", valorCurso) +
                ", qtdAlunos=" + (alunos != null ? alunos.size() : 0) +
                '}';
    }
}
