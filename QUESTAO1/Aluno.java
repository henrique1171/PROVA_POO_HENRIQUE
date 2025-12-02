package QUESTAO1;

public class Aluno {
    private int codigo;
    private int idade;
    private String nome;
    private String cpf;
    private String endereco;
    private boolean sexo; // true = masculino, false = feminino
    private Notas notas;

    public Aluno(int codigo, int idade, String nome, String cpf, String endereco, boolean sexo, Notas notas) {
        this.codigo = codigo;
        this.idade = idade;
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
        this.sexo = sexo;
        this.notas = notas;
    }

    public int getCodigo() { return codigo; }
    public int getIdade() { return idade; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEndereco() { return endereco; }
    public boolean isSexo() { return sexo; }
    public Notas getNotas() { return notas; }

    public String getSituacao() {
        return (notas != null && notas.getMedia() >= 6.0) ? "Aprovado" : "Reprovado";
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "codigo=" + codigo +
                ", nome='" + nome + '\'' +
                ", idade=" + idade +
                ", cpf='" + cpf + '\'' +
                ", endereco='" + endereco + '\'' +
                ", sexo=" + (sexo ? "M" : "F") +
                ", " + (notas != null ? notas.toString() : "Notas[não informadas]") +
                ", situação=" + getSituacao() +
                "}";
    }
}
