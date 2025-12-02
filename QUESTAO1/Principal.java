package QUESTAO1;

public class Principal {
    public static void main(String[] args) {
        ControleGeral controle = new ControleGeral();
        System.out.println("Bem-vindo ao sistema de cadastro de Cursos/Alunos.");
        System.out.println("Observação: você precisa cadastrar pelo menos 2 Alunos, 2 Cursos, 2 Cursos de Especialização e 2 Cursos de Mestrado antes de sair.");
        controle.executarMenu();
        System.out.println("Programa encerrado.");
    }
}

