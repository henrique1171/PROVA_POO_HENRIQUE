package QUESTAO1;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ControleGeral {
    private ArrayList<Aluno> alunos = new ArrayList<>();
    private ArrayList<Curso> cursos = new ArrayList<>();
    private ArrayList<CursoEspecializacao> cursosEsp = new ArrayList<>();
    private ArrayList<CursoMestrado> cursosMest = new ArrayList<>();

    private Scanner sc = new Scanner(System.in);

    public void executarMenu() {
        int opc;
        do {
            System.out.println("\n=== MENU CONTROLE GERAL ===");
            System.out.println("1 - Cadastrar Aluno");
            System.out.println("2 - Cadastrar Curso");
            System.out.println("3 - Cadastrar Curso de Especialização");
            System.out.println("4 - Cadastrar Curso de Mestrado");
            System.out.println("5 - Listar Alunos/Cursos/Especialização/Mestrado");
            System.out.println("6 - Buscar curso por nome (informa tipo)");
            System.out.println("7 - Mostrar contagens");
            System.out.println("0 - Sair (verifica mínimo de 2 de cada tipo)");
            System.out.print("Escolha: ");

            opc = lerInt();

            switch (opc) {
                case 1 -> cadastrarAluno();
                case 2 -> cadastrarCurso();
                case 3 -> cadastrarCursoEspecializacao();
                case 4 -> cadastrarCursoMestrado();
                case 5 -> listarMenu();
                case 6 -> buscarCursoPorNome();
                case 7 -> mostrarContagens();
                case 0 -> {
                    if (verificarMinimos()) {
                        System.out.println("Condições mínimas atendidas. Encerrando.");
                    } else {
                        System.out.println("Você precisa cadastrar pelo menos 2 de cada tipo antes de sair.");
                        opc = -1; // forçar continuar no loop
                    }
                }
                default -> System.out.println("Opção inválida.");
            }
        } while (opc != 0);

        sc.close();
    }

    private int lerInt() {
        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException ex) {
                sc.nextLine();
                System.out.print("Entrada inválida. Digite um número inteiro: ");
            }
        }
    }

    private double lerDouble() {
        while (true) {
            try {
                return sc.nextDouble();
            } catch (InputMismatchException ex) {
                sc.nextLine();
                System.out.print("Entrada inválida. Digite um número decimal (ex: 1200.50): ");
            }
        }
    }

    private String lerStringLinha() {
        sc.nextLine(); // consumir possível newline pendente
        return sc.nextLine();
    }

    private void cadastrarAluno() {
        System.out.println("\n-- Cadastrar Aluno --");
        System.out.print("Código (inteiro): ");
        int codigo = lerInt();

        System.out.print("Idade (inteiro): ");
        int idade = lerInt();
        sc.nextLine();

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        String cpf;
        while (true) {
            System.out.print("CPF (11 dígitos, somente números): ");
            cpf = sc.nextLine().trim();
            if (cpf.matches("\\d{11}")) break;
            System.out.println("CPF inválido. Deve conter exatamente 11 dígitos numéricos.");
        }

        System.out.print("Endereço: ");
        String endereco = sc.nextLine();

        boolean sexo;
        while (true) {
            System.out.print("Sexo (M/F): ");
            String s = sc.nextLine().trim().toUpperCase();
            if (s.equals("M")) { sexo = true; break; }
            else if (s.equals("F")) { sexo = false; break; }
            else System.out.println("Opção inválida. Digite M ou F.");
        }

        // notas com validação 0..10
        double n1 = lerNotaComPergunta("Nota 1 (0 a 10): ");
        double n2 = lerNotaComPergunta("Nota 2 (0 a 10): ");
        double n3 = lerNotaComPergunta("Nota 3 (0 a 10): ");

        Notas notas = new Notas(n1, n2, n3);

        Aluno aluno = new Aluno(codigo, idade, nome, cpf, endereco, sexo, notas);
        alunos.add(aluno);

        System.out.println("Aluno cadastrado com sucesso!");
    }

    private double lerNotaComPergunta(String pergunta) {
        double valor;
        while (true) {
            System.out.print(pergunta);
            try {
                valor = sc.nextDouble();
                sc.nextLine();
                if (valor >= 0 && valor <= 10) return valor;
                System.out.println("Nota inválida. Deve estar entre 0 e 10.");
            } catch (InputMismatchException ex) {
                sc.nextLine();
                System.out.println("Entrada inválida. Informe um número.");
            }
        }
    }

    private void cadastrarCurso() {
        System.out.println("\n-- Cadastrar Curso --");
        System.out.print("Código (inteiro): ");
        int cod = lerInt();

        System.out.print("Carga horária (inteiro > 0): ");
        int ch;
        while (true) {
            ch = lerInt();
            if (ch > 0) break;
            System.out.print("Carga horária deve ser maior que zero. Tente novamente: ");
        }

        System.out.print("Sala (inteiro): ");
        int sala = lerInt();
        sc.nextLine();

        System.out.print("Nome do curso: ");
        String nome = sc.nextLine();

        System.out.print("Nome do professor: ");
        String prof = sc.nextLine();

        System.out.print("Valor do curso (decimal > 0): ");
        double valor;
        while (true) {
            valor = lerDouble();
            sc.nextLine();
            if (valor > 0) break;
            System.out.print("Valor deve ser maior que zero. Tente novamente: ");
        }

        ArrayList<Aluno> alunosVinculados = escolherAlunosParaCurso();

        Curso curso = new Curso(cod, ch, sala, nome, prof, valor, alunosVinculados);
        cursos.add(curso);

        System.out.println("Curso cadastrado com sucesso!");
    }

    private ArrayList<Aluno> escolherAlunosParaCurso() {
        ArrayList<Aluno> selecionados = new ArrayList<>();
        if (alunos.isEmpty()) {
            System.out.println("Não existem alunos cadastrados ainda. O curso será criado sem alunos.");
            return selecionados;
        }

        System.out.print("Quantos alunos deseja vincular a esse curso? ");
        int qtd = lerInt();
        sc.nextLine();

        for (int i = 0; i < qtd; i++) {
            System.out.println("Escolha o índice do aluno (0 a " + (alunos.size()-1) + "):");
            for (int j = 0; j < alunos.size(); j++) {
                System.out.println(j + " - " + alunos.get(j).getNome());
            }
            int idx = lerInt();
            sc.nextLine();
            if (idx >= 0 && idx < alunos.size()) {
                selecionados.add(alunos.get(idx));
            } else {
                System.out.println("Índice inválido. Pulando esta posição.");
            }
        }
        return selecionados;
    }

    private void cadastrarCursoEspecializacao() {
        System.out.println("\n-- Cadastrar Curso de Especialização --");
        System.out.print("Código (inteiro): ");
        int cod = lerInt();

        System.out.print("Carga horária (inteiro > 0): ");
        int ch;
        while (true) {
            ch = lerInt();
            if (ch > 0) break;
            System.out.print("Carga horária deve ser maior que zero. Tente novamente: ");
        }

        System.out.print("Sala (inteiro): ");
        int sala = lerInt();
        sc.nextLine();

        System.out.print("Nome do curso: ");
        String nome = sc.nextLine();

        System.out.print("Nome do professor: ");
        String prof = sc.nextLine();

        System.out.print("Valor do curso (decimal > 0): ");
        double valor;
        while (true) {
            valor = lerDouble();
            sc.nextLine();
            if (valor > 0) break;
            System.out.print("Valor deve ser maior que zero. Tente novamente: ");
        }

        ArrayList<Aluno> alunosVinculados = escolherAlunosParaCurso();

        System.out.print("É Lato Sensu? (S/N): ");
        boolean lato = lerSN();

        CursoEspecializacao ce = new CursoEspecializacao(cod, ch, sala, nome, prof, valor, alunosVinculados, lato);
        // recalcular adicional já é feito no construtor; caso altere alunos depois, chame ce.setAdicionalDiploma()
        cursosEsp.add(ce);

        System.out.println("Curso de Especialização cadastrado com sucesso!");
    }

    private void cadastrarCursoMestrado() {
        System.out.println("\n-- Cadastrar Curso de Mestrado --");
        System.out.print("Código (inteiro): ");
        int cod = lerInt();

        System.out.print("Carga horária (inteiro > 0): ");
        int ch;
        while (true) {
            ch = lerInt();
            if (ch > 0) break;
            System.out.print("Carga horária deve ser maior que zero. Tente novamente: ");
        }

        System.out.print("Sala (inteiro): ");
        int sala = lerInt();
        sc.nextLine();

        System.out.print("Nome do curso: ");
        String nome = sc.nextLine();

        System.out.print("Nome do professor: ");
        String prof = sc.nextLine();

        System.out.print("Valor do curso (decimal > 0): ");
        double valor;
        while (true) {
            valor = lerDouble();
            sc.nextLine();
            if (valor > 0) break;
            System.out.print("Valor deve ser maior que zero. Tente novamente: ");
        }

        ArrayList<Aluno> alunosVinculados = escolherAlunosParaCurso();

        System.out.print("É Stricto Sensu? (S/N): ");
        boolean stricto = lerSN();

        CursoMestrado cm = new CursoMestrado(cod, ch, sala, nome, prof, valor, alunosVinculados, stricto);
        cursosMest.add(cm);

        System.out.println("Curso de Mestrado cadastrado com sucesso!");
    }

    private boolean lerSN() {
        while (true) {
            String s = sc.nextLine().trim().toUpperCase();
            if (s.equals("S")) return true;
            if (s.equals("N")) return false;
            System.out.print("Entrada inválida. Digite S ou N: ");
        }
    }

    private void listarMenu() {
        System.out.println("\n-- Listar --");
        System.out.println("1 - Alunos");
        System.out.println("2 - Cursos");
        System.out.println("3 - Cursos de Especialização");
        System.out.println("4 - Cursos de Mestrado");
        System.out.print("Escolha: ");
        int op = lerInt();
        sc.nextLine();

        switch (op) {
            case 1 -> {
                if (alunos.isEmpty()) System.out.println("Nenhum aluno cadastrado.");
                else alunos.forEach(a -> System.out.println(a.toString()));
            }
            case 2 -> {
                if (cursos.isEmpty()) System.out.println("Nenhum curso cadastrado.");
                else cursos.forEach(c -> System.out.println(c.toString()));
            }
            case 3 -> {
                if (cursosEsp.isEmpty()) System.out.println("Nenhum curso de especialização cadastrado.");
                else cursosEsp.forEach(c -> System.out.println(c.toString()));
            }
            case 4 -> {
                if (cursosMest.isEmpty()) System.out.println("Nenhum curso de mestrado cadastrado.");
                else cursosMest.forEach(c -> System.out.println(c.toString()));
            }
            default -> System.out.println("Opção inválida.");
        }
    }

    private void buscarCursoPorNome() {
        System.out.print("\nDigite o nome do curso a buscar: ");
        sc.nextLine();
        String nomeBusca = sc.nextLine().trim();

        for (Curso c : cursos) {
            if (c.getNome().equalsIgnoreCase(nomeBusca)) {
                System.out.println("Pertence a: Curso Normal.");
                System.out.println(c);
                return;
            }
        }
        for (CursoEspecializacao c : cursosEsp) {
            if (c.getNome().equalsIgnoreCase(nomeBusca)) {
                System.out.println("Pertence a: Curso de Especialização.");
                System.out.println(c);
                return;
            }
        }
        for (CursoMestrado c : cursosMest) {
            if (c.getNome().equalsIgnoreCase(nomeBusca)) {
                System.out.println("Pertence a: Curso de Mestrado.");
                System.out.println(c);
                return;
            }
        }

        System.out.println("Curso não encontrado.");
    }

    private void mostrarContagens() {
        System.out.println("\nContagens atuais:");
        System.out.println("Alunos: " + alunos.size());
        System.out.println("Cursos normais: " + cursos.size());
        System.out.println("Cursos especialização: " + cursosEsp.size());
        System.out.println("Cursos mestrado: " + cursosMest.size());
    }

    private boolean verificarMinimos() {
        return alunos.size() >= 2 &&
                cursos.size() >= 2 &&
                cursosEsp.size() >= 2 &&
                cursosMest.size() >= 2;
    }
}

