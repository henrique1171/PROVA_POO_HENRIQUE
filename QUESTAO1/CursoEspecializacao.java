package QUESTAO1;

import java.util.ArrayList;

public class CursoEspecializacao extends Curso {
    private boolean latoSensu;
    private double adicionalDiploma;

    public CursoEspecializacao(int codigo, int cargaHoraria, int sala, String nome, String nomeProfessor,
                               double valorCurso, ArrayList<Aluno> alunos, boolean latoSensu) {
        super(codigo, cargaHoraria, sala, nome, nomeProfessor, valorCurso, alunos);
        this.latoSensu = latoSensu;
        setAdicionalDiploma();
    }

    public boolean isLatoSensu() { return latoSensu; }
    public double getAdicionalDiploma() { return adicionalDiploma; }

    public void setAdicionalDiploma() {
        int qtd = (alunos == null) ? 0 : alunos.size();
        if (qtd <= 10) adicionalDiploma = 25.0 * qtd;
        else if (qtd <= 30) adicionalDiploma = 20.0 * qtd;
        else adicionalDiploma = 18.0 * qtd;
    }

    @Override
    public String toString() {
        return super.toString() +
                " CursoEspecializacao{latoSensu=" + latoSensu +
                ", adicionalDiploma=" + String.format("%.2f", adicionalDiploma) + "}";
    }
}
