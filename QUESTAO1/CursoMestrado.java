package QUESTAO1;

import java.util.ArrayList;

public class CursoMestrado extends Curso {
    private boolean strictoSensu;
    private double adicionalDiploma;

    public CursoMestrado(int codigo, int cargaHoraria, int sala, String nome, String nomeProfessor,
                         double valorCurso, ArrayList<Aluno> alunos, boolean strictoSensu) {
        super(codigo, cargaHoraria, sala, nome, nomeProfessor, valorCurso, alunos);
        this.strictoSensu = strictoSensu;
        setAdicionalDiploma();
    }

    public boolean isStrictoSensu() { return strictoSensu; }
    public double getAdicionalDiploma() { return adicionalDiploma; }

    public void setAdicionalDiploma() {
        int qtd = (alunos == null) ? 0 : alunos.size();
        if (qtd <= 5) adicionalDiploma = 45.0 * qtd;
        else if (qtd <= 15) adicionalDiploma = 43.0 * qtd;
        else if (qtd <= 30) adicionalDiploma = 40.0 * qtd;
        else adicionalDiploma = 36.0 * qtd;
    }

    @Override
    public String toString() {
        return super.toString() +
                " CursoMestrado{strictoSensu=" + strictoSensu +
                ", adicionalDiploma=" + String.format("%.2f", adicionalDiploma) + "}";
    }
}
